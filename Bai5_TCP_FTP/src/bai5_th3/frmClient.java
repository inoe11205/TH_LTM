package bai5_th3;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmClient extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtHost;
    private JTextField txtPortGui;
    private JTextField txtNick;
    private JTextArea txtchat;
    private JTextArea txtsend;

    public frmClient() {
        this(1236, 1236);
    }

    public frmClient(int listenPort, int targetPort) {
        initComponents(listenPort, targetPort);
        txtHost.requestFocus();
        ThreadChat obj = new ThreadChat(listenPort);
        obj.chat = this;
    }

    private void initComponents(int listenPort, int targetPort) {
        setTitle("Bài 5.3.3 - TCP Chat (Lắng nghe port " + listenPort + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 420);
        setLocationRelativeTo(null);

        txtHost = new JTextField("127.0.0.1", 16);
        txtPortGui = new JTextField(String.valueOf(targetPort), 6);
        txtNick = new JTextField("User", 16);
        txtchat = new JTextArea(10, 30);
        txtchat.setEditable(false);
        txtsend = new JTextArea(3, 24);

        JButton btnSend = new JButton("Send");
        JButton btnThoat = new JButton("Thoát");

        btnSend.addActionListener(e -> btnsendActionPerformed());
        btnThoat.addActionListener(e -> System.exit(0));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập IP máy chủ"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtHost, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(txtPortGui, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Nhập Nick"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2; gbc.weightx = 1;
        panel.add(txtNick, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        gbc.weighty = 1; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txtchat), gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.weighty = 0; gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txtsend), gbc);

        JPanel pnlBtn = new JPanel(new GridBagLayout());
        GridBagConstraints bg = new GridBagConstraints();
        bg.insets = new Insets(2, 2, 2, 2);
        bg.fill = GridBagConstraints.HORIZONTAL;
        bg.gridx = 0; bg.gridy = 0; pnlBtn.add(btnSend, bg);
        bg.gridx = 0; bg.gridy = 1; pnlBtn.add(btnThoat, bg);

        gbc.gridx = 2; gbc.gridy = 3; gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.VERTICAL;
        panel.add(pnlBtn, gbc);

        setContentPane(panel);
    }

    public void Hienthi(String str) {
        txtchat.append(str);
    }

    private void btnsendActionPerformed() {
        String chuoi = txtsend.getText().trim();
        if (chuoi.isEmpty()) {
            return;
        }
        String nick = txtNick.getText().trim();
        String host = txtHost.getText().trim();
        int port;
        try {
            port = Integer.parseInt(txtPortGui.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Port không hợp lệ!");
            return;
        }

        try (Socket socket = new Socket(host, port);
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {
            String msg = nick + ": " + chuoi;
            out.println(msg);
            txtchat.append(msg + "\n");
            txtsend.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gửi thất bại: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmClient().setVisible(true));
    }
}
