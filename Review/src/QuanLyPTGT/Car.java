package QuanLyPTGT;

import java.util.Scanner;

public class Car extends Vehical{
    private int numOfSeat;

    public Car(int numOfSeat) {
        this.numOfSeat = numOfSeat;
    }

    public Car() {
        this.numOfSeat = 0;
    }

    public int getNumOfSeat() {
        return numOfSeat;
    }

    public void setNumOfSeat(int numOfSeat) {
        this.numOfSeat = numOfSeat;
    }

    public Scanner getSc() {
        return sc;
    }

    public void setSc(Scanner sc) {
        this.sc = sc;
    }

    Scanner sc=new Scanner(System.in);
    @Override
    public void Input() {
        System.out.print("Nhập mã phương tiện: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập hãng sản xuất: ");
        brand = sc.nextLine();
        System.out.print("Nhập giá phương tiện: ");
        price = sc.nextLong();
        System.out.print("Nhập số ghế: ");
        numOfSeat = sc.nextInt();
    }

    @Override
    public String toString() {
        return "Car{" +
                "numOfSeat=" + numOfSeat +
                ", sc=" + sc +
                ", id=" + id +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}
