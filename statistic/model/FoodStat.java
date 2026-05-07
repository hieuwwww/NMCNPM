package statistic.model;

public class FoodStat {
    private String itemId;
    private String itemName;
    private String category;
    private int totalSold;
    private int totalRevenue;

    public FoodStat(String itemId, String itemName, String category, int totalSold, int totalRevenue) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
        this.totalSold = totalSold;
        this.totalRevenue = totalRevenue;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public int getTotalSold() { return totalSold; }
    public int getTotalRevenue() { return totalRevenue; }
    public void setTotalSold(int totalSold) { this.totalSold = totalSold; }
    public void setTotalRevenue(int totalRevenue) { this.totalRevenue = totalRevenue; }
}
