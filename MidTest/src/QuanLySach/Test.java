package QuanLySach;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLy quanLy=new QuanLy();
        int choice = 0;
        do {
            System.out.println("1.Them sach");
            System.out.println("2.Hien thi danh sach");
            System.out.println("3.Tinh tong gia");
            System.out.println("4.Thoat");
            System.out.println("Nhap lua chon:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    quanLy.themSach();
                    break;
                case 2:
                    quanLy.HienThiSach();
                    break;
                case 3:
                    quanLy.tinhTong();
                    break;
                case 4:
                    System.exit(0);
            }
        }
        while (choice !=4);
    }
}
