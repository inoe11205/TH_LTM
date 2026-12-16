package bai2;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BaiTapThem2_TachFile {
    private static final int MAX_CHUNK_SIZE = 100;
    private static final String OUTPUT_FILE = "Mang.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tên tập tin cần tách: ");
        String inputPath = scanner.nextLine().trim();

        List<int[]> danhSachMang = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(inputPath)) {
            byte[] buffer = new byte[MAX_CHUNK_SIZE];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                int[] chunk = new int[bytesRead];
                for (int i = 0; i < bytesRead; i++) {
                    chunk[i] = buffer[i] & 0xFF;
                }
                danhSachMang.add(chunk);
            }
        } catch (IOException e) {
            System.err.println("Lỗi đọc tập tin: " + e.getMessage());
            scanner.close();
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(OUTPUT_FILE), StandardCharsets.UTF_8))) {
            for (int idx = 0; idx < danhSachMang.size(); idx++) {
                int[] chunk = danhSachMang.get(idx);
                writer.write("Đoạn " + (idx + 1) + " (" + chunk.length + " phần tử): ");
                for (int i = 0; i < chunk.length; i++) {
                    if (i > 0) {
                        writer.write(" ");
                    }
                    writer.write(Integer.toString(chunk[i]));
                }
                writer.newLine();
            }
            System.out.println("Đã tách thành " + danhSachMang.size() + " đoạn và ghi vào " + OUTPUT_FILE);
        } catch (IOException e) {
            System.err.println("Lỗi ghi tập tin " + OUTPUT_FILE + ": " + e.getMessage());
        }

        scanner.close();
    }
}
