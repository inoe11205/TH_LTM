package thuchanh1;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class MyConnection {
    private static final String URL =
            "jdbc:mysql://localhost:3306/quanlytaikhoan?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.toString(), "Loi ket noi CSDL", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
}
