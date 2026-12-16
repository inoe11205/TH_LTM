package bai2;

import java.io.Serializable;

public class PhanSo implements Serializable {
    private static final long serialVersionUID = 1L;

    private int tu;
    private int mau;

    public PhanSo(int tu, int mau) {
        if (mau == 0) {
            throw new IllegalArgumentException("Mẫu số phải khác 0");
        }
        this.tu = tu;
        this.mau = mau;
    }

    public int getTu() {
        return tu;
    }

    public int getMau() {
        return mau;
    }

    public boolean isMauNguyenTo() {
        int n = Math.abs(mau);
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}
