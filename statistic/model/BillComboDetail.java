package statistic.model;

import java.util.Date;

public class BillComboDetail {

    private int id;
    private String billId;
    private String comboId;
    private int quantity;
    private int unitPrice;
    private long lineAmount;
    private Date callDateTime;

    public BillComboDetail(int id, String billId, String comboId, int quantity, int unitPrice, long lineAmount, Date callDateTime) {
        this.id = id;
        this.billId = billId;
        this.comboId = comboId;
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

    public String getComboId() {
        return comboId;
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
