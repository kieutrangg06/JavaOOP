package JDBC_04;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {
    public static void main(String[] args) {
        try {
            // B1: Tạo kết nối
            Connection connect = JDBC.getConnection();

            // B2: Tạo đối tượng Statement
            Statement st = connect.createStatement();

            // B3: Thực thi 1 câu lệnh
            String sql = "INSERT INTO infomation(name, age, date, email) "
                    + "VALUES ('Le Thi Kieu Trang', 17, '2006-09-12', 'kieutrangg06123@gmail.com')";

            int check = st.executeUpdate(sql);

            // B4: Xử lý kết quả
            System.out.println("Số dòng thay đổi: " + check);
            if (check > 0) {
                System.out.println("Thêm dữ liệu thành công");
            } else {
                System.out.println("Thêm dữ liệu thất bại");
            }

            // B5: Ngắt kết nối
            JDBC.closeConnect(connect);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

