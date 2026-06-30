package javaoop;

public class text {
    public static void main(String[] args) {
        cicle c1=new cicle();
        c1.Input();
        System.out.println(c1.Area());


        cylinder cy1=new cylinder();
        cy1.Input();
        cy1.inputHeight();
        System.out.println(cy1.Area());
        System.out.println(cy1.caculateVolume());

    }



}
