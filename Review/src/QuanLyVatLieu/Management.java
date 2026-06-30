package QuanLyVatLieu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Management {
    ArrayList<XiMang>list=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void Input(){
        System.out.println("Nhap so luong can them:");
        int size=sc.nextInt();
        for (int i=0;i<size;i++){
            System.out.println("Nhap id:");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Nhap ma:");
            String ma=sc.nextLine();
            System.out.println("Nhap so luong:");
            int soLuong=sc.nextInt();
            System.out.println("Nhap gia:");
            double donGia=sc.nextDouble();
            XiMang xiMang=new XiMang(id,ma,soLuong,donGia);
            list.add(xiMang);
        }
    }

    public void HienThi(){
        for (int i=0; i<list.size();i++){
            System.out.println("Id:"+list.get(i).getId());
            System.out.println("Ma:"+list.get(i).getMa());
            System.out.println("So luong:"+list.get(i).getSoLuong());
            System.out.println("Don gia:"+list.get(i).getDonGia());
        }
    }

    public void donMin(){
        double min=list.get(0).tinhTongTien();
        int index=0;
        for (int i=0; i<list.size();i++){
            if(min>list.get(i).tinhTongTien()){
                min=list.get(i).tinhTongTien();
                index=i;
            }
        }
        System.out.println("Id:"+list.get(index).getId());
        System.out.println("Ma:"+list.get(index).getMa());
        System.out.println("So luong:"+list.get(index).getSoLuong());
        System.out.println("Don gia:"+list.get(index).getDonGia());
    }

    public void sapXepAZ(){
        list.sort(Comparator.comparing(XiMang::getMa));
        HienThi();
        list.sort(Comparator.comparing(XiMang::getMa).reversed());
        HienThi();
    }
}
