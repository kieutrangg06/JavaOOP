package QuanLyPTGT;

import java.util.Scanner;

public class ElectricScooter extends Vehical implements EcoFriendly{
    private double batteryCapacity;
    private double rangePerCharge;

    public ElectricScooter(double batteryCapacity, double rangePerCharge) {
        this.batteryCapacity = batteryCapacity;
        this.rangePerCharge = rangePerCharge;
    }

    public ElectricScooter() {
        this.batteryCapacity = 0.0;
        this.rangePerCharge = 0.0;
    }

    @Override
    public double getRangePerCharge() {
        return rangePerCharge;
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
        System.out.println("Nhap dung luong pin:");
        batteryCapacity=sc.nextDouble();
        System.out.println("Nhap pham vi di chuyen moi lan sac:");
        rangePerCharge=sc.nextDouble();

    }

    @Override
    public String toString() {
        return "ElectricScooter{" +
                "batteryCapacity=" + batteryCapacity +
                ", rangePerCharge=" + rangePerCharge +
                ", sc=" + sc +
                ", id=" + id +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                '}';
    }
}
