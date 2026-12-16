package bai2;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmThaoTacThuMuc extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtpath;
    private JTextField txtkytu;
    private JList<String> list_file;
    private JFileChooser fcpath;

    public frmThaoTacThuMuc() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Bài 2.1 - Thao tác với thư mục");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        fcpath = new JFileChooser();
        txtpath = new JTextField(System.getProperty("user.home"), 25);
        txtkytu = new JTextField(15);
        list_file = new JList<>();

        JButton btnChonDuongDan = new JButton("Chọn đường dẫn");
        JButton btnLietKe = new JButton("Liệt kê danh sách file");

        btnChonDuongDan.addActionListener(e -> btnChonDuongDanActionPerformed());
        btnLietKe.addActionListener(e -> btnLietKeActionPerformed());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Nhập đường dẫn"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtpath, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(btnChonDuongDan, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Lọc bỏ các file không chứa ký tự"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtkytu, gbc);
        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(btnLietKe, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        gbc.weightx = 1; gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(new JScrollPane(list_file), gbc);

        setContentPane(panel);
    }

    private void btnChonDuongDanActionPerformed() {
        fcpath.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (fcpath.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                txtpath.setText(fcpath.getSelectedFile().getCanonicalPath());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, ex.toString());
            }
        }
    }

    private void btnLietKeActionPerformed() {
        File dir = new File(txtpath.getText().trim());
        String kyTu = txtkytu.getText().trim();

        FileFilter filter = file -> kyTu.isEmpty() || file.getName().contains(kyTu);
        File[] dsFile = dir.listFiles(filter);

        if (dsFile == null) {
            JOptionPane.showMessageDialog(null, "Sai đường dẫn!");
            return;
        }

        DefaultListModel<String> dm = new DefaultListModel<>();
        for (File file : dsFile) {
            dm.addElement(file.getName());
        }
        list_file.setModel(dm);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmThaoTacThuMuc().setVisible(true));
    }
}
