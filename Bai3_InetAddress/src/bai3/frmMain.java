package bai3;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

public class frmMain extends JFrame {
    private static final long serialVersionUID = 1L;

    public frmMain() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Thực hành lập trình mạng - Bài 3 (InetAddress)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu menuHeThong = new JMenu("Hệ thống");
        JMenuItem itemThoat = new JMenuItem("Thoát");
        itemThoat.addActionListener(e -> System.exit(0));
        menuHeThong.add(itemThoat);

        JMenu menuChucNang = new JMenu("Chức năng");
        JMenuItem itemBai1 = new JMenuItem("Kiểm tra IP (IPv4 / IPv6)");
        JMenuItem itemBai2 = new JMenuItem("Tìm IP của tên miền");
        JMenuItem itemBai3 = new JMenuItem("Tìm tên miền của IP");
        JMenuItem itemBai4 = new JMenuItem("Tìm IP của máy cục bộ");
        JMenuItem itemBai5 = new JMenuItem("Kiểm tra đặc điểm IP");
        JMenuItem itemBai6 = new JMenuItem("Kiểm tra 2 tên miền");

        itemBai1.addActionListener(e -> new frmKiemTraIP().setVisible(true));
        itemBai2.addActionListener(e -> new frmTimIPTenMien().setVisible(true));
        itemBai3.addActionListener(e -> new frmTimTenMienCuaIP().setVisible(true));
        itemBai4.addActionListener(e -> new frmTimIPMayCucBo().setVisible(true));
        itemBai5.addActionListener(e -> new frmKiemTraDacDiemIP().setVisible(true));
        itemBai6.addActionListener(e -> new frmKiemTra2TenMien().setVisible(true));

        menuChucNang.add(itemBai1);
        menuChucNang.add(itemBai2);
        menuChucNang.add(itemBai3);
        menuChucNang.add(itemBai4);
        menuChucNang.add(itemBai5);
        menuChucNang.add(itemBai6);

        menuBar.add(menuHeThong);
        menuBar.add(menuChucNang);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmMain().setVisible(true));
    }
}
