package QuanLySanPham_DatHang;

import java.util.ArrayList;
import java.util.Scanner;

public class Manager {
    ArrayList<Product>list=new ArrayList<>();
    Scanner sc=new Scanner(System.in);
    public void themsp(){
        System.out.println("Nhap so luong:");
        int size=sc.nextInt();
        sc.nextLine();
        for (int i=0; i<size;i++){
            System.out.println("Nhap lua chon (phone/lap/des): ");
            String chose=sc.nextLine();
            if (chose.equals("phone")){
                System.out.println("Nhap code:");
                String code=sc.nextLine();
                System.out.println("Nhap name:");
                String name=sc.nextLine();
                System.out.println("Nhap price:");
                double price=sc.nextDouble();
                System.out.println("Nhap quantity:");
                int quantity=sc.nextInt();
                sc.nextLine();
                System.out.println("Nhap brand:");
                String brand=sc.nextLine();
                System.out.println("Nhap model:");
                String model=sc.nextLine();
                System.out.println("Nhap screen size:");
                double screen_size=sc.nextDouble();
                MobilePhone mobilePhone=new MobilePhone(code,name,price,quantity,brand,model,screen_size);
                list.add(mobilePhone);
            }
            else if (chose.equals("lap")) {
                System.out.println("Nhap code:");
                String code=sc.nextLine();
                System.out.println("Nhap name:");
                String name=sc.nextLine();
                System.out.println("Nhap price:");
                double price=sc.nextDouble();
                System.out.println("Nhap quantity:");
                int quantity=sc.nextInt();
                sc.nextLine();
                System.out.println("Nhap brand:");
                String brand=sc.nextLine();
                System.out.println("Nhap model:");
                String model=sc.nextLine();
                System.out.println("Nhap processor:");
                String processor=sc.nextLine();
                Laptop laptop=new Laptop(code,name,price,quantity,brand,model,processor);
                list.add(laptop);
            }
            else if(chose.equals("des")){
                System.out.println("Nhap code:");
                String code=sc.nextLine();
                System.out.println("Nhap name:");
                String name=sc.nextLine();
                System.out.println("Nhap price:");
                double price=sc.nextDouble();
                System.out.println("Nhap quantity:");
                int quantity=sc.nextInt();
                sc.nextLine();
                System.out.println("Nhap brand:");
                String brand=sc.nextLine();
                System.out.println("Nhap model:");
                String model=sc.nextLine();
                System.out.println("Nhap ram size:");
                double ram_size=sc.nextDouble();
                DestopComputer des=new DestopComputer(code,name,price,quantity,brand,model,ram_size);
                list.add(des);
            }
        }
    }

    public void thaydoi(String key) {
        System.out.println("Nhap code can thay doi:");
        String code = sc.nextLine();
        for (int i=0; i<list.size();i++) {
            if (list.get(i).getCode().contains(key)) {
                System.out.println(list.get(i).toString());
            }

            System.out.println("Nhap thong tin moi cho san pham " + code);

            System.out.println("Nhap ten moi:");
            String name = sc.nextLine();
            System.out.println("Nhap don gia moi:");
            double price = sc.nextDouble();
            System.out.println("Nhap so luong moi:");
            int quantity = sc.nextInt();
            sc.nextLine();

            Product product = list.get(i);
            product.setName(name);
            product.setPrice(price);
            product.setQuantity(quantity);
        }

    }
}


