package QuanLyPTGT;

import java.util.ArrayList;
import java.util.Scanner;

public class Manager {
    ArrayList<Vehical> list;

    public Manager(ArrayList<Vehical> list) {
        this.list = list;
    }

    public Manager() {
        this.list = new ArrayList<>();
    }
    Scanner sc=new Scanner(System.in);
    public void addVehical(){
        Vehical v=null;
        System.out.println("Nhap so luong phuong tien:");
        int size=sc.nextInt();
        sc.nextLine();
        for(int i=0; i<size;i++) {
            System.out.println("Nhap lua chon(oto/xe dien):");
            String chose = sc.nextLine();
            if(chose.equals("oto")){
                v=new Car();
                v.Input();
            }
            else if(chose.equals("xe dien")){
                v=new ElectricScooter();
                v.Input();
            }
            list.add(v);
        }
    }

    public void searchVehical(){
        System.out.println("Nhap id:");
        int key=sc.nextInt();
        for(int i=0; i<list.size();i++){
            if(key==list.get(i).id){
                System.out.println(list.get(i).toString());
            }
        }
    }

    public void displayVehical(){
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i).toString());
        }
    }
}
