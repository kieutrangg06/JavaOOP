package javaoop;

import java.util.Scanner;

public class cicle {
    protected double radius;
    protected String color;

    public cicle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }
    public cicle(){

    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Cicle{" +
                "radius=" + radius +
                ", color='" + color + '\'' +
                '}';
    }
    public double Area(){
        return Math.PI*Math.pow(radius,2);
    }
    public void Input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter radius:");
        this.radius= sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter color:");
        this.color=sc.nextLine();
    }
}
