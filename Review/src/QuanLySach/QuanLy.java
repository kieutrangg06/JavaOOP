package QuanLySach;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList <Sach> listSach=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void themSach(){
        Sach sach=null;
        System.out.println("Nhap so luong sach:");
        int size=sc.nextInt();
        sc.nextLine();
        String chose=null;
        for (int i=0;i<size;i++){
            System.out.println("SGK/STT:");
            chose=sc.nextLine();
            if (chose.equals("SGK")) {
                System.out.println("Nhap ma sach:");
                String maSach = sc.nextLine();
                System.out.println("Nhap tieu de:");
                String tieuDe = sc.nextLine();
                System.out.println("Nhap tac gia:");
                String tacGia = sc.nextLine();
                System.out.println("Nhap nam xuat ban:");
                int nxb = sc.nextInt();
                System.out.println("Nhap so trang:");
                int soTrang = sc.nextInt();
                System.out.println("Nhap phu thu:");
                double phuThu = sc.nextDouble();
                sc.nextLine();
                sach = new SachGiaoKhoa(maSach, tieuDe, tacGia, nxb, soTrang, phuThu);
            } else if (chose.equals("STT")) {
                sach = new SachTieuThuyet();
                System.out.println("Nhap ma sach:");
                String maSach = sc.nextLine();
                System.out.println("Nhap tieu de:");
                String tieuDe = sc.nextLine();
                System.out.println("Nhap tac gia:");
                String tacGia = sc.nextLine();
                System.out.println("Nhap nam xuat ban:");
                int nxb = sc.nextInt();
                System.out.println("Nhap so trang:");
                int soTrang = sc.nextInt();
                sc.nextLine();
                System.out.println("Nhap the loai:");
                String theLoai = sc.nextLine();
                System.out.println("Nhap rating:");
                double rating=sc.nextDouble();
                while (rating<1 || rating>5){
                    System.out.println("Error.Nhap lai:");
                    rating=sc.nextDouble();
                }
                sc.nextLine();
                sach = new SachTieuThuyet(maSach, tieuDe, tacGia, nxb, soTrang, theLoai, rating);
            }
            listSach.add(sach);
        }

    }

    public void hienThiSach(){
        for (int i=0; i<listSach.size();i++){
            System.out.println(listSach.get(i)._str_());
        }
    }

    public void tongGiaSach(){
        int sum=0;
        for (int i=0; i<listSach.size();i++){
            sum+=listSach.get(i).thanhTien();
        }
        System.out.println(sum);
    }
}
