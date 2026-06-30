import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class HamdateTime {
    public static void main(String[] args) {
        //Ham lay thoi gian hien tai:
//        long t1=System.currentTimeMillis();
//        for (int i=0;i<=1000;i++){
//            System.out.println("Test");
//        }
//        long t2=System.currentTimeMillis();
//        System.out.println("Thoi gian chay:"+(t2-t1)+"mls");

        //TimeUnit:
//        System.out.println("365days="+ TimeUnit.DAYS.toMinutes(365)+"minute");

        //Date:
        Date date=new Date(System.currentTimeMillis());
        System.out.println(date);
        System.out.println(date.getDate()+"/"+ (date.getMonth()+1)+"/"+ (date.getYear()+1900));

    }
}
