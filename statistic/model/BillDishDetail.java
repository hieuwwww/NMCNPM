package statistic.model;

import java.util.Date;

public class BillDishDetail {

    private int id;
    private String billId;
    private String dishId;
    private int quantity;
    private int unitPrice;
    private long lineAmount;
    private Date callDateTime;

    public BillDishDetail(int id, String billId, String dishId, int quantity, int unitPrice, long lineAmount, Date callDateTime) {
        this.id = id;
        this.billId = billId;
        this.dishId = dishId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineAmount = lineAmount;
        this.callDateTime = callDateTime;
    }

    public int getId() {
        return id;
    }

    public String getBillId() {
        return billId;
    }

    public String getDishId() {
        return dishId;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getUnitPrice() {
        return unitPrice;
    }

    public long getLineAmount() {
        return lineAmount;
    }

    public Date getCallDateTime() {
        return callDateTime;
    }
}
