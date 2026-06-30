package BoCuc;

import javax.swing.*;
import java.awt.*;

public class MyBorderLayout extends JFrame {
    public MyBorderLayout(){
        this.setTitle("Kieu Tranggg");
        this.setSize(600,400);
        this.setLocationRelativeTo(null);

        //set layout
        BorderLayout borderLayout1=new BorderLayout(15,30);
        this.setLayout(borderLayout1);

        JButton button1=new JButton("1");
        JButton button2=new JButton("2");
        JButton button3=new JButton("3");
        JButton button4=new JButton("4");
        JButton button5=new JButton("5");
        this.add(button1,BorderLayout.NORTH);
        this.add(button2,BorderLayout.WEST);
        this.add(button3,BorderLayout.EAST);
        this.add(button4,BorderLayout.CENTER);
        this.add(button5,BorderLayout.SOUTH);

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new MyBorderLayout();
    }
}
