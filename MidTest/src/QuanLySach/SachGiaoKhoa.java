package QuanLySach;

import java.util.Scanner;

public class SachGiaoKhoa extends Sach {
    private int sotrang;
    private double phuThu;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXB, int sotrang, double phuThu) {
        super(maSach, tieuDe, tacGia, namXB);
        this.sotrang = sotrang;
        this.phuThu = phuThu;
    }

    public SachGiaoKhoa() {
        super();
    }

    @Override
    public double thanhTien() {
        return (sotrang*200)+phuThu;
    }

    @Override
    public String HienThi() {
        return super.HienThi()+
                "SachGiaoKhoa{" +
                "sotrang=" + sotrang +
                ", phuThu=" + phuThu +'}';
    }
    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Nhap so trang:");
        sotrang=sc.nextInt();
        System.out.println("Nhap phu thu:");
        phuThu=sc.nextDouble();
    }
}
