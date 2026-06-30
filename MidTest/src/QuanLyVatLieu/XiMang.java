package QuanLyVatLieu;

import java.util.Scanner;

public class XiMang extends VatLieu{
    private int soLuong;
    private float donGia;

    public XiMang(String id, String ma) {
        super(id, ma);
    }
    public XiMang() {
        super();
    }

    public XiMang(String id, String ma, int soLuong, float donGia) {
        super(id, ma);
        this.soLuong = soLuong;
        this.donGia = donGia;
    }
    Scanner sc=new Scanner(System.in);

    @Override
    public void Input() {
        super.Input();
        System.out.println("Nhap so luong:");
        soLuong=sc.nextInt();
        System.out.println("Nhap don gia:");
        donGia=sc.nextFloat();
    }

    public float tinhTongTien(){
        return soLuong*donGia;
    }

    @Override
    public String Display() {
        return super.Display()+
                "XiMang{" +
                "soLuong=" + soLuong +
                ", donGia=" + donGia+
                '}';
    }

}
