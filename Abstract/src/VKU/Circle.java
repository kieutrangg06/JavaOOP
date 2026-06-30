package VKU;

import java.util.Scanner;

public class Circle extends Shape implements IShape {
    private double radius;

    public Circle(String color, boolean filled, double radius) {
        super(color, filled);
        this.radius = radius;
    }
    public Circle(){
        super();
    }

    @Override
    public double getArea() {
        return Math.PI*Math.pow(radius,2);
    }

    @Override
    public double getPerimeter() {
        return Math.PI*2*radius;
    }

    @Override
    public String toString() {
        return super.toString()+"Circle{" +
                "radius=" + radius +
                '}';
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Enter radius:");
        radius=sc.nextDouble();
    }
}
