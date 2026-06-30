package QuanLySach;

import java.util.Scanner;

public abstract class Sach {
    protected String maSach;
    protected String tieuDe;
    protected String tacGia;
    protected int namXB;

    public Sach(String maSach, String tieuDe, String tacGia, int namXB) {
        this.maSach = maSach;
        this.tieuDe = tieuDe;
        this.tacGia = tacGia;
        this.namXB = namXB;
    }
    public Sach(){}

    public String HienThi() {
        return "Sach{" +
                "maSach='" + maSach + '\'' +
                ", tieuDe='" + tieuDe + '\'' +
                ", tacGia='" + tacGia + '\'' +
                ", namXB=" + namXB +
                '}';
    }
    public abstract double thanhTien();
    Scanner sc=new Scanner(System.in);
    public void Input(){
        System.out.println("Nhap ma sach:");
        maSach=sc.nextLine();
        System.out.println("Nhap tieu de:");
        tieuDe=sc.nextLine();
        System.out.println("Nhap tac gia:");
        tacGia=sc.nextLine();
        System.out.println("Nhap nam xuat ban:");
        namXB=sc.nextInt();
    }
}

