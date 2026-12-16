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

public class frmKiemTraDacDiemIP extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtIP;
    private JTextField txtketqua;

    public frmKiemTraDacDiemIP() {
        initComponents();
    }

    private void initComponents() {
        setTitle("3.2.5 - Chương trình kiểm tra đặc điểm IP");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(460, 210);
        setLocationRelativeTo(null);

        txtIP = new JTextField("127.0.0.1", 22);
        txtketqua = new JTextField(22);
        txtketqua.setEditable(false);

        JButton btnKiemTra = new JButton("Kiểm tra");
        JButton btnThoat = new JButton("Thoát");

        btnKiemTra.addActionListener(e -> btnKiemTraActionPerformed());
        btnThoat.addActionListener(e -> dispose());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập IP"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtIP, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(btnKiemTra, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Kết quả"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtketqua, gbc);

        gbc.gridx = 1; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(btnThoat, gbc);

        setContentPane(panel);
    }

    private void btnKiemTraActionPerformed() {
        try {
            InetAddress add = InetAddress.getByName(txtIP.getText().trim());
            InetAddress localhost = InetAddress.getLocalHost();
            if (add.equals(localhost)) {
                txtketqua.setText("Đây là địa chỉ Localhost");
            } else if (add.isMulticastAddress()) {
                txtketqua.setText("Đây là địa chỉ Multicast.");
            } else if (add.isLoopbackAddress()) {
                txtketqua.setText("Đây là địa chỉ Loopback.");
            } else {
                txtketqua.setText("Không thấy gì đặc biệt!");
            }
        } catch (UnknownHostException ex) {
            JOptionPane.showMessageDialog(this, "Địa chỉ IP không hợp lệ: " + ex.getMessage());
        }
    }
}
