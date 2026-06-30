package ManagePerson;

import javax.swing.*;
import java.sql.*;

public class ConnectDB {
    //Tạo Connection
    Connection conn;
    //Tạo Statement để thực thi các lệnh SQL (INSERT, UPDATE, DELETE, SELECT)
    Statement stmt;
    //Chứa dữ liệu từ câu lệnh SELECT
    ResultSet rs;
    //Hàm Connect để kết nối CSDL
    public void setConnect(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/managepersonvku","root","");
            //null nghĩa là hiển thị ra, ko liên kết bất kì JFream/JPanel... nào, xuất hiện giữa
            JOptionPane.showMessageDialog(null,"Connect OK");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void connect2() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String jdbcURL = "jdbc:mysql://localhost:3306/managepersonvku";
            String username = "root";
            String password = "";
            conn = DriverManager.getConnection(jdbcURL, username, password);
            JOptionPane.showMessageDialog(null, "Connection successful");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Thực thi INSERT, UPDATE, DELETE, SELECT
    public int act(String sql){
        int record=0;
        try {
            setConnect();
            stmt=conn.createStatement();
            record=stmt.executeUpdate(sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return record;
    }

    //Lấy dữ liệu từ SQL
    public ResultSet getData(String sql){
        try {
            setConnect();
            stmt=conn.createStatement();
            rs=stmt.executeQuery(sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rs;
    }

}
