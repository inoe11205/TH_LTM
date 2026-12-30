package bai5_th3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class ThreadChat implements Runnable {
    private ServerSocket server;
    private Socket socket;
    public frmClient chat;
    private final int port;

    public ThreadChat(int port) {
        this.port = port;
        try {
            server = new ServerSocket(port);
        } catch (Exception e) {
            e.printStackTrace();
        }
        new Thread(this).start();
    }

    @Override
    public void run() {
        if (server == null) {
            return;
        }
        try {
            while (true) {
                socket = server.accept();
                try (Scanner in = new Scanner(socket.getInputStream(), "UTF-8")) {
                    if (in.hasNextLine()) {
                        String chuoi = in.nextLine().trim();
                        if (chat != null) {
                            SwingUtilities.invokeLater(() -> chat.Hienthi(chuoi + "\n"));
                        }
                    }
                } finally {
                    try {
                        socket.close();
                    } catch (IOException ignored) {
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("ThreadChat port " + port + " stopped: " + e.getMessage());
        }
    }
}
