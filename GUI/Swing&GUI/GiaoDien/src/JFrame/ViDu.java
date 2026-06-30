package JFrame;

import javax.swing.*;

public class ViDu {
    public static void main(String[] args) {
        JFrame jf=new JFrame();
        //Hien thi
        jf.setVisible(true);
        //Kich thuoc
        jf.setSize(600,400);
        //Tieu de
        jf.setTitle("Vi Du");
        //Vi tri
        jf.setLocation(300,500);
        //Khi tat cua so thi tat luon chuong tring
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
