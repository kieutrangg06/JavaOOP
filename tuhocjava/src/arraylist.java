import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class arraylist {
    public static void main(String[] args) {
//        //Khai bao list:
//        ArrayList<Integer> lst=new ArrayList<>();
//        //Khai bao truyen so phan tu:
//        ArrayList<Integer> lst1=new ArrayList<>(5);
        //Khai bao phan tu co dinh:
//        ArrayList<Integer> lst2=new ArrayList<>(List.of(3,5,6));
        //xuat ra:
//        System.out.println(lst);
//        System.out.println(lst1);
//        System.out.println(lst2);


        //add phan tu:
//        lst2.add(8);
//        //xuat:
//        System.out.println(lst2);
//        //add phan tu theo vtri:
//        lst2.add(3,15);
//        System.out.println(lst2);

        //size:
//        System.out.println(lst2.size());
//
//        //get:
//        System.out.println(lst2.get(4));
//
//        //remove:
//        lst2.remove(2);
//        System.out.println(lst2);

        //remove cu the gtri nao do:
//        lst2.remove(Integer.valueOf(5));
//        System.out.println(lst2);

        //set:
//        lst2.set(2,78);
//        System.out.println(lst2);

        //contain:
//        boolean text= lst2.contains(9);
//        System.out.println(text);


                                                            ///Bai tap:
        //B1:viet chuong trinh tao 1 list, n va phan tu nhap tu ban phim:
        Scanner key=new Scanner(System.in);
        System.out.println("Nhap n:");
        int n= key.nextInt();
        ArrayList<Integer> bai1=new ArrayList<>(n);
        for (int i=0; i<n; i++){
            System.out.println("Nhap vap phan tu:"+(i+1));
            int phantu= key.nextInt();
            bai1.add(phantu);
        }
        System.out.println(bai1);
        //B2:Binh phuong cac phan tu do:
        ArrayList<Integer>bai2=new ArrayList<>(n);
        for (int phanTu:bai1){
            bai2.add(phanTu*phanTu);
        }
        System.out.println(bai2);


    }
}