package bai3;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.Inet4Address;
import java.net.InetAddress;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class frmKiemTraIP extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtIP;

    public frmKiemTraIP() {
        initComponents();
    }

    private void initComponents() {
        setTitle("3.2.1 - Chương trình kiểm tra IP");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(460, 170);
        setLocationRelativeTo(null);

        txtIP = new JTextField("2001:0f68:0000:0000:0000:0000:1986:69af", 26);
        JButton btnKiemTra = new JButton("Kiểm tra");
        JButton btnThoat = new JButton("Thoát");

        btnKiemTra.addActionListener(e -> btnKiemTraActionPerformed());
        btnThoat.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập địa chỉ IP cần kiểm tra"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtIP, gbc);

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnKiemTra);
        pnlButtons.add(btnThoat);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private void btnKiemTraActionPerformed() {
        String ip = txtIP.getText().trim();
        try {
            InetAddress host = InetAddress.getByName(ip);
            if (host instanceof Inet4Address) {
                JOptionPane.showMessageDialog(this, "Đây là IPv4!");
            } else {
                JOptionPane.showMessageDialog(this, "Đây là IPv6!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Địa chỉ IP của bạn nhập sai!!!\n" + e);
        }
    }
}
