package thuchanh1;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.ResultSet;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class frmDangNhap extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtusername;
    private JPasswordField txtpassword;
    private JButton btndangnhap;
    private JButton btnthoat;

    public frmDangNhap() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Đăng nhập");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(380, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtusername = new JTextField(18);
        txtpassword = new JPasswordField(18);

        btndangnhap = new JButton("Đăng nhập");
        btnthoat = new JButton("Thoát");

        btndangnhap.addActionListener(e -> btndangnhapActionPerformed());
        btnthoat.addActionListener(e -> dispose());

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btndangnhap);
        pnlButtons.add(btnthoat);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Username"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtusername, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Password"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtpassword, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private static String escapeSql(String value) {
        return value.replace("\\", "\\\\").replace("'", "''");
    }

    private void btndangnhapActionPerformed() {
        DBAccess acc = new DBAccess();
        try {
            String username = txtusername.getText().trim();
            String password = new String(txtpassword.getPassword());
            String sql = "select * from taikhoan where username='"
                    + escapeSql(username) + "' and password='"
                    + escapeSql(password) + "'";
            ResultSet rs = acc.Query(sql);
            if (rs != null && rs.next()) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
            } else {
                JOptionPane.showMessageDialog(this, "Đăng nhập thất bại!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
        } finally {
            acc.close();
        }
    }
}
