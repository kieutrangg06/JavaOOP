package QuanLyVatLieu;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Management management = new Management();
        int choice = 0;
        do {
            System.out.println("1.Nhap danh sach cac xi mang");
            System.out.println("2.Hien thi danh sach cac xi mang");
            System.out.println("3.Hien thi ra don hang tong tien it nhat");
            System.out.println("4.Sap xep don hang theo ma A-Z");
            System.out.println("Nhap lua chon:");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    management.Input2();
                    break;
                case 2:
                    management.DisplayInfo();
                    break;
                case 3:
                    management.tongtienMin();
                    break;
                case 4:
                    management.SapXep();
                    break;
            }
        }
        while (choice !=4);
    }
}
