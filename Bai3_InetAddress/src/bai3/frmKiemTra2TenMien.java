package bai3;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class frmKiemTra2TenMien extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txttenmien1;
    private JTextField txttenmien2;

    public frmKiemTra2TenMien() {
        initComponents();
    }

    private void initComponents() {
        setTitle("3.2.6 - Chương trình kiểm tra IP của 2 tên miền");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(460, 200);
        setLocationRelativeTo(null);

        txttenmien1 = new JTextField("google.com", 22);
        txttenmien2 = new JTextField("www.google.com", 22);

        JButton btnKiemTra = new JButton("Kiểm tra");
        JButton btnThoat = new JButton("Thoát");

        btnKiemTra.addActionListener(e -> btnKiemTraActionPerformed());
        btnThoat.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Tên miền thứ nhất"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txttenmien1, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Tên miền thứ hai"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txttenmien2, gbc);

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnKiemTra);
        pnlButtons.add(btnThoat);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private void btnKiemTraActionPerformed() {
        try {
            InetAddress[] add1 = InetAddress.getAllByName(txttenmien1.getText().trim());
            InetAddress[] add2 = InetAddress.getAllByName(txttenmien2.getText().trim());
            if (Arrays.equals(add1, add2)) {
                JOptionPane.showMessageDialog(this, "Hai tên miền có cùng địa chỉ IP");
            } else {
                JOptionPane.showMessageDialog(this, "Hai tên miền không cùng địa chỉ IP");
            }
        } catch (UnknownHostException e) {
            JOptionPane.showMessageDialog(this, e.toString());
        }
    }
}
