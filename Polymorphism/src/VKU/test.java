package VKU;

public class test {
    public static void main(String[] args) {
        caculateArea circle=new caculateArea();
        System.out.println("Area circle:"+circle.area(3.9));

        caculateArea square=new caculateArea();
        System.out.println("Area square:"+square.area(5,8));

        caculateArea retangle=new caculateArea();
        System.out.println("area retangle:"+retangle.area(8.7));
    }
}
