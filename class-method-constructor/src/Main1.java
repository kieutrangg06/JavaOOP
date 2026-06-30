public class Main1 {
//    public static void main(String[] args) {
//        MyDate md=new MyDate(23,6,1876);
//        md.printDay();
//        md.printMonth();
//        md.printYear();
//        md.printDate();
//    }


    public static void main(String[] args) {
        MyDate md=new MyDate(12,5,2025);
        MyDate md1=new MyDate(12,5,2025);
//        System.out.println(md.getDay());
//        md.setDay(35);
//        System.out.println(md.getDay());
//
//        System.out.println(md);
        System.out.println(md.equals(md1));
        System.out.println(md.hashCode());
        System.out.println(md1.hashCode());
    }
}