package statistic.model;

public class ComboDetail {

    private int id;
    private String comboId;
    private String dishId;
    private int quantity;

    public ComboDetail(int id, String comboId, String dishId, int quantity) {
        this.id = id;
        this.comboId = comboId;
        this.dishId = dishId;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getComboId() {
        return comboId;
    }

    public String getDishId() {
        return dishId;
    }

    public int getQuantity() {
        return quantity;
    }
}
