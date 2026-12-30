package bai5_th2;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmClient extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtso1;
    private JTextField txtso2;
    private JComboBox<String> cbopheptoan;
    private JTextField txtketqua;

    public frmClient() {
        initComponents();
        txtso1.requestFocus();
    }

    private void initComponents() {
        setTitle("Bài 5.3.2 - TCP Client (Tính toán 2 số)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 200);
        setLocationRelativeTo(null);

        txtso1 = new JTextField(8);
        txtso2 = new JTextField(8);
        cbopheptoan = new JComboBox<>(new String[] {"+", "-", "*", "/"});
        txtketqua = new JTextField(16);
        txtketqua.setEditable(false);

        JButton btnTinh = new JButton("Tính");
        JButton btnThoat = new JButton("Thoát");

        btnTinh.addActionListener(e -> btntinhActionPerformed());
        btnThoat.addActionListener(e -> System.exit(0));

        JPanel pnlInput = new JPanel();
        pnlInput.add(txtso1);
        pnlInput.add(cbopheptoan);
        pnlInput.add(txtso2);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập phép tính"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(pnlInput, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Kết quả"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtketqua, gbc);

        JPanel pnlBtn = new JPanel();
        pnlBtn.add(btnTinh);
        pnlBtn.add(btnThoat);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(pnlBtn, gbc);

        setContentPane(panel);
    }

    private void btntinhActionPerformed() {
        try {
            int so1 = Integer.parseInt(txtso1.getText().trim());
            int so2 = Integer.parseInt(txtso2.getText().trim());
            String pheptoan = cbopheptoan.getSelectedItem().toString();
            String chuoi = so1 + "@" + pheptoan + "@" + so2;

            try (Socket socket = new Socket("127.0.0.1", 1235);
                 PrintWriter out = new PrintWriter(
                         new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
                 Scanner in = new Scanner(socket.getInputStream(), "UTF-8")) {
                out.println(chuoi);
                if (in.hasNextLine()) {
                    txtketqua.setText(in.nextLine().trim());
                }
            }
        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số nguyên hợp lệ!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Không kết nối được Server: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmClient().setVisible(true));
    }
}
