package Ex2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Management management=new Management();
        Scanner sc=new Scanner(System.in);
        int chose=0;
        do{
            System.out.println("-----Menu------");
            System.out.println("1.Add new building materials");
            System.out.println("2.Search by price");
            System.out.println("3.Display the building material that has high quantity");
            System.out.println("4.Exit the program");
            System.out.println("Enter chose:");
            chose=sc.nextInt();
            switch (chose){
                case 1:management.add();
                break;
                case 2:management.searchbyPrice();
                break;
                case 3:management.highQuantity();
                break;
                case 4:System.exit(0);
            }
        }while (chose!=4);
    }
}
