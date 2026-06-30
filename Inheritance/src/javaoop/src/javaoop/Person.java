package javaoop;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Person {
    protected String id;
    protected Date day;

    public Person(String id, Date day) {
        this.id = id;
        this.day= day;
    }

    public Person() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDay() {
        return day;
    }

    public void setDay(Date day) {
        this.day = day;
    }
    public void Input() throws ParseException {
        Scanner sc=new Scanner(System.in);
        System.out.println("id=");
        this.id= sc.nextLine();
        System.out.println("day=");
        //Dung ham date:
        String dayofbirth=sc.nextLine();
        SimpleDateFormat formatter=new SimpleDateFormat("yyyy-MM-dd");
        Date days=formatter.parse(dayofbirth);

        this.setDay(days);

    }
    public void Display(){
        System.out.println("ID="+this.getId()+"has day:"+this.getDay());
    }

    protected void inputRate() {
    }
}
