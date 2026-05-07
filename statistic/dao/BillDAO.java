package statistic.dao;

import java.sql.*;
import statistic.util.DBUtil;

public class BillDAO {

    public String getCustomerNameByBillId(String billId) {
        String sql = "SELECT COALESCE(c.name, '') AS customer_name FROM bill b LEFT JOIN customer c ON b.customer_id = c.customer_id WHERE b.bill_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, billId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getString("customer_name");
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return "";
    }
}
