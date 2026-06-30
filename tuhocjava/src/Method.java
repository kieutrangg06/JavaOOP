import java.util.Scanner;

public class Method {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        //*B1:
//        System.out.println("Nhap a:");
//        float a=key.nextFloat();
//        System.out.println("Nhap b:");
//        float b= key.nextFloat();
//        float kq=coBan(a,b);
//        System.out.println(kq);

//        double kq=coBan(8, 7);
//        System.out.println(kq);

        //*B2:
//        System.out.println("Nhap a:");
//        double a = key.nextFloat();
//        System.out.println("Nhap b:");
//        double b = key.nextFloat();
//        System.out.println("Nhap c:");
//        double c = key.nextFloat();
//        String kq = phuongTrinhb2(a, b, c);
//        System.out.println(kq);

        //*B3:
//        System.out.println("Nhap a:");
//        double a=key.nextDouble();
//        System.out.println("Nhap b:");
//        double b=key.nextDouble();
//        Scanner chuoi=new Scanner(System.in);
//        System.out.println("Chon:");
//        String luaChon= chuoi.nextLine();
//        switch(luaChon){
//            case "+":
//                Cong(a,b);
//                break;
//            case "-":
//                Tru(a,b);
//                break;
//            case "*":
//                Nhan(a,b);
//                break;
//            default:
//                System.out.println("error");
//                break;
//        }

    }

    //*B1:
//    public static float coBan(float a, float b){
//        System.out.println(a);
//        System.out.println(b);
//        return a*b;

    //*B2:
//    public static String phuongTrinhb2(double a, double b, double c) {
//        if (a == 0) {
//            if (b == 0) {
//                if (c == 0)
//                    return "vo so nghiem";
//                else
//                    return "Vo nghiem";
//            } else
//                return "Nghiem duy nhat" + (-c / b);
//        } else {
//            double denta = Math.pow(b, 2) - (4 * a * c);
//            if (denta > 0) {
//                double x1 = (-b + Math.sqrt(denta)) / (2 * a);
//                double x2 = (-b - Math.sqrt(denta)) / (2 * a);
//                return "Hai nghiem phan biet: x1 = " + x1 + ", x2 = " + x2;
//            }
//            else if (denta == 0) {
//                double x0 = -b / (2 * a);
//                return "Nghiem kep: x0 = " + x0;
//            }
//            else
//                return "Vo nghiem";
//        }

    //*B3:
//    public static double Cong(double a, double b) {
//        return a+b;
//    }
//    public static double Tru(double a, double b){
//        return a-b;
//    }
//    public static double Nhan(double a, double b){
//        return a*b;
//    }
}