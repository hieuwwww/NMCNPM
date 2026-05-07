package statistic.model;

public class Dish {

    private String dishId;
    private String name;
    private String category;
    private int price;

    public Dish(String dishId, String name, String category, int price) {
        this.dishId = dishId;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getDishId() {
        return dishId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }
}
