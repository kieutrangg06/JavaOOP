package QuanLySGK;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class QuanLy {
    ArrayList <SachGiaoKhoa> listSGK=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    //1.Nhap danh sach cho Sach Gioa Khoa
    public void NhapDS(){
        System.out.println("So luong SGK can nhap:");
        int size=sc.nextInt();
        sc.nextLine();
        for (int i=0;i<size;i++){
            System.out.println("Thong tin SGK"+(i+1)+":");
            System.out.println("Ma sach:");
            String maSach=sc.nextLine();
            System.out.println("Ngay nhap:");
            String ngayNhap=sc.nextLine();
            System.out.println("Don gia:");
            double donGia=sc.nextDouble();
            System.out.println("So luong:");
            int soLuong=sc.nextInt();
            sc.nextLine();
            System.out.println("Tinh trang:");
            String tinhTrang=sc.nextLine();
            SachGiaoKhoa sgk=new SachGiaoKhoa(maSach,ngayNhap,donGia,soLuong,tinhTrang);
            listSGK.add(sgk);
        }
    }
    //2.Hien thi danh sach
    public void HienThiDS(){
        for (int i=0;i<listSGK.size();i++){
            System.out.println(listSGK.get(i).HienThi());
        }
    }
    //3.In ra SGK thanh tien nho nhat
    public void ThanhTienMin(){
        double tienMin=listSGK.get(0).thanhTien;
        int viTri=0;
        for (int i=0;i<listSGK.size();i++){
            if (tienMin<listSGK.get(i).thanhTien){
                tienMin=listSGK.get(i).thanhTien;
                viTri=i;
            }
        }
        System.out.println("SGK thanh tien nho nhat:"+listSGK.get(viTri).HienThi());
    }
    //4.Tim kiem SGK theo ma sach, tu khoa nhap vao
    public void TimKiem1(){
        System.out.println("Tu khoa:");
        String tuKhoa=sc.nextLine();
        for (int i=0;i<listSGK.size();i++){
            if(listSGK.get(i).getMaSach().equals(tuKhoa)){
                System.out.println("SGK can tim:"+listSGK.get(i).HienThi());
            }
            else{
                System.out.println("Error.");
            }
        }
    }
    //5.Tim kiem SGK theo ma sach tu khoa mac dinh
    public void TimKiem2(String tuKhoa){
        for (int i=0;i<listSGK.size();i++){
            if(listSGK.get(i).getMaSach().equals(tuKhoa)){
                System.out.println("SGK can tim:"+listSGK.get(i).HienThi());
            }
            else{
                System.out.println("Error.");
            }
        }
    }
    //6. Sap xep danh sach tang dan theo ma
    public void SapXepTangDan(){
        listSGK.sort(Comparator.comparing(Sach::getMaSach));
        HienThiDS();
    }
    //7.Sap xep danh sach giamm dan theo ma
    public void SapXepGiamDan(){
        listSGK.sort(Comparator.comparing(Sach::getMaSach).reversed());
        HienThiDS();
    }
    //8.Xoa SGK theo ma nhap vao
    public void XoaSGK1(){
        System.out.println("Tu Khoa:");
        String tuKhoa=sc.nextLine();
        boolean xoa= listSGK.removeIf(sachGiaoKhoa -> sachGiaoKhoa.getMaSach().equals(tuKhoa));
        if (xoa){
            System.out.println("Da xoa.");
        }
        else {
            System.out.println("Error.");
        }
        HienThiDS();
    }
    //9.Xoa SGK theo ma co dinh
    public void XoaSGK2(String tuKhoa){
        boolean xoa= listSGK.removeIf(sachGiaoKhoa -> sachGiaoKhoa.getMaSach().equals(tuKhoa));
        if (xoa){
            System.out.println("Da xoa.");
        }
        else {
            System.out.println("Error.");
        }
        HienThiDS();
    }
    //10.Thoat
}
