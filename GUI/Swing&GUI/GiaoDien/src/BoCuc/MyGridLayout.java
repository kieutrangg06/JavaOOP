package BoCuc;

import javax.swing.*;
import java.awt.*;

public class MyGridLayout extends JFrame {
    public MyGridLayout (){
        this.setTitle("Kieu Tranggg");
        this.setSize(600,400);
        this.setLocationRelativeTo(null);

        //set layout
//        GridLayout gridLayout=new GridLayout();
//        this.setLayout(gridLayout);
//        JButton jButton1=new JButton("1");
//        JButton jButton2=new JButton("2");
//        this.add(jButton1);
//        this.add(jButton2);
//
//        GridLayout gridLayout1=new GridLayout(4,4);
//        this.setLayout(gridLayout1);
//        for(int i=0;i<=16;i++){
//            JButton jButton=new JButton((i+1)+"");
//            this.add(jButton);
//        }

        GridLayout gridLayout2=new GridLayout(4,4,25,25);
        this.setLayout(gridLayout2);
        for(int i=0;i<=16;i++){
            JButton jButton=new JButton((i+1)+"");
            this.add(jButton);
        }



        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new MyGridLayout();
    }

}
