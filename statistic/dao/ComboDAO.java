package statistic.dao;

import java.sql.*;
import java.util.*;
import statistic.model.Combo;
import statistic.util.DBUtil;

public class ComboDAO {

    public Combo getComboById(String comboId) {
        String sql = "SELECT combo_id, name, description, combo_price FROM combo WHERE combo_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, comboId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Combo(rs.getString("combo_id"), rs.getString("name"), rs.getString("description"), rs.getInt("combo_price"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<Combo> listAll() {
        List<Combo> list = new ArrayList<>();
        String sql = "SELECT combo_id, name, description, combo_price FROM combo";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Combo(rs.getString("combo_id"), rs.getString("name"), rs.getString("description"), rs.getInt("combo_price")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
