package dao;

import ConnectDB.Connect;
import model.Khach;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class KhachDao implements DaoInterface<Khach>{
    public static KhachDao getInstance(){
        return new KhachDao();
    }

    @Override
    public int insert(Khach Khach) {
        int kqua=0;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn= Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st= conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql= "Insert into sach(id,ten,gia,nxb)"
                    +" Values ('"+Khach.getId()+"','"+Khach.getDiaChi()+"','"+Khach.getHoVaTen()+"','"+Khach.getNgaySinh()+"')";

            kqua=st.executeUpdate(sql);

            //Bước 4:
            System.out.println("Ban da thuc thi:"+sql);
            System.out.println("Co"+kqua+"da bi thay doi");

            //Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }

    @Override
    public int update(Khach modelKhach) {
        return 0;
    }

    @Override
    public int delete(Khach modelKhach) {
        return 0;
    }

    @Override
    public ArrayList<Khach> selectAll() {
        return null;
    }

    @Override
    public Khach selectById(Khach modelKhach) {
        return null;
    }

    @Override
    public ArrayList<Khach> selectByCondition(String condition) {
        return null;
    }
}

