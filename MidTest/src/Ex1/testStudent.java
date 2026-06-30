package Ex1;

public class testStudent {
    public static void main(String[] args) {
        Student student=new Student();
        student.Input();
        System.out.println(student.DisplayInfo());
        System.out.println("Average mark is:"+student.avarageMark());
    }
}
