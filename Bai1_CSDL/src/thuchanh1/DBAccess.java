package thuchanh1;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBAccess {
    private Connection con;
    private Statement stmt;

    public DBAccess() {
        try {
            MyConnection mycon = new MyConnection();
            con = mycon.getConnection();
            if (con != null) {
                stmt = con.createStatement();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int Update(String str) {
        try {
            if (stmt == null) {
                return -1;
            }
            return stmt.executeUpdate(str);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public ResultSet Query(String str) {
        try {
            if (stmt == null) {
                return null;
            }
            return stmt.executeQuery(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void close() {
        try {
            if (stmt != null) {
                stmt.close();
            }
            if (con != null) {
                con.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
