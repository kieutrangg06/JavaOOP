import java.util.Objects;

public class MyDate {
//    private int day;
//    private int month;
//    private int year;
//
//    public MyDate(int day, int month, int year) {
//        this.day = day;
//        this.month = month;
//        this.year = year;
//    }
//
//    public void  printDay(){
//        System.out.println(day);
//    }
//    public void  printMonth(){
//        System.out.println(month);
//    }
//    public void printYear(){
//        System.out.println(year);
//    }
//    public void printDate(){
//        System.out.println(day+"/"+month+"/"+year);
//    }


    private int day;
    private int month;
    private int year;

    public MyDate(int day, int month, int year) {
        if (day>1 && day<31) {
            this.day = day;
        }
        else
            this.day=1;

        this.month = month;
        this.year = year;
    }
//
//    public int getDay() {
//        return day;
//    }
//
//    public void setDay(int day) {
//        if (day>1 && day<31) {
//            this.day = day;
//        }
//        else
//            this.day=1;
//    }
//
//    @Override
//    public String toString() {
//        return "MyDate{" +
//                "day=" + day +
//                ", month=" + month +
//                ", year=" + year +
//                '}';
//    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MyDate myDate = (MyDate) o;
        return day == myDate.day && month == myDate.month && year == myDate.year;
    }

    @Override
    public int hashCode() {
        return Objects.hash(day, month, year);
    }


}

