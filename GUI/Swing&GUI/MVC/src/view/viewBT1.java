package view;

import javax.swing.*;

import controller.controlBT1;
import model.modelBT1;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class viewBT1 extends JFrame {
    private modelBT1 model;
    private JButton b1;
    private JButton b2;
    private JButton b3;
    private JButton b4;
    private JPanel panel1;
    private JPanel panel2;
    private JLabel label;
    private Font font;
    private ActionListener ac;

    public viewBT1() {
        this.model = new modelBT1();
        this.init();

    }
    public void init(){
        //tao font chu
        font=new Font("Arial",Font.BOLD,20);

        ac=new controlBT1(this);

        this.setTitle("Last Number");
        this.setFont(font);//gan font chu
        this.setSize(300,600);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(15,15));
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        b1=new JButton("1");
        b1.addActionListener(ac);
        b2=new JButton("2");
        b2.addActionListener(ac);
        b3=new JButton("3");
        b3.addActionListener(ac);
        b4=new JButton("4");
        b4.addActionListener(ac);
        panel1=new JPanel(new GridLayout(2,2,15,15));
        panel2=new JPanel(new BorderLayout());
        label=new JLabel("...",JLabel.CENTER);

        //Gan font chu
        b1.setFont(font);
        b2.setFont(font);
        b3.setFont(font);
        b4.setFont(font);
        label.setFont(font);

        panel1.add(b1);
        panel1.add(b2);
        panel1.add(b3);
        panel1.add(b4);
        panel2.add(label,BorderLayout.CENTER);

        this.add(panel1,BorderLayout.CENTER);
        this.add(panel2,BorderLayout.SOUTH);

        this.setVisible(true);
    }
    public void change1(){
        this.model.value1();
        this.label.setText("Da nhan so:"+model.getValue());
    }
    public void change2(){
        this.model.value2();
        this.label.setText("Da nhan so:"+model.getValue());
    }
    public void change3(){
        this.model.value3();
        this.label.setText("Da nhan so:"+model.getValue());
    }
    public void change4(){
        this.model.value4();
        this.label.setText("Da nhan so:"+model.getValue());
    }

}
