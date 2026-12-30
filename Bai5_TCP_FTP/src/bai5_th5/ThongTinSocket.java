package bai5_th5;

import java.io.IOException;
import java.net.Socket;

public class ThongTinSocket {
    public static void main(String[] args) {
        String host = args.length > 0 ? args[0] : "www.google.com";
        int port = 80;

        System.out.println("Đang kết nối tới " + host + ":" + port + " ...");
        try (Socket socket = new Socket(host, port)) {
            System.out.println("--- Thông tin Socket máy cục bộ (Local) ---");
            System.out.println("Local Address : " + socket.getLocalAddress().getHostAddress());
            System.out.println("Local Port    : " + socket.getLocalPort());

            System.out.println("--- Thông tin Socket máy đích (Remote) ---");
            System.out.println("Remote Host   : " + socket.getInetAddress().getHostName());
            System.out.println("Remote IP     : " + socket.getInetAddress().getHostAddress());
            System.out.println("Remote Port   : " + socket.getPort());
        } catch (IOException e) {
            System.err.println("Không kết nối được tới " + host + ":" + port + " -> " + e.getMessage());
        }
    }
}
