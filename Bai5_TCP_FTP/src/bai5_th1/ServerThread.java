package bai5_th1;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ServerThread implements Runnable {
    private final Socket socket;
    private final String name;
    private Scanner in;
    private PrintWriter out;

    public ServerThread(Socket socket, String name) throws IOException {
        this.socket = socket;
        this.name = name;
        this.in = new Scanner(this.socket.getInputStream(), "UTF-8");
        this.out = new PrintWriter(
                new java.io.OutputStreamWriter(this.socket.getOutputStream(), StandardCharsets.UTF_8), true);
        new Thread(this).start();
    }

    @Override
    public void run() {
        try {
            while (in.hasNextLine()) {
                String chuoi = in.nextLine().trim();
                out.println(chuoi.toUpperCase());
            }
        } catch (Exception e) {
            System.out.println(name + " has departed");
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }
}
