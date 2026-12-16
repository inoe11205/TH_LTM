package bai3;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.InetAddress;
import java.net.UnknownHostException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class frmTimIPMayCucBo extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtIP;

    public frmTimIPMayCucBo() {
        initComponents();
    }

    private void initComponents() {
        setTitle("3.2.4 - Chương trình tìm IP của máy cục bộ");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 170);
        setLocationRelativeTo(null);

        txtIP = new JTextField(20);
        txtIP.setEditable(false);

        JButton btnTimIP = new JButton("Tìm IP");
        JButton btnThoat = new JButton("Thoát");

        btnTimIP.addActionListener(e -> btnTimIPActionPerformed());
        btnThoat.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("IP của máy cục bộ"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtIP, gbc);

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnTimIP);
        pnlButtons.add(btnThoat);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private void btnTimIPActionPerformed() {
        try {
            InetAddress addr = InetAddress.getLocalHost();
            txtIP.setText(addr.getHostAddress());
        } catch (UnknownHostException e) {
            JOptionPane.showMessageDialog(this, "Lỗi!!!");
        }
    }
}
