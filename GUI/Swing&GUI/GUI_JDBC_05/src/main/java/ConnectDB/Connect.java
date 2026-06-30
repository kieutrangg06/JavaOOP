package ConnectDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connect {
    public static Connection getConnection(){
        Connection connection=null;
        try {
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

            String jdbcURL = "jdbc:mysql://localhost:3306/manageperson";
            String username = "root";
            String password = "";

            connection=DriverManager.getConnection(jdbcURL,username,password);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public static void closeConnect(Connection connection){
        try {
            if(connection!=null){
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

