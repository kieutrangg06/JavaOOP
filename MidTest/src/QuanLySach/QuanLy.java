package QuanLySach;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    ArrayList <Sach> listsach=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void themSach(){
        System.out.println("Nhap so luong sach can them:");
        int size=sc.nextInt();
        int choice=0;
        for (int i=0;i<size;i++){
            System.out.println("Nhap lua chon 1 hoac 2:");
            choice=sc.nextInt();
            Sach sach = null;
            do {
                if (choice == 1) {
                    sach = new SachGiaoKhoa();
                } else if (choice == 2) {
                    sach = new SachTieuThuyet();
                } else {
                    System.out.println("Lua chon khong hop le. Nhap lai:");
                    choice=sc.nextInt();
                }
            }while (choice!=1 && choice!=2);
            sach.Input();
            listsach.add(sach);
        }
    }
    public void HienThiSach(){
        for (int i=0; i<listsach.size();i++){
            System.out.println(listsach.get(i).HienThi());
        }
    }
    public void tinhTong(){
        for (int i=0; i<listsach.size();i++){
            System.out.println(listsach.get(i).thanhTien());
        }
    }
}
