package BoCuc;

import javax.swing.*;
import java.awt.*;

public class MyFlowLayout extends JFrame {
    public MyFlowLayout(){
        //Tao frame
        this.setTitle("Kieu Trang");
        this.setSize(600,400);
        this.setLocationRelativeTo(null);

        // Set Layout
        FlowLayout flowLayout = new FlowLayout();
        FlowLayout flowLayout1=new FlowLayout(FlowLayout.LEFT);
        FlowLayout flowLayout2=new FlowLayout(FlowLayout.CENTER,60,50);
        this.setLayout(flowLayout);
        this.setLayout(flowLayout1);
        this.setLayout(flowLayout2);

        // Thêm nút
        JButton jButton1 = new JButton("1");
        JButton jButton2 = new JButton("2");
        JButton jButton3 = new JButton("3");
        this.add(jButton1);
        this.add(jButton2);
        this.add(jButton3);

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new MyFlowLayout();
    }
}


