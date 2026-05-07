package statistic;

import java.awt.*;
import java.util.UUID;
import javax.swing.*;
import statistic.dao.UserDAO;
import statistic.model.User;

public class RegisterFrm extends JFrame {

    private final JTextField inUsername;
    private final JPasswordField inPassword;
    private final JTextField inFullname;
    private final JButton btnRegister;
    private final JButton btnCancel;

    private final UserDAO userDAO = new UserDAO();

    public RegisterFrm() {
        setTitle("Đăng ký người dùng");
        setSize(380, 220);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);

        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Tên đăng nhập:"), gbc);
        gbc.gridx = 1;
        inUsername = new JTextField(18);
        add(inUsername, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Mật khẩu:"), gbc);
        gbc.gridx = 1;
        inPassword = new JPasswordField(18);
        add(inPassword, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JLabel("Họ và tên:"), gbc);
        gbc.gridx = 1;
        inFullname = new JTextField(18);
        add(inFullname, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel p = new JPanel();
        btnRegister = new JButton("Đăng ký");
        btnCancel = new JButton("Hủy");
        p.add(btnRegister);
        p.add(btnCancel);
        add(p, gbc);

        btnRegister.addActionListener(e -> onRegister());
        btnCancel.addActionListener(e -> dispose());
    }

    private void onRegister() {
        String username = inUsername.getText().trim();
        String password = new String(inPassword.getPassword());
        String fullname = inFullname.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên đăng nhập và mật khẩu.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (userDAO.getByUsername(username) != null) {
            JOptionPane.showMessageDialog(this, "Tên đăng nhập đã tồn tại.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String userId = UUID.randomUUID().toString().replace("-", "");
        User u = new User(userId, username, password, fullname);
        boolean ok = userDAO.create(u);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Đăng ký thành công.", "Thành công", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Đăng ký thất bại. Kiểm tra log.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RegisterFrm().setVisible(true));
    }
}
