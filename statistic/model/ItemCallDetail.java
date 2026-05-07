package statistic.model;

import java.util.Date;

public class ItemCallDetail {

    private final String itemType;
    private final String billId;
    private final String customerName;
    private final String itemId;
    private final String itemName;
    private final int quantity;
    private final int unitPrice;
    private final long lineAmount;
    private final Date callDateTime;

    public ItemCallDetail(String itemType, String billId, String customerName, String itemId, String itemName, int quantity, int unitPrice, long lineAmount, Date callDateTime) {
        this.itemType = itemType;
        this.billId = billId;
        this.customerName = customerName;
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineAmount = lineAmount;
        this.callDateTime = callDateTime;
    }

    public String getItemType() {
        return itemType;
    }

    public String getBillId() {
        return billId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemId() {
        return itemId;
    }

    public String getItemName() {
        return itemName;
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
