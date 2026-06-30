package Ex2;

import java.util.Scanner;

public class Cement extends Building {
    private int typeFilel;

    public Cement(String id, int quantity, double price, int typeFilel) {
        super(id, quantity, price);
        this.typeFilel = typeFilel;
    }

    public Cement() {
        super();
    }

    public int getTypeFilel() {
        return typeFilel;
    }

    public void setTypeFilel(int typeFilel) {
        this.typeFilel = typeFilel;
    }

    @Override
    public String Display() {
        return super.Display()
                +"Cement{" +
                "typeFileli=" + typeFilel;

    }

    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Enter type field:");
        typeFilel=sc.nextInt();
    }

}
