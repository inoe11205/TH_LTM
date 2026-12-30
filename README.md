# Thực hành Lập trình Mạng (Bài 1, 2, 3, 4, 5)

## Cách tải về và mở trên Eclipse (máy trường / Windows / Ubuntu)

1. Tải repo về máy (bấm **Code → Download ZIP** rồi giải nén, hoặc chạy `git clone https://github.com/inoe11205/TH_LTM.git`).
2. Mở **Eclipse** → **File → Import → General → Existing Projects into Workspace → Next**.
3. Ở mục **Select root directory**, chọn thư mục `TH_LTM` vừa giải nén/clone.
4. Tick chọn các project (`Bai1_CSDL`, `Bai2_File`, `Bai3_InetAddress`, `Bai4_XuLyLuong`, `Bai5_TCP_FTP`) → bấm **Finish**.

> Toàn bộ project đã cấu hình sẵn `JRE_CONTAINER` mặc định và tương thích từ **Java 8 trở lên**, kèm sẵn thư viện `mysql-connector-j-9.1.0.jar` trong `Bai1_CSDL/lib/`.

---

## Cách chạy từng bài

### Bài 1 — `Bai1_CSDL` (Kết nối MySQL)
1. Khởi động MySQL/MariaDB (ví dụ WampServer/XAMPP trên Windows hoặc MariaDB trên Ubuntu).
2. Import file `Bai1_CSDL/sql/quanlytaikhoan.sql` vào MySQL/phpMyAdmin để tạo database `quanlytaikhoan` và bảng `taikhoan`.
3. Nếu MySQL trên máy có mật khẩu khác rỗng, sửa biến `USER` / `PASSWORD` trong `Bai1_CSDL/src/thuchanh1/MyConnection.java`.
4. Chuột phải `thuchanh1/frmMain.java` → **Run As → Java Application**.

### Bài 2 — `Bai2_File` (Thao tác thư mục & File)
Chuột phải từng file trong `Bai2_File/src/bai2/` → **Run As → Java Application**:
- `frmThaoTacThuMuc.java` (Bài 2.1: liệt kê & lọc file trong thư mục)
- `frmThaoTacFile.java` (Bài 2.2: đọc/ghi file nhị phân & văn bản)
- `BaiTapThem1_PhanSo.java` (Bài 2.3.1: phân số ngẫu nhiên lưu `phanso.dat`, lọc mẫu nguyên tố)
- `BaiTapThem2_TachFile.java` (Bài 2.3.2: tách file thành mảng ≤ 100 phần tử ghi ra `Mang.txt`)

### Bài 3 — `Bai3_InetAddress`
- Chuột phải `Bai3_InetAddress/src/bai3/frmMain.java` → **Run As → Java Application** rồi chọn 6 chức năng trong menu **Chức năng**.

### Bài 4 — `Bai4_XuLyLuong` (Xử lý tiến trình / Thread)
Chuột phải từng file trong `Bai4_XuLyLuong/src/bai4/` → **Run As → Java Application**:
- `frmBall.java` (Bài 4.2.1: SingleThread — bóng nảy đơn luồng)
- `frmBalls.java` (Bài 4.2.2: MultiThread — nhiều bóng nảy song song)
- `FileTWrite.java` (Bài 4.3.1: 3 luồng ghi số ngẫu nhiên vào 3 tập tin đồng thời)
- `FileTReader.java` (Bài 4.3.2: 3 luồng đọc 3 tập tin đồng thời)
- `BaiTap3_DongBoHoa.java` (Bài 4.3.3: luồng ghi và đọc cùng một tập tin có đồng bộ hóa `synchronized`)

### Bài 5 — `Bai5_TCP_FTP` (TCP Socket & FTP)
- **5.3.1 (Đổi chữ hoa):** Chạy `bai5_th1/TCPServer.java` trước → chạy `bai5_th1/frmClient.java`.
- **5.3.2 (Tính toán 2 số):** Chạy `bai5_th2/TCPServer.java` trước → chạy `bai5_th2/frmClient.java`.
- **5.3.3 (TCP Chat):** Chạy `bai5_th3/frmClient.java` (trên 2 máy cùng mạng LAN hoặc sửa port lắng nghe/gửi nếu test trên 1 máy).
- **5.3.4 (Quét port):** Chạy `bai5_th4/frmQuetPort.java`.
- **5.3.5 (Thông tin Socket):** Chạy `bai5_th5/ThongTinSocket.java`.
- **5.3.6 (Mô phỏng FTP):** Chạy `bai5_th6_ftp/FTPServer.java` trước → chạy `bai5_th6_ftp/frmFTPClient.java` (tài khoản mặc định: `tu` / `tu`).
