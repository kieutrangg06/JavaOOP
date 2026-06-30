package QuanLySGK;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        QuanLy quanLy=new QuanLy();
        int luaChon=0;
        do{
            System.out.println("Menu");
            System.out.println("1.Nhap danh sach cho Sach Gioa Khoa");
            System.out.println("2.Hien thi danh sach");
            System.out.println("3.In ra SGK thanh tien nho nhat");
            System.out.println("4.Tim kiem SGK theo ma sach, tu khoa nhap vao");
            System.out.println("5.Tim kiem SGK theo ma sach tu khoa mac dinh");
            System.out.println("6. Sap xep danh sach tang dan theo ma");
            System.out.println("7.Sap xep danh sach giamm dan theo ma");
            System.out.println("8.Xoa SGK theo ma nhap vao");
            System.out.println("9.Xoa SGK theo ma co dinh");
            System.out.println("10.Thoat");
            System.out.println("Lua chon:");
            luaChon=sc.nextInt();
            switch (luaChon){
                case 1:
                    quanLy.NhapDS();
                    break;
                case 2:
                    quanLy.HienThiDS();
                    break;
                case 3:
                    quanLy.ThanhTienMin();
                    break;
                case 4:
                    quanLy.TimKiem1();
                    break;
                case 5:
                    quanLy.TimKiem2("van");
                    break;
                case 6:
                    quanLy.SapXepTangDan();
                    break;
                case 7:
                    quanLy.SapXepGiamDan();
                    break;
                case 8:
                    quanLy.XoaSGK1();
                    break;
                case 9:
                    quanLy.XoaSGK2("toan");
                    break;
                case 10:
                    System.exit(0);
            }
        }while (luaChon!=10);
    }
}
