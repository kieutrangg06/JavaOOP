package Ex2;

import java.util.ArrayList;
import java.util.Scanner;

public class Management {
    ArrayList<Building>list=new ArrayList<>();
    Scanner sc=new Scanner(System.in);

    public void add(){
        System.out.println("Enter number of building materials:");
        int size=sc.nextInt();
        sc.nextLine();
        Building building=null;
        for (int i=0;i<size;i++){
            System.out.println("Enter chose (cement/wood):");
            String chose=sc.nextLine();
            if(chose.equals("cement")){
                building=new Cement();
            }
            else if(chose.equals("wood")){
                building=new Wood();
            }
            building.Input();
            list.add(building);
        }
    }

    public void searchbyPrice(){
        System.out.println("Enter price:");
        double price=sc.nextDouble();
        if(price>0) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).price == price) {
                    System.out.println(list.get(i).Display());
                }
                else
                    System.out.println("Error.No find");
            }
        }
        else
            System.out.println("Error.Price>0");
    }

    public void highQuantity(){
        int max=list.get(0).quantity;
        int index=0;
        for (int i=0;i<list.size();i++){
            if(list.get(i).quantity>max){
                max=list.get(i).quantity;
                index=i;
            }
        }
        System.out.println(list.get(index).Display());
    }


}
