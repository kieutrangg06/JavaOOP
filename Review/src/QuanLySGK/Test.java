package QuanLySGK;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        QuanLy quanLy=new QuanLy();
        Scanner sc=new Scanner(System.in);
        int luaChon=0;
        do {
            System.out.println("Menu");
            System.out.println("1.Nhap danh sach cho Sach Gioa Khoa");
            System.out.println("2.In ra SGK thanh tien nho nhat");
            System.out.println("3.Tim kiem SGK theo ma sach, tu khoa nhap vao");
            System.out.println("4.Xoa SGK theo ma nhap vao");
            System.out.println("5.Thay doi thong tin sach");
            System.out.println("6.Thoat");
            System.out.println("Lua chon:");
            luaChon = sc.nextInt();
        switch (luaChon) {
            case 1:
                quanLy.nhapDS();
                break;
            case 2:
                quanLy.min();
                break;
            case 3:
                quanLy.timKiem();
                break;
            case 4: quanLy.Xoa();
            break;
            case 5: quanLy.thayDoiThongTin();
            break;
            case 6:
                System.exit(0);
        }
        }while (luaChon!=5);
    }
}
