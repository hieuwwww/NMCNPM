package statistic;

import java.awt.*;
import javax.swing.*;
import statistic.dao.UserDAO;

public class LoginFrm extends JFrame {

    public JTextField inUserName;
    public JPasswordField inPassword;
    public JButton subLogin;
    public JButton btnRegister;

    private final UserDAO userDAO = new UserDAO();

    public LoginFrm() {
        setTitle("Đăng nhập hệ thống");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Tên đăng nhập:"), gbc);
        gbc.gridx = 1;
        inUserName = new JTextField(15);
        add(inUserName, gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Mật khẩu:"), gbc);
        gbc.gridx = 1;
        inPassword = new JPasswordField(15);
        add(inPassword, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        subLogin = new JButton("Đăng nhập");
        add(subLogin, gbc);
        gbc.gridy = 3;
        btnRegister = new JButton("Đăng ký");
        add(btnRegister, gbc);

        subLogin.addActionListener(e -> onLogin());
        btnRegister.addActionListener(e -> {
            RegisterFrm rf = new RegisterFrm();
            rf.setVisible(true);
        });
    }

    private void onLogin() {
        String username = inUserName.getText().trim();
        String password = new String(inPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập và mật khẩu.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (userDAO.checkLogin(username, password)) {
            JOptionPane.showMessageDialog(this, "Đăng nhập thành công.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            new HomeFrm().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Sai tên đăng nhập hoặc mật khẩu.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrm().setVisible(true));
    }
}
