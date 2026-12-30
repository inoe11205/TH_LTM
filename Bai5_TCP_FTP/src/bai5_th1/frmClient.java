package bai5_th1;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmClient extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtchuoi;
    private JTextField txtketqua;

    public frmClient() {
        initComponents();
        txtchuoi.requestFocus();
    }

    private void initComponents() {
        setTitle("Bài 5.3.1 - TCP Client (Chuyển chữ hoa)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 190);
        setLocationRelativeTo(null);

        txtchuoi = new JTextField(22);
        txtketqua = new JTextField(22);
        txtketqua.setEditable(false);

        JButton btnTruyen = new JButton("Truyền chuỗi");
        JButton btnThoat = new JButton("Thoát");

        btnTruyen.addActionListener(e -> btntruyenchuoiActionPerformed());
        btnThoat.addActionListener(e -> System.exit(0));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập chuỗi"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtchuoi, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Kết quả"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtketqua, gbc);

        JPanel pnlBtn = new JPanel();
        pnlBtn.add(btnTruyen);
        pnlBtn.add(btnThoat);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(pnlBtn, gbc);

        setContentPane(panel);
    }

    private void btntruyenchuoiActionPerformed() {
        String chuoi = txtchuoi.getText();
        try (Socket socket = new Socket("127.0.0.1", 1234);
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             Scanner in = new Scanner(socket.getInputStream(), "UTF-8")) {
            out.println(chuoi);
            if (in.hasNextLine()) {
                txtketqua.setText(in.nextLine().trim());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không kết nối được Server: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmClient().setVisible(true));
    }
}
