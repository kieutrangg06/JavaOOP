package javaoop;

import java.text.ParseException;
import java.util.Scanner;

public class Employee extends Person{
   private double rate;

    public Employee() {
        super();
        this.rate = rate;
    }

    public Employee(double rate) {
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
    public void Input() throws ParseException {
        Scanner sc=new Scanner(System.in);
        super.Input();
        System.out.println("Input rate:");
        this.rate=Double.parseDouble(sc.nextLine());
    }
//    public void inputRate(){
//        Scanner sc=new Scanner(System.in);
//        super.inputRate();
//        System.out.println("Input rate=");
//        this.rate=Double.parseDouble(sc.nextLine());
//    }
    public double getSalary(){
        return this.rate*2300000;
    }
    public void Display(){
        super.Display();
        System.out.println("has day="+getDay());
    }

}
