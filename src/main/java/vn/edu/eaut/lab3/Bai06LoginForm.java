package vn.edu.eaut.lab3;

import javax.swing.*;
import java.awt.*;

public class Bai06LoginForm extends JFrame {
    private final JTextField txtUser = new JTextField(15);
    private final JPasswordField txtPass = new JPasswordField(15);
    private final JComboBox<String> cbRole = new JComboBox<>(new String[]{"Admin", "User"});
    private final JCheckBox chkShowPass = new JCheckBox("Hiển thị mật khẩu");
    private final JButton btnLogin = new JButton("Đăng nhập");

    public Bai06LoginForm() {
        setTitle("Bài 6 - Form Đăng Nhập");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCenter = new JPanel(new GridLayout(4, 2, 8, 8));
        panelCenter.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panelCenter.add(new JLabel("Tài khoản:"));
        panelCenter.add(txtUser);
        panelCenter.add(new JLabel("Mật khẩu:"));
        panelCenter.add(txtPass);
        panelCenter.add(new JLabel("Vai trò:"));
        panelCenter.add(cbRole);
        panelCenter.add(new JLabel(""));
        panelCenter.add(chkShowPass);

        JPanel panelSouth = new JPanel(new FlowLayout());
        panelSouth.add(btnLogin);

        add(panelCenter, BorderLayout.CENTER);
        add(panelSouth, BorderLayout.SOUTH);

        chkShowPass.addActionListener(e -> {
            if (chkShowPass.isSelected()) {
                txtPass.setEchoChar((char) 0);
            } else {
                txtPass.setEchoChar('•');
            }
        });

        btnLogin.addActionListener(e -> xuLyDangNhap());

        pack();
        setLocationRelativeTo(null);
    }

    private void xuLyDangNhap() {
        String username = txtUser.getText().trim();
        String password = new String(txtPass.getPassword());
        String role = (String) cbRole.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ tài khoản và mật khẩu!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (("admin".equalsIgnoreCase(username) && "123456".equals(password) && "Admin".equals(role)) ||
            ("user".equalsIgnoreCase(username) && "123456".equals(password) && "User".equals(role))) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công với vai trò: " + role, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Tài khoản, mật khẩu hoặc vai trò không chính xác!", "Đăng nhập thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bai06LoginForm().setVisible(true));
    }
}