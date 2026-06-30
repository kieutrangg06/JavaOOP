package javaoop;

public class HocSinh extends ConNguoi {
    private String schoolName;
    private int age;

    public HocSinh(String name, int year, String schoolName, int age) {
        super(name, year);
        this.schoolName = schoolName;
        this.age = age;
    }
    public void homework(){
        System.out.println("text");
    }
}
