package thuchanh1;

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
        setTitle("Quản lý tài khoản - Bài 1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 320);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuHeThong = new JMenu("Hệ Thống");

        JMenuItem itemDangKy = new JMenuItem("Đăng ký");
        JMenuItem itemDangNhap = new JMenuItem("Đăng nhập");
        JMenuItem itemThoat = new JMenuItem("Thoát");

        itemDangKy.addActionListener(e -> new frmDangKyUser().setVisible(true));
        itemDangNhap.addActionListener(e -> new frmDangNhap().setVisible(true));
        itemThoat.addActionListener(e -> System.exit(0));

        menuHeThong.add(itemDangKy);
        menuHeThong.add(itemDangNhap);
        menuHeThong.addSeparator();
        menuHeThong.add(itemThoat);

        menuBar.add(menuHeThong);
        setJMenuBar(menuBar);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmMain().setVisible(true));
    }
}
