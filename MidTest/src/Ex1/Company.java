package Ex1;

import java.util.Scanner;

public class Company {
    private String name;
    private String address;
    private float cost;
    private  float income;
    private float benefit;

    public Company(String name, String address, float cost, float income, float benefit) {
        this.name = name;
        this.address = address;
        this.cost = cost;
        this.income = income;
        this.benefit = benefit;
    }
    public Company(){}

    Scanner sc=new Scanner(System.in);
    public void Input(){
        System.out.println("Enter name:");
        name=sc.nextLine();
        System.out.println("Enter address:");
        address=sc.nextLine();
        System.out.println("Enter cost:");
        cost=sc.nextFloat();
        System.out.println("Enter income:");
        income=sc.nextFloat();
    }
    public float caculateBenefit(){
        benefit=income-cost;
        return benefit;
    }
    public String DispalyInfo() {
        return "Company{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", cost=" + cost +
                ", income=" + income +
                ", benefit=" + benefit +
                '}';
    }
}
