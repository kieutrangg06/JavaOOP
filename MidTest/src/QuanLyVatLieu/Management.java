package QuanLyVatLieu;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Management {
    ArrayList <VatLieu> listXiMang=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    //1.Nhap danh sach cac xi mang
    public void Input2(){
        System.out.println("Nhap so luong xi mang can them:");
        int size=sc.nextInt();
        for (int i=0; i<size;i++){
            XiMang xiMang=new XiMang();
            xiMang.Input();
            listXiMang.add(xiMang);
        }
    }
    //2.Hien thi danh sach cac xi mang
    public void DisplayInfo(){
        for (int i=0;i<listXiMang.size();i++){
            System.out.println(listXiMang.get(i).Display());
        }
    }
    //3.Hien thi ra don hang tong tien it nhat
    public void tongtienMin(){
        //ép kiểu trc khi gọi method, vì method tinh tiền ko thuộc class vật liệu
        float tienMin=((QuanLyVatLieu.XiMang)listXiMang.get(0)).tinhTongTien();
        //khởi tạo biến index để lưu trữ chỉ số của phần tử min,bắt đầu từ 0
        int index=0;
        for (int i=0;i<listXiMang.size();i++){
            if (((QuanLyVatLieu.XiMang)listXiMang.get(i)).tinhTongTien()<tienMin){
                tienMin=((QuanLyVatLieu.XiMang)listXiMang.get(i)).tinhTongTien();
                index=i;
            }
        }
        System.out.println("It tien nhat:"+listXiMang.get(index).Display());
    }
    //4.Sap xep don hang theo ma A-Z
    public void SapXep(){
        listXiMang.sort(Comparator.comparing(VatLieu::getMa).reversed());
        System.out.println("Danh sách sau khi sắp xếp theo mã từ A -> Z:");
        DisplayInfo();
    }

}
