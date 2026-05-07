package statistic.dao;

import java.sql.Timestamp;
import java.util.*;
import java.util.Date;
import statistic.model.FoodStat;
import statistic.model.ItemCallDetail;
import statistic.model.Dish;
import statistic.model.Combo;

public class StatsDAO {

    private final DishDAO dishDAO = new DishDAO();
    private final ComboDAO comboDAO = new ComboDAO();
    private final BillDishDetailDAO billDishDetailDAO = new BillDishDetailDAO();
    private final BillComboDetailDAO billComboDetailDAO = new BillComboDetailDAO();
    private final BillDAO billDAO = new BillDAO();

    // Aggregate stats by reading bill detail DAOs and joining with Dish/Combo DAOs
    public List<FoodStat> getFoodStatsByDateRange(Date fromDate, Date toDate) {
        Timestamp fromTs = null, toTs = null;
        if (fromDate != null) {
            fromTs = new Timestamp(fromDate.getTime());
        }
        if (toDate != null) {
            toTs = new Timestamp(toDate.getTime() + 24L * 60 * 60 * 1000 - 1);
        }

        Map<String, FoodStat> map = new HashMap<>();

        // Aggregate dish details
        for (var d : billDishDetailDAO.getByDateRange(fromTs, toTs)) {
            String id = d.getDishId();
            FoodStat stat = map.get(id);
            if (stat == null) {
                Dish dish = dishDAO.getDishById(id);
                String name = dish != null ? dish.getName() : id;
                String cat = dish != null ? dish.getCategory() : "";
                stat = new FoodStat(id, name, cat, 0, 0);
                map.put(id, stat);
            }
            stat.setTotalSold(stat.getTotalSold() + d.getQuantity());
            stat.setTotalRevenue(stat.getTotalRevenue() + (int) d.getLineAmount());
        }

        // Aggregate combo details
        for (var c : billComboDetailDAO.getByDateRange(fromTs, toTs)) {
            String id = c.getComboId();
            FoodStat stat = map.get(id);
            if (stat == null) {
                Combo combo = comboDAO.getComboById(id);
                String name = combo != null ? combo.getName() : id;
                stat = new FoodStat(id, name, "Combo", 0, 0);
                map.put(id, stat);
            }
            stat.setTotalSold(stat.getTotalSold() + c.getQuantity());
            stat.setTotalRevenue(stat.getTotalRevenue() + (int) c.getLineAmount());
        }

        List<FoodStat> list = new ArrayList<>(map.values());
        list.sort((l, r) -> Integer.compare(r.getTotalRevenue(), l.getTotalRevenue()));
        return list;
    }

    public FoodStat getFoodStatById(String itemId, Date fromDate, Date toDate) {
        List<FoodStat> all = getFoodStatsByDateRange(fromDate, toDate);
        for (FoodStat f : all) {
            if (f.getItemId().equals(itemId)) return f;
        }
        return null;
    }

    public List<ItemCallDetail> getItemCallDetails(String itemId, Date fromDate, Date toDate) {
        Timestamp fromTs = null, toTs = null;
        if (fromDate != null) {
            fromTs = new Timestamp(fromDate.getTime());
        }
        if (toDate != null) {
            toTs = new Timestamp(toDate.getTime() + 24L * 60 * 60 * 1000 - 1);
        }

        List<ItemCallDetail> result = new ArrayList<>();

        Dish dish = dishDAO.getDishById(itemId);
        if (dish != null) {
            for (var d : billDishDetailDAO.getByDateRange(fromTs, toTs)) {
                if (!itemId.equals(d.getDishId())) continue;
                String customer = billDAO.getCustomerNameByBillId(d.getBillId());
                result.add(new ItemCallDetail("Món ăn", d.getBillId(), customer, d.getDishId(), dish.getName(), d.getQuantity(), d.getUnitPrice(), d.getLineAmount(), new java.sql.Timestamp(d.getCallDateTime().getTime())));
            }
        } else {
            Combo combo = comboDAO.getComboById(itemId);
            if (combo != null) {
                for (var c : billComboDetailDAO.getByDateRange(fromTs, toTs)) {
                    if (!itemId.equals(c.getComboId())) continue;
                    String customer = billDAO.getCustomerNameByBillId(c.getBillId());
                    result.add(new ItemCallDetail("Combo", c.getBillId(), customer, c.getComboId(), combo.getName(), c.getQuantity(), c.getUnitPrice(), c.getLineAmount(), new java.sql.Timestamp(c.getCallDateTime().getTime())));
                }
            }
        }

        result.sort((a, b) -> b.getCallDateTime().compareTo(a.getCallDateTime()));
        return result;
    }
}
