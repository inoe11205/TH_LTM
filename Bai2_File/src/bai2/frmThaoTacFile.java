package bai2;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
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

public class frmThaoTacFile extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtFileName;
    private JTextField txtNhapChuoi;
    private JTextArea txtNoiDungFile;

    public frmThaoTacFile() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Bài 2.2 - Đọc/Ghi File Nhị phân & Văn bản");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLocationRelativeTo(null);

        txtFileName = new JTextField(System.getProperty("user.home") + File.separator + "Test.txt", 25);
        txtNhapChuoi = new JTextField("1234567890", 25);
        txtNoiDungFile = new JTextArea(5, 25);
        txtNoiDungFile.setEditable(false);

        JButton btDocNhiPhan = new JButton("Đọc File nhị phân");
        JButton btVietNhiPhan = new JButton("Ghi File nhị phân");
        JButton btDocVanBan = new JButton("Đọc File văn bản");
        JButton btVietVanBan = new JButton("Ghi File văn bản");

        btVietNhiPhan.addActionListener(e -> btVietFileNhiPhanActionPerformed());
        btDocNhiPhan.addActionListener(e -> btDocFileNhiPhanActionPerformed());
        btVietVanBan.addActionListener(e -> btVietFileVanBanActionPerformed());
        btDocVanBan.addActionListener(e -> btDocFileVanBanActionPerformed());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập tên tập tin:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtFileName, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Nhập chuỗi:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtNhapChuoi, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Nội dung file:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(txtNoiDungFile), gbc);

        JPanel pnlButtons = new JPanel(new GridBagLayout());
        GridBagConstraints bg = new GridBagConstraints();
        bg.insets = new Insets(4, 6, 4, 6);
        bg.fill = GridBagConstraints.HORIZONTAL;
        bg.gridx = 0; bg.gridy = 0; pnlButtons.add(btDocNhiPhan, bg);
        bg.gridx = 1; bg.gridy = 0; pnlButtons.add(btVietNhiPhan, bg);
        bg.gridx = 0; bg.gridy = 1; pnlButtons.add(btDocVanBan, bg);
        bg.gridx = 1; bg.gridy = 1; pnlButtons.add(btVietVanBan, bg);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.weighty = 0; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private void btVietFileNhiPhanActionPerformed() {
        File file = new File(txtFileName.getText().trim());
        byte[] data = txtNhapChuoi.getText().getBytes(StandardCharsets.UTF_8);
        try (FileOutputStream fo = new FileOutputStream(file)) {
            fo.write(data);
            JOptionPane.showMessageDialog(this, "Đã ghi file nhị phân thành công!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi ghi file: " + e.getMessage());
        }
    }

    private void btDocFileNhiPhanActionPerformed() {
        File file = new File(txtFileName.getText().trim());
        try (FileInputStream fi = new FileInputStream(file);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            byte[] buf = new byte[1024];
            int len;
            while ((len = fi.read(buf)) != -1) {
                baos.write(buf, 0, len);
            }
            txtNoiDungFile.setText(new String(baos.toByteArray(), StandardCharsets.UTF_8));
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi đọc file: " + e.getMessage());
        }
    }

    private void btVietFileVanBanActionPerformed() {
        File file = new File(txtFileName.getText().trim());
        try (OutputStreamWriter fw = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            fw.write(txtNhapChuoi.getText());
            JOptionPane.showMessageDialog(this, "Đã ghi file văn bản thành công!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi ghi file: " + e.getMessage());
        }
    }

    private void btDocFileVanBanActionPerformed() {
        File file = new File(txtFileName.getText().trim());
        StringBuilder sb = new StringBuilder();
        char[] ca = new char[1024];
        try (InputStreamReader fr = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8)) {
            int len;
            while ((len = fr.read(ca)) != -1) {
                sb.append(ca, 0, len);
            }
            txtNoiDungFile.setText(sb.toString());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Lỗi đọc file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmThaoTacFile().setVisible(true));
    }
}
