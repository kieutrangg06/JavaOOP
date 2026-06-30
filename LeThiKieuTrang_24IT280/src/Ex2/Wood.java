package Ex2;

import java.util.Scanner;

public class Wood extends Building  {
    private String color;

    public Wood(String id, int quantity, double price, String color) {
        super(id, quantity, price);
        this.color = color;
    }

    public Wood() {
        super();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String Display() {
        return super.Display()
                +"Wood{" +
                "color='" + color;
    }
    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Enter color:");
        color=sc.nextLine();
    }
}
