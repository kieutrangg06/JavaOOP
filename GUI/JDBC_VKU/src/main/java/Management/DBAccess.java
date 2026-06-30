package Management;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBAccess {
    Connection conn;
    Statement stmt;
    ResultSet rs;

    public void connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentmanage","root","");
            JOptionPane.showMessageDialog(null, "Successful Connection!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int execute(String sql) {
        int record=0;
        try {
            connect();
            stmt = conn.createStatement();
            record = stmt.executeUpdate(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return record;
    }

    public ResultSet query(String sql) {
        try {
            connect();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rs;
    }
}
