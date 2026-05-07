package statistic;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import statistic.controller.StatisticController;
import statistic.model.FoodStat;
import statistic.model.ItemCallDetail;

public class StatisticFrm extends JFrame {

    public JSpinner inStartDate, inEndDate;
    public JButton btnThongKe, btnClose;
    public JTable outBestsellerList;
    private final DefaultTableModel tableModel;
    private final StatisticController controller;

    public StatisticFrm() {
        setTitle("Thống kê món ăn bán chạy");
        setSize(750, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Top panel for date selection
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Từ ngày:"));
        inStartDate = createDateSpinner();
        topPanel.add(inStartDate);
        topPanel.add(new JLabel("Đến ngày:"));
        inEndDate = createDateSpinner();
        topPanel.add(inEndDate);
        btnThongKe = new JButton("Thống kê");
        topPanel.add(btnThongKe);
        add(topPanel, BorderLayout.NORTH);

        // Table for statistics
        String[] columns = {"STT", "Mã món ăn", "Loại", "Tên món ăn", "Tổng lượt bán", "Tổng doanh thu"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        outBestsellerList = new JTable(tableModel);
        outBestsellerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        outBestsellerList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    showDetailDialog(outBestsellerList.rowAtPoint(e.getPoint()));
                }
            }
        });
        JScrollPane scrollPane = new JScrollPane(outBestsellerList);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        btnClose = new JButton("Đóng");
        bottomPanel.add(btnClose);
        add(bottomPanel, BorderLayout.SOUTH);

        // Initialize controller and load data from DB
        controller = new StatisticController();
        loadStatisticData();

        btnThongKe.addActionListener(e -> loadStatisticData());
        btnClose.addActionListener(e -> dispose());
    }

    private void loadStatisticData() {
        tableModel.setRowCount(0);
        List<FoodStat> list = controller.getFoodStats(getStartDate(), getEndDate());
        for (int i = 0; i < list.size(); i++) {
            FoodStat f = list.get(i);
            Object[] row = new Object[6];
            row[0] = i + 1;
            row[1] = f.getItemId();
            row[2] = f.getCategory();
            row[3] = f.getItemName();
            row[4] = f.getTotalSold();
            row[5] = String.format("%,d đ", f.getTotalRevenue());
            tableModel.addRow(row);
        }
    }

    private void showDetailDialog(int row) {
        if (row == -1) {
            return;
        }
        String foodId = tableModel.getValueAt(row, 1).toString();
        Date fromDate = getStartDate();
        Date toDate = getEndDate();
        FoodStat f = controller.getFoodStatById(foodId, fromDate, toDate);
        ItemDetailFrm detailFrm = new ItemDetailFrm();
        detailFrm.setFoodStat(f);
        detailFrm.setStatisticPeriod(fromDate, toDate);
        List<ItemCallDetail> details = controller.getItemCallDetails(foodId, fromDate, toDate);
        detailFrm.setCallDetails(details);
        detailFrm.setTitle("Chi tiết món ăn: " + foodId);
        detailFrm.setVisible(true);
    }

    private JSpinner createDateSpinner() {
        SpinnerDateModel model = new SpinnerDateModel();
        JSpinner spinner = new JSpinner(model);
        spinner.setEditor(new JSpinner.DateEditor(spinner, "dd/MM/yyyy"));
        return spinner;
    }

    private Date getStartDate() {
        return (Date) inStartDate.getValue();
    }

    private Date getEndDate() {
        return (Date) inEndDate.getValue();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StatisticFrm().setVisible(true));
    }
}
