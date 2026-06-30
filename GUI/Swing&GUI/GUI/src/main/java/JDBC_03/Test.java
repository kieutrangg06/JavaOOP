package JDBC_03;

import java.sql.Connection;

public class Test {
    public static void main(String[] args) {
        Connection connect=Connect.getConnection();
        System.out.println(connect);

        Connect.Info(connect);

        Connect.closeConnect(connect);
        System.out.println(connect);

    }
}
