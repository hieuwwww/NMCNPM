package statistic.dao;

import java.sql.*;
import java.util.*;
import statistic.model.Dish;
import statistic.util.DBUtil;

public class DishDAO {

    public Dish getDishById(String dishId) {
        String sql = "SELECT dish_id, name, category, price FROM dish WHERE dish_id = ?";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dishId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Dish(rs.getString("dish_id"), rs.getString("name"), rs.getString("category"), rs.getInt("price"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<Dish> listAll() {
        List<Dish> list = new ArrayList<>();
        String sql = "SELECT dish_id, name, category, price FROM dish";
        try (Connection conn = DBUtil.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Dish(rs.getString("dish_id"), rs.getString("name"), rs.getString("category"), rs.getInt("price")));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
