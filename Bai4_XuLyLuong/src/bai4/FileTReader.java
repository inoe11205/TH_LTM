package bai4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class FileTReader extends Thread {
    private final String fileName;

    public FileTReader(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void run() {
        File file = new File(fileName);
        if (!file.exists()) {
            System.err.println("Không tìm thấy tập tin: " + fileName + " (Hãy chạy FileTWrite trước hoặc tạo file)");
            return;
        }
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                if (content.length() > 0) {
                    content.append(System.lineSeparator());
                }
                content.append(line);
            }
            System.out.println("[Đọc từ " + fileName + "]: " + content);
        } catch (IOException e) {
            System.err.println("Lỗi đọc file " + fileName + ": " + e.getMessage());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Đảm bảo có sẵn 3 file nếu chưa chạy FileTWrite trước đó
        String[] files = {"bai4_file1.txt", "bai4_file2.txt", "bai4_file3.txt"};
        for (String f : files) {
            if (!new File(f).exists()) {
                FileTWrite init = new FileTWrite(f);
                init.start();
                init.join();
            }
        }

        FileTReader r1 = new FileTReader("bai4_file1.txt");
        FileTReader r2 = new FileTReader("bai4_file2.txt");
        FileTReader r3 = new FileTReader("bai4_file3.txt");

        r1.start();
        r2.start();
        r3.start();

        r1.join();
        r2.join();
        r3.join();
        System.out.println("Đã hoàn thành đọc 3 tập tin đồng thời.");
    }
}
