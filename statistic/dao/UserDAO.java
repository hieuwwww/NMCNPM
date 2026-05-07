package statistic.dao;

import java.sql.*;
import statistic.model.User;
import statistic.util.DBUtil;

public class UserDAO {

    public User getByUsername(String username) {
        String sql = "SELECT user_id, username, password, fullname FROM user_account WHERE username = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("user_id"), rs.getString("username"), rs.getString("password"), rs.getString("fullname"));
                }
            }
        } catch (SQLException ex) {
            System.err.println("Failed to load user by username: " + ex.getMessage());
        }
        return null;
    }

    public boolean checkLogin(String username, String password) {
        User u = getByUsername(username);
        if (u == null) {
            return false;
        }
        // Note: plain-text comparison for demo; use hashed passwords in production
        return password.equals(u.getPassword());
    }

    public boolean create(User u) {
        String sql = "INSERT INTO user_account (user_id, username, password, fullname) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getUserId());
            ps.setString(2, u.getUsername());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getFullname());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Failed to create user: " + ex.getMessage());
        }
        return false;
    }
}
