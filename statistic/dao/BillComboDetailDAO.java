package statistic.dao;

import java.sql.*;
import java.util.*;
import statistic.model.BillComboDetail;
import statistic.util.DBUtil;

public class BillComboDetailDAO {

    public List<BillComboDetail> getByDateRange(Timestamp from, Timestamp to) {
        List<BillComboDetail> list = new ArrayList<>();
        String sql = "SELECT id, bill_id, combo_id, quantity, unit_price, line_amount, callDateTime FROM bill_combo_detail WHERE callDateTime BETWEEN ? AND ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, from);
            ps.setTimestamp(2, to);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new BillComboDetail(rs.getInt("id"), rs.getString("bill_id"), rs.getString("combo_id"), rs.getInt("quantity"), rs.getInt("unit_price"), rs.getLong("line_amount"), rs.getTimestamp("callDateTime")));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
