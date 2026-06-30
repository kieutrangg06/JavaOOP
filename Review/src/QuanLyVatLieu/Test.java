package QuanLyVatLieu;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Management management=new Management();
        Scanner sc=new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("Menu");
            System.out.println("1.Nhap danh sach");
            System.out.println("2.Hien thi");
            System.out.println("3.Don min");
            System.out.println("4.sap xep theo ma sach A-Z");
            System.out.println("5.Thoat");
            System.out.println("Nhap lua chon:");
            choice = sc.nextInt();
            switch (choice){
                case 1:management.Input();
                break;
                case 2:management.HienThi();
                break;
                case 3:management.donMin();
                break;
                case 4:management.sapXepAZ();
                break;
                case 5:System.exit(0);
            }
        }while (choice!=5);
    }
}
