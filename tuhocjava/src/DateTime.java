import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class DateTime {
    public static void main(String[] args) {
        //Khoi tao:
//        Calendar date=Calendar.getInstance();
//        System.out.println(date);

        //Get:
//        int nam= date.get(Calendar.YEAR);
//        System.out.println(nam);
//
//        int ngay= date.get(Calendar.DATE);
//        System.out.println(ngay);
//
//        int thang=date.get(Calendar.MONTH);
//        System.out.println(thang+1);

        //Set:
//        date.set(Calendar.YEAR,2019);
//        int year=date.get(Calendar.YEAR);
//        System.out.println(year);

        //Xuat theo dinh dang:
//        SimpleDateFormat dinhDang=new SimpleDateFormat("DD/MM/YY HH/MM/SS:");
//        Date date1=date.getTime();
//        String chuyenDoi=dinhDang.format(date1);
//        System.out.println(chuyenDoi);

        //Bai tap:
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap ngay:");
        int day= sc.nextInt();
        System.out.println("Nhap thang:");
        int month= sc.nextInt();
        System.out.println("Nhap nam:");
        int year= sc.nextInt();

        Calendar birth=Calendar.getInstance();

        birth.set(year,month-1,day);

        int ngaySinh=birth.get(Calendar.DATE);
        int thangSinh=birth.get(Calendar.MONTH);
        int namSinh=birth.get(Calendar.YEAR);

        System.out.println(ngaySinh+"/"+(thangSinh+1)+"/"+namSinh);




    }
}
