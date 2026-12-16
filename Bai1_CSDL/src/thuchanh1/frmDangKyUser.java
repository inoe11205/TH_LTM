package thuchanh1;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class frmDangKyUser extends JFrame {
    private static final long serialVersionUID = 1L;

    private JTextField txtusername;
    private JPasswordField txtpassword;
    private JTextField txtduongdan;
    private JRadioButton cboread;
    private JRadioButton cbowrite;
    private JRadioButton cbofull;
    private JButton btndangky;
    private JButton btnthoat;

    public frmDangKyUser() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Đăng ký tài khoản");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(420, 290);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtusername = new JTextField(20);
        txtpassword = new JPasswordField(20);
        txtduongdan = new JTextField(20);

        cboread = new JRadioButton("Read", true);
        cbowrite = new JRadioButton("Write");
        cbofull = new JRadioButton("Full");

        ButtonGroup group = new ButtonGroup();
        group.add(cboread);
        group.add(cbowrite);
        group.add(cbofull);

        JPanel pnlQuyen = new JPanel();
        pnlQuyen.add(cboread);
        pnlQuyen.add(cbowrite);
        pnlQuyen.add(cbofull);

        btndangky = new JButton("Đăng ký");
        btnthoat = new JButton("Thoát");

        btndangky.addActionListener(e -> btndangkyActionPerformed());
        btnthoat.addActionListener(e -> dispose());

        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btndangky);
        pnlButtons.add(btnthoat);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        panel.add(new JLabel("Username"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtusername, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Password"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtpassword, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Đường dẫn"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtduongdan, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Quyền"), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(pnlQuyen, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(pnlButtons, gbc);

        setContentPane(panel);
    }

    private static String escapeSql(String value) {
        return value.replace("\\", "\\\\").replace("'", "''");
    }

    private void btndangkyActionPerformed() {
        String username = txtusername.getText().trim();
        String password = new String(txtpassword.getPassword());
        String duongdan = txtduongdan.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ Username và Password!");
            return;
        }

        int quyen;
        if (cboread.isSelected()) {
            quyen = 0;
        } else if (cbowrite.isSelected()) {
            quyen = 1;
        } else {
            quyen = 2;
        }

        DBAccess acc = new DBAccess();
        try {
            String sql = "insert into taikhoan values('"
                    + escapeSql(username) + "','"
                    + escapeSql(password) + "','"
                    + escapeSql(duongdan) + "',"
                    + quyen + ")";
            int kq = acc.Update(sql);
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Đăng ký User thành công.");
            } else {
                JOptionPane.showMessageDialog(this, "Đăng ký thất bại!");
            }
        } finally {
            acc.close();
        }
    }
}
