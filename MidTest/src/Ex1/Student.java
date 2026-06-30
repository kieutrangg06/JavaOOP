package Ex1;

import java.util.Arrays;
import java.util.Scanner;

public class Student {
    private String name;
    private int age;
    private String address;
    private float []markOfSub;

    public Student(String name, int age, String address, float[] markOfSub) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.markOfSub = markOfSub;
    }

    public Student(){}

    public String DisplayInfo() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                ", markOfSub=" + Arrays.toString(markOfSub) +
                '}';
    }
    Scanner sc=new Scanner(System.in);
    public void Input(){
        System.out.println("Enter name:");
        name= sc.nextLine();
        System.out.println("Enter age:");
        age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter address:");
        address=sc.nextLine();
        System.out.println("Enter number of mark:");
        int size=sc.nextInt();
        //Khai bao mang
        markOfSub = new float[size];

        for (int i=0; i< size; i++){
            System.out.println("Enter mark "+(i+1)+":");
            markOfSub[i]= sc.nextFloat();
        }
    }
    public float avarageMark(){
        float sum=0;
        for (float mark:markOfSub){
            sum+=mark;
        }
        return sum/markOfSub.length;
    }
}
