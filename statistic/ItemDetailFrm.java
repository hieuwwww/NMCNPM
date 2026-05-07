package statistic;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import statistic.model.FoodStat;
import statistic.model.ItemCallDetail;

public class ItemDetailFrm extends JFrame {

    public JTable outItemInfo;
    public JTable outOrderList;
    public JButton btnClose;
    private final JLabel lbStatisticPeriod;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    private final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

    public ItemDetailFrm() {
        setTitle("Chi tiết món ăn");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Thông tin món ăn (một dòng tóm tắt)
        String[] infoColumns = {"Mã món", "Tên món", "Loại", "Tổng bán", "Tổng doanh thu"};
        Object[][] infoData = {{"", "", "", 0, "0 đ"}};
        outItemInfo = new JTable(new DefaultTableModel(infoData, infoColumns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        outItemInfo.setRowHeight(24);
        JScrollPane infoScroll = new JScrollPane(outItemInfo);
        infoScroll.setPreferredSize(new Dimension(900, 120));

        // Danh sách các lần gọi món: mỗi dòng là một lần gọi
        String[] orderColumns = {"STT", "Loại", "ID hóa đơn", "Tên khách hàng", "Mã món/Combo", "Tên món/Combo", "Số lượng", "Đơn giá", "Thành tiền", "Ngày giờ"};
        Object[][] orderData = {};
        outOrderList = new JTable(new DefaultTableModel(orderData, orderColumns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        outOrderList.setRowHeight(24);
        outOrderList.setFillsViewportHeight(true);
        outOrderList.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        JScrollPane orderScroll = new JScrollPane(outOrderList);
        orderScroll.setPreferredSize(new Dimension(900, 380));

        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBorder(BorderFactory.createTitledBorder("Tổng quan món ăn"));
        lbStatisticPeriod = new JLabel("Kỳ thống kê: Tất cả thời gian");
        lbStatisticPeriod.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        infoPanel.add(lbStatisticPeriod, BorderLayout.NORTH);
        infoPanel.add(infoScroll, BorderLayout.CENTER);

        JPanel historyPanel = new JPanel(new BorderLayout());
        historyPanel.setBorder(BorderFactory.createTitledBorder("Lịch sử gọi món"));
        historyPanel.add(orderScroll, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, infoPanel, historyPanel);
        splitPane.setResizeWeight(0.18);
        splitPane.setContinuousLayout(true);
        add(splitPane, BorderLayout.CENTER);

        btnClose = new JButton("Đóng");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnClose);
        add(bottomPanel, BorderLayout.SOUTH);

        btnClose.addActionListener(e -> dispose());
    }

    public void setFoodStat(FoodStat f) {
        if (f == null) {
            return;
        }
        DefaultTableModel m = (DefaultTableModel) outItemInfo.getModel();
        m.setRowCount(0);
        Object[] row = new Object[]{f.getItemId(), f.getItemName(), f.getCategory(), f.getTotalSold(), String.format("%,d đ", f.getTotalRevenue())};
        m.addRow(row);
    }

    public void setCallDetails(List<ItemCallDetail> details) {
        DefaultTableModel m = (DefaultTableModel) outOrderList.getModel();
        m.setRowCount(0);
        if (details == null) {
            return;
        }
        for (int i = 0; i < details.size(); i++) {
            ItemCallDetail detail = details.get(i);
            Object[] row = new Object[]{
                i + 1,
                detail.getItemType(),
                detail.getBillId(),
                detail.getCustomerName(),
                detail.getItemId(),
                detail.getItemName(),
                detail.getQuantity(),
                String.format("%,d đ", detail.getUnitPrice()),
                String.format("%,d đ", detail.getLineAmount()),
                detail.getCallDateTime() == null ? "" : dateTimeFormat.format(detail.getCallDateTime())
            };
            m.addRow(row);
        }
    }

    public void setStatisticPeriod(Date fromDate, Date toDate) {
        if (fromDate == null && toDate == null) {
            lbStatisticPeriod.setText("Kỳ thống kê: Tất cả thời gian");
            return;
        }

        String fromText = fromDate == null ? "..." : dateFormat.format(fromDate);
        String toText = toDate == null ? "..." : dateFormat.format(toDate);
        lbStatisticPeriod.setText("Kỳ thống kê: " + fromText + " - " + toText);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ItemDetailFrm().setVisible(true));
    }
}
