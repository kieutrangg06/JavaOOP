package QuanLyPTGT;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Manager manager=new Manager();
        Scanner sc=new Scanner(System.in);
        int choice=0;
        do{
            System.out.println("\n=== Menu Quản Lý Phương Tiện ===");
            System.out.println("1. Thêm xe phuong tien");
            System.out.println("2. Tìm kiếm phương tiện");
            System.out.println("3. Hiển thị danh sách phương tiện");
            System.out.println("4. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            switch (choice){
                case 1:manager.addVehical();
                break;
                case 2: manager.searchVehical();
                break;
                case 3: manager.displayVehical();
                break;
                case 4: System.exit(0);
                break;
            }
        }while (choice!=4);
    }
}
