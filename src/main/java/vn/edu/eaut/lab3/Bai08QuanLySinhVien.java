package vn.edu.eaut.lab3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Bai08QuanLySinhVien extends JFrame {
    private final JTextField txtMaSV = new JTextField(12);
    private final JTextField txtHoTen = new JTextField(15);
    private final JTextField txtDTB = new JTextField(8);
    private final JTable table = new JTable();
    private final DefaultTableModel tableModel;

    public Bai08QuanLySinhVien() {
        setTitle("Bài 8 - Quản Lý Sinh Viên (JTable)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Thông tin Sinh viên"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; panelForm.add(new JLabel("Mã SV:"), gbc);
        gbc.gridx = 1; panelForm.add(txtMaSV, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelForm.add(new JLabel("Họ tên:"), gbc);
        gbc.gridx = 1; panelForm.add(txtHoTen, gbc);
        gbc.gridx = 0; gbc.gridy = 2; panelForm.add(new JLabel("ĐTB:"), gbc);
        gbc.gridx = 1; panelForm.add(txtDTB, gbc);

        JPanel panelButtons = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("Thêm");
        JButton btnEdit = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnClear = new JButton("Làm mới");

        panelButtons.add(btnAdd);
        panelButtons.add(btnEdit);
        panelButtons.add(btnDelete);
        panelButtons.add(btnClear);

        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.add(panelForm, BorderLayout.CENTER);
        panelTop.add(panelButtons, BorderLayout.SOUTH);

        String[] columns = {"Mã SV", "Họ tên", "ĐTB", "Xếp loại"};
        tableModel = new DefaultTableModel(columns, 0);
        table.setModel(tableModel);

        add(panelTop, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAdd.addActionListener(e -> {
            try {
                String ma = txtMaSV.getText().trim();
                String ten = txtHoTen.getText().trim();
                double dtb = Double.parseDouble(txtDTB.getText().trim());

                if (ma.isEmpty() || ten.isEmpty() || dtb < 0 || dtb > 10) {
                    JOptionPane.showMessageDialog(this, "Vui lòng nhập thông tin hợp lệ (ĐTB từ 0 đến 10)!");
                    return;
                }

                Student s = new Student(ma, ten, dtb);
                tableModel.addRow(new Object[]{s.getMaSV(), s.getHoTen(), s.getDtb(), s.getXepLoai()});
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Điểm trung bình phải là số!");
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtMaSV.setText(tableModel.getValueAt(row, 0).toString());
                txtHoTen.setText(tableModel.getValueAt(row, 1).toString());
                txtDTB.setText(tableModel.getValueAt(row, 2).toString());
            }
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                try {
                    double dtb = Double.parseDouble(txtDTB.getText().trim());
                    Student s = new Student(txtMaSV.getText().trim(), txtHoTen.getText().trim(), dtb);
                    tableModel.setValueAt(s.getMaSV(), row, 0);
                    tableModel.setValueAt(s.getHoTen(), row, 1);
                    tableModel.setValueAt(s.getDtb(), row, 2);
                    tableModel.setValueAt(s.getXepLoai(), row, 3);
                    clearForm();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "ĐTB phải là số hợp lệ!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần sửa!");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                tableModel.removeRow(row);
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn dòng cần xóa!");
            }
        });

        btnClear.addActionListener(e -> clearForm());

        setSize(600, 450);
        setLocationRelativeTo(null);
    }

    private void clearForm() {
        txtMaSV.setText("");
        txtHoTen.setText("");
        txtDTB.setText("");
        txtMaSV.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai08QuanLySinhVien().setVisible(true));
    }
}