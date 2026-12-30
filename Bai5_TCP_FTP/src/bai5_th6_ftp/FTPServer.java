package bai5_th6_ftp;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class FTPServer {
    public static final int PORT = 10000;
    private static final String DEFAULT_USER = "tu";
    private static final String DEFAULT_PASS = "tu";

    public static void main(String[] args) {
        String serverDirPath = System.getProperty("user.home");
        System.out.println("FTP Server đang lắng nghe tại port " + PORT + " (Thư mục: " + serverDirPath + ")");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Client kết nối: " + client.getRemoteSocketAddress());
                new Thread(() -> handleClient(client, serverDirPath)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket socket, String serverDirPath) {
        try (DataInputStream dis = new DataInputStream(socket.getInputStream());
             DataOutputStream dos = new DataOutputStream(socket.getOutputStream())) {

            boolean loggedIn = false;
            boolean running = true;

            while (running) {
                String cmd = dis.readUTF();
                switch (cmd) {
                    case "DANGNHAP": {
                        String user = dis.readUTF();
                        String pass = dis.readUTF();
                        if (DEFAULT_USER.equals(user) && DEFAULT_PASS.equals(pass)) {
                            loggedIn = true;
                            dos.writeInt(1);
                            sendFileList(serverDirPath, dos);
                        } else {
                            dos.writeInt(0);
                            dos.writeUTF("Đăng nhập không thành công!");
                        }
                        dos.flush();
                        break;
                    }
                    case "UPLOAD": {
                        if (!loggedIn) {
                            dos.writeUTF("CHUA_DANG_NHAP");
                            dos.flush();
                            break;
                        }
                        String fileName = dis.readUTF();
                        long size = dis.readLong();
                        File dest = new File(serverDirPath, fileName);
                        try (FileOutputStream fos = new FileOutputStream(dest)) {
                            copyBytes(dis, fos, size);
                        }
                        dos.writeUTF("DANHAN");
                        sendFileList(serverDirPath, dos);
                        dos.flush();
                        System.out.println("Đã nhận file upload: " + dest.getAbsolutePath());
                        break;
                    }
                    case "DOWNLOAD": {
                        if (!loggedIn) {
                            dos.writeLong(-1);
                            dos.flush();
                            break;
                        }
                        String fileName = dis.readUTF();
                        File src = new File(serverDirPath, fileName);
                        if (!src.exists() || !src.isFile()) {
                            dos.writeLong(-1);
                            dos.flush();
                            break;
                        }
                        dos.writeLong(src.length());
                        try (FileInputStream fis = new FileInputStream(src)) {
                            copyBytes(fis, dos, src.length());
                        }
                        dos.flush();
                        System.out.println("Đã gửi file download: " + src.getAbsolutePath());
                        break;
                    }
                    case "THOAT":
                    default:
                        running = false;
                        break;
                }
            }
        } catch (IOException e) {
            System.out.println("Client ngắt kết nối: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }

    private static void sendFileList(String dirPath, DataOutputStream dos) throws IOException {
        File dir = new File(dirPath);
        File[] files = dir.listFiles();
        if (files == null) {
            dos.writeInt(0);
            return;
        }
        dos.writeInt(files.length);
        for (File f : files) {
            dos.writeUTF(f.getName());
        }
    }

    private static void copyBytes(java.io.InputStream in, java.io.OutputStream out, long size) throws IOException {
        byte[] buf = new byte[8192];
        long remaining = size;
        while (remaining > 0) {
            int toRead = (int) Math.min(buf.length, remaining);
            int read = in.read(buf, 0, toRead);
            if (read == -1) {
                throw new IOException("Kết thúc luồng dữ liệu sớm");
            }
            out.write(buf, 0, read);
            remaining -= read;
        }
    }
}
