package statistic;

import java.awt.*;
import javax.swing.*;

public class HomeFrm extends JFrame {

    public JButton subStatistic;

    public HomeFrm() {
        setTitle("Trang chủ quản lý nhà hàng");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        JLabel label = new JLabel("Chào mừng đến với hệ thống quản lý nhà hàng!");
        add(label);
        subStatistic = new JButton("Thống kê món ăn bán chạy");
        add(subStatistic);

        subStatistic.addActionListener(e -> {
            StatisticFrm statisticFrm = new StatisticFrm();
            statisticFrm.setVisible(true);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HomeFrm().setVisible(true));
    }
}
