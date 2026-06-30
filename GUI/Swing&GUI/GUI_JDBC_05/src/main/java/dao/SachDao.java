package dao;

import ConnectDB.Connect;
import model.Sach;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class SachDao implements DaoInterface <Sach>{
    public static SachDao getInstance(){
        return new SachDao();
    }

    @Override
    public int insert(Sach sach) {
        int kqua=0;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn= Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st= conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql= "Insert into sach(id,ten,gia,nxb)"
                    +" Values ('"+sach.getId()+"','"+sach.getTenSach()+"','"+sach.getGiaBan()+"','"+sach.getNamXuatBan()+"')";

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
    public int update(Sach sach) {
        int kqua = 0;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn = Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st = conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql = "UPDATE sach "
                    +" SET "
                    +" ten='"+ sach.getTenSach()+"'"
                    +", gia="+ sach.getGiaBan()
                    +", nxb="+ sach.getNamXuatBan()
                    +" WHERE id='"+sach.getId()+"'";

            kqua = st.executeUpdate(sql);

            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("Có " + kqua + " dòng đã bị thay đổi");

            // Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }


    @Override
    public int delete(Sach sach) {
        int kqua = 0;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn = Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st = conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql = "Delete from sach "
                    +" WHERE id='"+sach.getId()+"'";

            kqua = st.executeUpdate(sql);

            // Bước 4:
            System.out.println("Bạn đã thực thi: " + sql);
            System.out.println("Có " + kqua + " dòng đã bị thay đổi");

            // Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }

    @Override
    public ArrayList<Sach> selectAll() {
        ArrayList<Sach> kqua = new ArrayList<>();
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn = Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st = conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql = "Select * from sach";

            ResultSet rs = st.executeQuery(sql);//1 table co nhieu dong

            // Bước 4:
            while (rs.next()){
                String id= rs.getString("id");
                String ten= rs.getString("ten");
                float gia= rs.getFloat("gia");
                int nxb= rs.getInt("nxb");

                Sach sach=new Sach(id,ten,gia,nxb);
                kqua.add(sach);
            }

            // Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }

    @Override
    public Sach selectById(Sach sach) {
        Sach kqua =null;
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn = Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st = conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql = "Select * from sach"
                    +" where id='"+sach.getId()+"'";

            ResultSet rs = st.executeQuery(sql);//1 table co nhieu dong

            // Bước 4:
            while (rs.next()){
                String id= rs.getString("id");
                String ten= rs.getString("ten");
                float gia= rs.getFloat("gia");
                int nxb= rs.getInt("nxb");

                kqua =new Sach(id,ten,gia,nxb);
            }

            // Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }

    @Override
    public ArrayList<Sach> selectByCondition(String condition) {
        ArrayList<Sach> kqua = new ArrayList<>();
        try {
            // Bước 1: tạo kết nối đến CSDL
            Connection conn = Connect.getConnection();

            // Bước 2: tạo ra đối tượng statement
            Statement st = conn.createStatement();

            // Bước 3: thực thi câu lệnh SQL
            String sql = "SELECT * FROM sach where "+ condition;
            System.out.println(sql);
            ResultSet rs = st.executeQuery(sql);//1 table co nhieu dong

            // Bước 4:
            while (rs.next()){
                String id= rs.getString("id");
                String ten= rs.getString("ten");
                float gia= rs.getFloat("gia");
                int nxb= rs.getInt("nxb");

                Sach sach=new Sach(id,ten,gia,nxb);
                kqua.add(sach);
            }

            // Bước 5:
            Connect.closeConnect(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kqua;
    }
}

