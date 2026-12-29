package bai4;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class FileTWrite extends Thread {
    private final String fileName;
    private final int count;

    public FileTWrite(String fileName) {
        this(fileName, 10);
    }

    public FileTWrite(String fileName, int count) {
        this.fileName = fileName;
        this.count = count;
    }

    @Override
    public void run() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
            for (int i = 0; i < count; i++) {
                int num = rand.nextInt(100);
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(num);
            }
            bw.write(sb.toString());
            bw.newLine();
            System.out.println("[Ghi xong] " + fileName + ": " + sb);
        } catch (IOException e) {
            System.err.println("Lỗi ghi file " + fileName + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        FileTWrite w1 = new FileTWrite("bai4_file1.txt");
        FileTWrite w2 = new FileTWrite("bai4_file2.txt");
        FileTWrite w3 = new FileTWrite("bai4_file3.txt");

        w1.start();
        w2.start();
        w3.start();

        w1.join();
        w2.join();
        w3.join();
        System.out.println("Đã hoàn thành ghi 3 tập tin đồng thời.");
    }
}
