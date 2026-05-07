package statistic.controller;

import java.util.Date;
import java.util.List;
import statistic.dao.StatsDAO;
import statistic.model.FoodStat;
import statistic.model.ItemCallDetail;

public class StatisticController {

    private final StatsDAO statsDAO;

    public StatisticController() {
        statsDAO = new StatsDAO();
    }

    public List<FoodStat> getFoodStats(Date fromDate, Date toDate) {
        return statsDAO.getFoodStatsByDateRange(fromDate, toDate);
    }

    public FoodStat getFoodStatById(String itemId, Date fromDate, Date toDate) {
        return statsDAO.getFoodStatById(itemId, fromDate, toDate);
    }

    public List<ItemCallDetail> getItemCallDetails(String itemId, Date fromDate, Date toDate) {
        return statsDAO.getItemCallDetails(itemId, fromDate, toDate);
    }
}
