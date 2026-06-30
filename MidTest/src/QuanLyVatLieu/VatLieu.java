package QuanLyVatLieu;

import java.util.Scanner;

public class VatLieu {
    protected String id;
    protected String ma;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public VatLieu(String id, String ma) {
        this.id = id;
        this.ma = ma;
    }
    public VatLieu(){}
    Scanner sc=new Scanner(System.in);
    public void  Input(){
        System.out.println("Nhap id:");
        id=sc.nextLine();
        System.out.println("Nhap ma:");
        ma=sc.nextLine();
    }

    public String Display() {
        return "VatLieu{" +
                "id='" + id + '\'' +
                ", ma='" + ma + '\'' +
                '}';
    }
}
