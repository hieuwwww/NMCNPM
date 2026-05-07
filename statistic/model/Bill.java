package statistic.model;

import java.util.Date;

public class Bill {

    private String billId;
    private int tableNo;
    private String employeeId;
    private String customerId;
    private Date createdDate;
    private long totalAmount;

    public Bill(String billId, int tableNo, String employeeId, String customerId, Date createdDate, long totalAmount) {
        this.billId = billId;
        this.tableNo = tableNo;
        this.employeeId = employeeId;
        this.customerId = customerId;
        this.createdDate = createdDate;
        this.totalAmount = totalAmount;
    }

    public String getBillId() {
        return billId;
    }

    public int getTableNo() {
        return tableNo;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public long getTotalAmount() {
        return totalAmount;
    }
}
