package b1;

import java.util.Scanner;

public class dog extends animal{
    public dog(String name) {
        super(name);
    }
    public dog(){

    }
    public void Input() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap ten:");
        this.name=sc.nextLine();

    }
    @Override
    public void eat() {
        System.out.println("gau gau");
    }

    @Override
    public void makeSound() {
        System.out.println("mam mam");
    }
}
