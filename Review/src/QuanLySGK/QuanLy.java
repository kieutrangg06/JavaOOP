package QuanLySGK;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList<SachGiaoKhoa>list=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void nhapDS(){
        System.out.println("Nhap so luong can nhap:");
        int size=sc.nextInt();
        sc.nextLine();
        for(int i=0; i<size; i++) {
            System.out.println("Nhap ma:");
            String ma = sc.nextLine();
            System.out.println("Nhap ngay:");
            String ngay = sc.nextLine();
            System.out.println("Nhap don gia:");
            double donGia = sc.nextDouble();
            System.out.println("Nhap so luong:");
            int soLuong = sc.nextInt();
            sc.nextLine();
            System.out.println("Nhap tinh trang(moi/cu):");
            String tinhTrang = sc.nextLine();
            SachGiaoKhoa sgk = new SachGiaoKhoa(ma, ngay, donGia, soLuong, tinhTrang);
            list.add(sgk);
        }
    }

    public void min(){
        double min=list.get(0).tinhTien();
        int index=0;
        for (int i=0; i<list.size();i++){
            if(min>list.get(i).tinhTien()){
                min=list.get(i).tinhTien();
                index=i;
            }
        }
        System.out.println(list.get(index).HienThi());
    }

    public void timKiem(){
        System.out.println("Nhap tu khoa:");
        String tuKhoa=sc.nextLine();
        for (int i=0; i<list.size();i++){
            if(list.get(i).getMaSach().contains(tuKhoa)){
                System.out.println(list.get(i).HienThi());
            }
        }
    }

    public void Xoa(){
        System.out.println("Nhap tu khoa:");
        String tuKhoa=sc.nextLine();
        for (int i=0; i<list.size();i++){
            list.removeIf(sachGiaoKhoa -> sachGiaoKhoa.maSach.equals(tuKhoa));
            System.out.println(list.get(i).HienThi());
        }
    }

    public void timKiemSach(String tuKhoa){
        System.out.println("Nhap tu khoa:");
        tuKhoa=sc.nextLine();
        for (int i=0; i<list.size();i++){
            if(list.get(i).getMaSach().contains(tuKhoa)){
                System.out.println(list.get(i).HienThi());
            }
        }
    }

    public void thayDoiThongTin() {
        System.out.println("Nhap ma sach can thay doi:");
        String maSach = sc.nextLine();
        timKiemSach(maSach);

        System.out.println("Nhap thong tin moi cho sach " + maSach);
        System.out.println("Nhap ngay nhap moi:");
        String ngayNhap = sc.nextLine();
        System.out.println("Nhap don gia moi:");
        double donGia = sc.nextDouble();
        System.out.println("Nhap so luong moi:");
        int soLuong = sc.nextInt();
        sc.nextLine();
        System.out.println("Nhap tinh trang moi (moi/cu):");
        String tinhTrang = sc.nextLine();

        for (int i=0; i<list.size();i++) {
            if (list.get(i).getMaSach().equals(maSach)) {
                list.get(i).setNgayNhap(ngayNhap);
                list.get(i).setDonGia(donGia);
                list.get(i).setSoLuong(soLuong);
                list.get(i).setTinhTrang(tinhTrang);
                System.out.println("Thong tin sach sau khi thay doi:");
                System.out.println(list.get(i).HienThi());
                break;
            }
        }
    }




}
