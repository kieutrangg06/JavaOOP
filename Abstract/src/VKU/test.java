package VKU;

public class test {
    public static void main(String[] args) {
        Circle circle=new Circle();
        circle.Input();
        System.out.println(circle.getArea());
        System.out.println(circle.getPerimeter());
        System.out.println(circle.toString());

        Rectangle rectangle=new Rectangle();
        rectangle.Input();
        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());
        System.out.println(rectangle.toString());
    }
}
