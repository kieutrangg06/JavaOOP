package JDBC_03;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    //Kết nối
    public static Connection getConnection(){
        Connection connection=null;
        try {
            // Đăng ký MySQL Driver với DriverManager(ko có cũng được)
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

            // Các thông số
            String jdbcURL = "jdbc:mysql://localhost:3306/manageperson";
            String username = "root";
            String password = "";

            // Tạo kết nối
            connection=DriverManager.getConnection(jdbcURL,username,password);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    //Ngắt kết nối
    public static void closeConnect(Connection connection){
        try {
            if(connection!=null){
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //Hiển thị các thông tin
    public static void Info(Connection connection){
        try {
            if(connection!=null) {
                System.out.println(connection.getMetaData());

                DatabaseMetaData databaseMetaData= connection.getMetaData();
                System.out.println(databaseMetaData.getDatabaseProductName());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
