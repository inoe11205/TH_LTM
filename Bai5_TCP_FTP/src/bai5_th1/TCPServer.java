package bai5_th1;

import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    static final int PORT = 1234;
    private ServerSocket server;

    public TCPServer() {
        try {
            server = new ServerSocket(PORT);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void action() {
        if (server == null) {
            return;
        }
        int i = 0;
        System.out.println("Server listening on port " + PORT + "...");
        try {
            Socket socket;
            while ((socket = server.accept()) != null) {
                new ServerThread(socket, "Client#" + i);
                System.out.printf("Thread for Client#%d generating...%n", i++);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new TCPServer().action();
    }
}
