package bai5_th4;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmQuetPort extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtDomain;
    private JTextField txtFromPort;
    private JTextField txtToPort;
    private JTextArea txtPorts;
    private JButton btnKiemTra;

    public frmQuetPort() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Bài 5.3.4 - Kiểm tra Port hoạt động");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 360);
        setLocationRelativeTo(null);

        txtDomain = new JTextField("127.0.0.1", 18);
        txtFromPort = new JTextField("1", 6);
        txtToPort = new JTextField("1024", 6);
        txtPorts = new JTextArea(10, 30);
        txtPorts.setEditable(false);

        btnKiemTra = new JButton("Kiểm tra");
        JButton btnDong = new JButton("Đóng");

        btnKiemTra.addActionListener(e -> btnKiemTraActionPerformed());
        btnDong.addActionListener(e -> System.exit(0));

        JPanel pnlRange = new JPanel();
        pnlRange.add(new JLabel("Từ port:"));
        pnlRange.add(txtFromPort);
        pnlRange.add(new JLabel("Đến port:"));
        pnlRange.add(txtToPort);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Tên miền / IP:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtDomain, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(btnKiemTra, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3;
        panel.add(pnlRange, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        panel.add(new JLabel("Danh sách port hoạt động:"), gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        gbc.weighty = 1; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txtPorts), gbc);

        gbc.gridx = 2; gbc.gridy = 4; gbc.gridwidth = 1;
        gbc.weighty = 0; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(btnDong, gbc);

        setContentPane(panel);
    }

    private void btnKiemTraActionPerformed() {
        String host = txtDomain.getText().trim();
        int fromPort;
        int toPort;
        try {
            fromPort = Integer.parseInt(txtFromPort.getText().trim());
            toPort = Integer.parseInt(txtToPort.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Số port không hợp lệ!");
            return;
        }

        txtPorts.setText("Đang quét từ port " + fromPort + " đến " + toPort + "...\n");
        btnKiemTra.setEnabled(false);

        new Thread(() -> {
            try {
                java.net.InetAddress.getByName(host);
            } catch (UnknownHostException ex) {
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this, "Không tìm thấy host: " + ex.getMessage());
                    btnKiemTra.setEnabled(true);
                });
                return;
            }

            for (int port = fromPort; port <= toPort; port++) {
                final int p = port;
                try (Socket s = new Socket()) {
                    s.connect(new InetSocketAddress(host, p), 50);
                    SwingUtilities.invokeLater(() -> txtPorts.append("Port đang mở: " + p + "\n"));
                } catch (IOException ignored) {
                }
            }
            SwingUtilities.invokeLater(() -> {
                txtPorts.append("Hoàn tất quét port.\n");
                btnKiemTra.setEnabled(true);
            });
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmQuetPort().setVisible(true));
    }
}
