package Ex2;

import java.util.Scanner;

public class Building {
    protected String id;
    protected int quantity;
    protected double price;

    public Building(String id, int quantity, double price) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
    }

    public Building(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String Display() {
        return "Building{" +
                "id='" + id + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
    Scanner sc=new Scanner(System.in);
    public void Input(){
        System.out.println("Enter id:");
        id=sc.nextLine();
        System.out.println("Enter quantity:");
        quantity=sc.nextInt();
        System.out.println("Enter price:");
        price=sc.nextDouble();
    }
}
