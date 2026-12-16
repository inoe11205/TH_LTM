package bai2;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BaiTapThem1_PhanSo {
    private static final String FILE_NAME = "phanso.dat";

    public static void main(String[] args) {
        Random rand = new Random();
        int soLuong = 10;
        List<PhanSo> dsTao = new ArrayList<>();

        for (int i = 0; i < soLuong; i++) {
            int tu = rand.nextInt(20) + 1;
            int mau = rand.nextInt(20) + 1;
            dsTao.add(new PhanSo(tu, mau));
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            for (PhanSo ps : dsTao) {
                oos.writeObject(ps);
            }
            System.out.println("Đã ghi " + dsTao.size() + " phân số xuống tập tin " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Lỗi ghi file: " + e.getMessage());
            return;
        }

        System.out.println("\nCác phân số đọc từ " + FILE_NAME + " có mẫu số là số nguyên tố:");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            while (true) {
                try {
                    PhanSo ps = (PhanSo) ois.readObject();
                    if (ps.isMauNguyenTo()) {
                        System.out.println("  " + ps);
                    }
                } catch (EOFException eof) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Lỗi đọc file: " + e.getMessage());
        }
    }
}
