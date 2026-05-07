package statistic.dao;

import java.sql.*;
import java.util.*;
import statistic.model.BillDishDetail;
import statistic.util.DBUtil;

public class BillDishDetailDAO {

    public List<BillDishDetail> getByDateRange(Timestamp from, Timestamp to) {
        List<BillDishDetail> list = new ArrayList<>();
        String sql = "SELECT id, bill_id, dish_id, quantity, unit_price, line_amount, callDateTime FROM bill_dish_detail WHERE callDateTime BETWEEN ? AND ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setTimestamp(1, from);
            ps.setTimestamp(2, to);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new BillDishDetail(rs.getInt("id"), rs.getString("bill_id"), rs.getString("dish_id"), rs.getInt("quantity"), rs.getInt("unit_price"), rs.getLong("line_amount"), rs.getTimestamp("callDateTime")));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
