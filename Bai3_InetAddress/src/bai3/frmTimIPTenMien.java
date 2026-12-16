package bai3;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class frmTimIPTenMien extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txttenmien;
    private JList<String> list_IP;

    public frmTimIPTenMien() {
        initComponents();
    }

    private void initComponents() {
        setTitle("3.2.2 - Chương trình tìm IP của tên miền");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(480, 320);
        setLocationRelativeTo(null);

        txttenmien = new JTextField("www.google.com", 22);
        list_IP = new JList<>();
        JButton btnTimIP = new JButton("Tìm IP");
        JButton btnThoat = new JButton("Thoát");

        btnTimIP.addActionListener(e -> btnTimIPActionPerformed());
        btnThoat.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập tên miền"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txttenmien, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        panel.add(btnTimIP, gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1; gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(list_IP), gbc);

        gbc.gridx = 1; gbc.gridy = 2; gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(btnThoat, gbc);

        setContentPane(panel);
    }

    private void btnTimIPActionPerformed() {
        try {
            InetAddress[] addr = InetAddress.getAllByName(txttenmien.getText().trim());
            DefaultListModel<String> dm = new DefaultListModel<>();
            for (InetAddress a : addr) {
                dm.addElement(a.getHostAddress());
            }
            list_IP.setModel(dm);
        } catch (UnknownHostException e) {
            JOptionPane.showMessageDialog(this, "Địa chỉ của bạn nhập sai!!!");
        }
    }
}
