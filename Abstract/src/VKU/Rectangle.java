package VKU;

import java.util.Scanner;

public class Rectangle extends Shape implements IShape{
    private double width;
    private double length;

    public Rectangle(String color, boolean filled, double width, double length) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }
    public Rectangle(){
        super();
    }

    @Override
    public double getArea() {
        return length*width;
    }

    @Override
    public double getPerimeter() {
        return (length+width)/2;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public String toString() {
        return super.toString()+"Rectangle{" +
                "width=" + width +
                ", length=" + length +
                '}';
    }
    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        super.Input();
        System.out.println("Enter width:");
        width=sc.nextDouble();
        System.out.println("Enter length:");
        length=sc.nextDouble();
    }
}
