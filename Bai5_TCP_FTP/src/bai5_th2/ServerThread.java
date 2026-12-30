package bai5_th2;

import java.io.IOException;
import java.io.OutputStreamWriter;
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
                new OutputStreamWriter(this.socket.getOutputStream(), StandardCharsets.UTF_8), true);
        new Thread(this).start();
    }

    @Override
    public void run() {
        try {
            while (in.hasNextLine()) {
                String chuoi = in.nextLine().trim();
                try (Scanner sc = new Scanner(chuoi)) {
                    sc.useDelimiter("@");
                    int so1 = sc.nextInt();
                    String pheptoan = sc.next();
                    int so2 = sc.nextInt();
                    if (pheptoan.equals("+")) {
                        out.println(so1 + so2);
                    } else if (pheptoan.equals("-")) {
                        out.println(so1 - so2);
                    } else if (pheptoan.equals("*")) {
                        out.println(so1 * so2);
                    } else if (pheptoan.equals("/")) {
                        if (so2 == 0) {
                            out.println("Loi chia cho 0");
                        } else {
                            out.println((float) so1 / so2);
                        }
                    } else {
                        out.println("Phep toan khong hop le");
                    }
                }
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
