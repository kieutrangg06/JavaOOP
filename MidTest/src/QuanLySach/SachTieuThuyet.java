package QuanLySach;

import java.util.Scanner;

public class SachTieuThuyet extends Sach{
    private int soTrang;
    private String theLoai;
    private double rating;

    public SachTieuThuyet(String maSach, String tieuDe, String tacGia, int namXB, int soTrang, String theLoai, double rating) {
        super(maSach, tieuDe, tacGia, namXB);
        this.soTrang = soTrang;
        this.theLoai = theLoai;
        this.rating = rating;
    }

    public SachTieuThuyet() {
        super();
    }

    @Override
    public double thanhTien() {
        return (soTrang*500)+0.01*rating*(soTrang*500);
    }

    @Override
    public String HienThi() {
        return super.HienThi()+
                "SachTieuThuyet{" +
                "soTrang=" + soTrang +
                ", theLoai='" + theLoai + '\'' +
                ", rating=" + rating +'}';
    }
    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Nhap so trang:");
        soTrang=sc.nextInt();
        sc.nextLine();
        System.out.println("Nhap the loai:");
        theLoai=sc.nextLine();
        System.out.println("Nhap rating:");
        rating=sc.nextDouble();
        while (rating<1 || rating>5){
            System.out.println("Error.Nhap lai:");
            rating=sc.nextDouble();
        }
    }
}
