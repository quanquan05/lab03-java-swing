package vn.edu.eaut.lab3;

import javax.swing.*;
import java.awt.*;

public class Bai07MayTinhMini extends JFrame {
    private final JTextField txtA = new JTextField(10);
    private final JTextField txtB = new JTextField(10);
    private final JTextField txtResult = new JTextField(15);
    private final JTextArea txtHistory = new JTextArea(8, 30);

    public Bai07MayTinhMini() {
        setTitle("Bài 7 - Máy Tính Mini");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));
        panelInput.setBorder(BorderFactory.createTitledBorder("Nhập dữ liệu"));
        panelInput.add(new JLabel("Số a:"));
        panelInput.add(txtA);
        panelInput.add(new JLabel("Số b:"));
        panelInput.add(txtB);
        panelInput.add(new JLabel("Kết quả:"));
        txtResult.setEditable(false);
        panelInput.add(txtResult);

        JPanel panelButtons = new JPanel(new FlowLayout());
        JButton btnAdd = new JButton("+");
        JButton btnSub = new JButton("-");
        JButton btnMul = new JButton("*");
        JButton btnDiv = new JButton("/");
        JButton btnClear = new JButton("Clear");

        panelButtons.add(btnAdd);
        panelButtons.add(btnSub);
        panelButtons.add(btnMul);
        panelButtons.add(btnDiv);
        panelButtons.add(btnClear);

        JPanel panelHistory = new JPanel(new BorderLayout());
        panelHistory.setBorder(BorderFactory.createTitledBorder("Lịch sử phép tính"));
        txtHistory.setEditable(false);
        panelHistory.add(new JScrollPane(txtHistory), BorderLayout.CENTER);

        JPanel panelTop = new JPanel(new BorderLayout());
        panelTop.add(panelInput, BorderLayout.NORTH);
        panelTop.add(panelButtons, BorderLayout.SOUTH);

        add(panelTop, BorderLayout.NORTH);
        add(panelHistory, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> tinhToan('+'));
        btnSub.addActionListener(e -> tinhToan('-'));
        btnMul.addActionListener(e -> tinhToan('*'));
        btnDiv.addActionListener(e -> tinhToan('/'));
        btnClear.addActionListener(e -> {
            txtA.setText("");
            txtB.setText("");
            txtResult.setText("");
            txtA.requestFocus();
        });

        pack();
        setLocationRelativeTo(null);
    }

    private void tinhToan(char phetTinh) {
        try {
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            double ketQua = 0;

            if (phetTinh == '/' && Math.abs(b) < 1e-9) {
                JOptionPane.showMessageDialog(this, "Lỗi: Không thể chia cho 0!", "Lỗi Toán Học", JOptionPane.ERROR_MESSAGE);
                return;
            }

            switch (phetTinh) {
                case '+': ketQua = a + b; break;
                case '-': ketQua = a - b; break;
                case '*': ketQua = a * b; break;
                case '/': ketQua = a / b; break;
            }

            txtResult.setText(String.valueOf(ketQua));
            txtHistory.append(String.format("%.2f %c %.2f = %.2f%n", a, phetTinh, b, ketQua));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập hai số hợp lệ!", "Lỗi Định Dạng", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai07MayTinhMini().setVisible(true));
    }
}