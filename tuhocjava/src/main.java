import java.util.SortedMap;

public class main {
    public static void main(String[] args) {
    //khoi tao doi tuong:
//        SinhVien sv1=new SinhVien();
//        sv1.hienThithongTin();

        SinhVien sv2=new SinhVien("Le Thi Kieu Trang", 9.0);
        sv2.hienThithongTin();

    //Getter:
        System.out.println("Hien thi:"+sv2.getHovaten());
        System.out.println("Hien thi:"+sv2.getDiem());
    //Setter:
        sv2.setHovaten("Nho");
        sv2.hienThithongTin();
    //Method:
        double tinhdtbsv2= sv2.dtb(7.5, 5.8);
        System.out.println(tinhdtbsv2);
    //toString:
        System.out.println(tinhdtbsv2);

    }
}
