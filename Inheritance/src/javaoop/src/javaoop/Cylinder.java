package javaoop;

import java.util.Scanner;

public class Cylinder extends cicle {
    private double height;

    public Cylinder(double radius, String color, double height) {
        super(radius, color);
        this.height = height;
    }
    public Cylinder(){

    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public String toString() {
        return "Cylinder{" +
                "height=" + height +
                ", radius=" + radius +
                ", color='" + color + '\'' +
                '}';
    }
    public double caculateVolume(){
        return Area()*height;
    }
    public void inputHeight(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter height:");
        this.height= sc.nextDouble();
    }
}
