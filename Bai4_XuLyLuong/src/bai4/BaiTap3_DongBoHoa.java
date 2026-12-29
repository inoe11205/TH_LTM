package bai4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class BaiTap3_DongBoHoa {
    private static final String SHARED_FILE = "bai4_dongbo.txt";

    static class SharedFileController {
        private final String fileName;
        private boolean hasNewData = false;
        private boolean finished = false;

        public SharedFileController(String fileName) {
            this.fileName = fileName;
        }

        public synchronized void writeData(int round, String content) {
            while (hasNewData) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8))) {
                bw.write(content);
                bw.newLine();
                System.out.println("[Writer - Lần " + round + "] Đã ghi: " + content);
            } catch (IOException e) {
                System.err.println("Lỗi ghi file: " + e.getMessage());
            }
            hasNewData = true;
            notifyAll();
        }

        public synchronized void markFinished() {
            while (hasNewData) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            finished = true;
            notifyAll();
        }

        public synchronized boolean readNext(int round) {
            while (!hasNewData && !finished) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            if (!hasNewData && finished) {
                return false;
            }
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(new FileInputStream(fileName), StandardCharsets.UTF_8))) {
                String line = br.readLine();
                System.out.println("[Reader - Lần " + round + "] Đã đọc: " + line);
            } catch (IOException e) {
                System.err.println("Lỗi đọc file: " + e.getMessage());
            }
            hasNewData = false;
            notifyAll();
            return true;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SharedFileController controller = new SharedFileController(SHARED_FILE);
        int rounds = 5;

        Thread writerThread = new Thread(() -> {
            Random rand = new Random();
            for (int i = 1; i <= rounds; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < 5; j++) {
                    if (j > 0) {
                        sb.append(" ");
                    }
                    sb.append(rand.nextInt(100));
                }
                controller.writeData(i, sb.toString());
            }
            controller.markFinished();
        });

        Thread readerThread = new Thread(() -> {
            int round = 1;
            while (controller.readNext(round)) {
                round++;
            }
        });

        readerThread.start();
        writerThread.start();

        writerThread.join();
        readerThread.join();
        System.out.println("Hoàn thành kiểm tra đồng bộ hóa ghi/đọc trên cùng tập tin " + SHARED_FILE);
    }
}
