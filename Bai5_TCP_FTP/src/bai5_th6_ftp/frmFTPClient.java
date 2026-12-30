package bai5_th6_ftp;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.Socket;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class frmFTPClient extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final int PORT = 10000;

    private JTextField txtDomain;
    private JTextField txtUser;
    private JPasswordField txtPass;
    private JList<String> lstClientPath;
    private JList<String> lstPath;

    private String clientDirPath;
    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;

    public frmFTPClient() {
        clientDirPath = System.getProperty("user.home");
        initComponents();
        refreshClientFolder();
    }

    private void initComponents() {
        setTitle("Bài 5.3.6 - FTP Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 460);
        setLocationRelativeTo(null);

        txtDomain = new JTextField("127.0.0.1", 15);
        txtUser = new JTextField("tu", 12);
        txtPass = new JPasswordField("tu", 12);
        lstClientPath = new JList<>();
        lstPath = new JList<>();

        JButton btnLogin = new JButton("Login");
        JButton btnBrowse = new JButton("Browse");
        JButton btnUpload = new JButton("Upload");
        JButton btnDownload = new JButton("Download");

        btnLogin.addActionListener(e -> loginAction());
        btnBrowse.addActionListener(e -> browseAction());
        btnUpload.addActionListener(e -> uploadAction());
        btnDownload.addActionListener(e -> downloadAction());

        JPanel pnlTop = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; pnlTop.add(new JLabel("Domain:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; pnlTop.add(txtDomain, gbc);
        gbc.gridx = 2; gbc.weightx = 0; pnlTop.add(btnUpload, gbc);
        gbc.gridx = 3; pnlTop.add(btnDownload, gbc);

        gbc.gridx = 0; gbc.gridy = 1; pnlTop.add(new JLabel("User:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; pnlTop.add(txtUser, gbc);
        gbc.gridx = 2; gbc.weightx = 0; pnlTop.add(btnLogin, gbc);
        gbc.gridx = 3; pnlTop.add(btnBrowse, gbc);

        gbc.gridx = 0; gbc.gridy = 2; pnlTop.add(new JLabel("Pass:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1; pnlTop.add(txtPass, gbc);

        JPanel pnlClient = new JPanel(new BorderLayout());
        pnlClient.add(new JLabel("Client's Folder"), BorderLayout.NORTH);
        pnlClient.add(new JScrollPane(lstClientPath), BorderLayout.CENTER);

        JPanel pnlServer = new JPanel(new BorderLayout());
        pnlServer.add(new JLabel("Server Folder"), BorderLayout.NORTH);
        pnlServer.add(new JScrollPane(lstPath), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, pnlClient, pnlServer);
        splitPane.setResizeWeight(0.5);

        setLayout(new BorderLayout(6, 6));
        add(pnlTop, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }

    private void loginAction() {
        try {
            closeConnection();
            socket = new Socket(txtDomain.getText().trim(), PORT);
            dos = new DataOutputStream(socket.getOutputStream());
            dis = new DataInputStream(socket.getInputStream());

            dos.writeUTF("DANGNHAP");
            dos.writeUTF(txtUser.getText().trim());
            dos.writeUTF(new String(txtPass.getPassword()));
            dos.flush();

            int res = dis.readInt();
            if (res == 1) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
                updateServerFolder();
            } else {
                String msg = dis.readUTF();
                JOptionPane.showMessageDialog(this, msg);
                closeConnection();
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi kết nối: " + ex.getMessage());
        }
    }

    private void browseAction() {
        JFileChooser fc = new JFileChooser(clientDirPath);
        fc.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                clientDirPath = fc.getSelectedFile().getCanonicalPath();
                refreshClientFolder();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        }
    }

    private void uploadAction() {
        if (dos == null || dis == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng Login trước!");
            return;
        }
        String fileName = lstClientPath.getSelectedValue();
        if (fileName == null) {
            JOptionPane.showMessageDialog(this, "Chọn một tập tin bên Client's Folder!");
            return;
        }
        File file = new File(clientDirPath, fileName);
        if (!file.isFile()) {
            JOptionPane.showMessageDialog(this, "Chỉ hỗ trợ upload tập tin!");
            return;
        }
        try {
            dos.writeUTF("UPLOAD");
            dos.writeUTF(file.getName());
            dos.writeLong(file.length());
            try (FileInputStream fis = new FileInputStream(file)) {
                byte[] buf = new byte[8192];
                int read;
                while ((read = fis.read(buf)) != -1) {
                    dos.write(buf, 0, read);
                }
            }
            dos.flush();

            String status = dis.readUTF();
            if ("DANHAN".equals(status)) {
                JOptionPane.showMessageDialog(this, "Đã gửi tập tin thành công!");
                updateServerFolder();
            } else {
                JOptionPane.showMessageDialog(this, "Gửi tập tin thất bại: " + status);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi upload: " + ex.getMessage());
        }
    }

    private void downloadAction() {
        if (dos == null || dis == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng Login trước!");
            return;
        }
        String fileName = lstPath.getSelectedValue();
        if (fileName == null) {
            JOptionPane.showMessageDialog(this, "Chọn một tập tin bên Server Folder!");
            return;
        }
        try {
            dos.writeUTF("DOWNLOAD");
            dos.writeUTF(fileName);
            dos.flush();

            long size = dis.readLong();
            if (size < 0) {
                JOptionPane.showMessageDialog(this, "Không tải được tập tin (không tồn tại hoặc là thư mục)!");
                return;
            }
            File dest = new File(clientDirPath, fileName);
            try (FileOutputStream fos = new FileOutputStream(dest)) {
                byte[] buf = new byte[8192];
                long remaining = size;
                while (remaining > 0) {
                    int toRead = (int) Math.min(buf.length, remaining);
                    int read = dis.read(buf, 0, toRead);
                    if (read == -1) {
                        throw new IOException("Mất kết nối giữa chừng");
                    }
                    fos.write(buf, 0, read);
                    remaining -= read;
                }
            }
            refreshClientFolder();
            JOptionPane.showMessageDialog(this, "Đã tải về: " + dest.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi download: " + ex.getMessage());
        }
    }

    private void updateServerFolder() throws IOException {
        int n = dis.readInt();
        DefaultListModel<String> dm = new DefaultListModel<>();
        for (int i = 0; i < n; i++) {
            dm.addElement(dis.readUTF());
        }
        lstPath.setModel(dm);
    }

    private void refreshClientFolder() {
        File dir = new File(clientDirPath);
        File[] files = dir.listFiles();
        DefaultListModel<String> dm = new DefaultListModel<>();
        if (files != null) {
            for (File f : files) {
                dm.addElement(f.getName());
            }
        }
        lstClientPath.setModel(dm);
    }

    private void closeConnection() {
        try {
            if (dos != null) {
                dos.writeUTF("THOAT");
                dos.flush();
            }
        } catch (IOException ignored) {
        }
        try {
            if (socket != null) {
                socket.close();
            }
        } catch (IOException ignored) {
        }
        socket = null;
        dis = null;
        dos = null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmFTPClient().setVisible(true));
    }
}
