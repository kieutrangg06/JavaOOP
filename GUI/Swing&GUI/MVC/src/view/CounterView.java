package view;

import controller.CounterControlListen;
import model.CounterModel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class CounterView extends JFrame { //Hiển thị giao diện, gán sự kiện
    //Khai bao
    private CounterModel counterModel;//De tuong tac voi lop ben kia
    private JButton button_up;
    private JButton button_down;
    private JButton button_reset;
    private  JLabel label_value;
    private ActionListener ac;

    //Khoi tao
    public CounterView() {
        this.counterModel=new CounterModel();
        this.init();//Cần gọi phương thức init() trong lớp CounterView để tạo giao diện khi khởi tạo.
    }
    public void init(){
        //Khoi tao Frame
        this.setTitle("Counter");
        this.setSize(300,300);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Khoi tao Panel
        JPanel jPanel=new JPanel();
        jPanel.setLayout(new BorderLayout());

        //Khoi tao cac nut, lable
        ac=new CounterControlListen(this);//CounterView đang tạo một đối tượng CounterControlListen và truyền chính nó (this) vào constructor của CounterControlListen
        button_up=new JButton("UP");
        button_up.addActionListener(ac);
        button_down=new JButton("DOWN");
        button_down.addActionListener(ac);//khi người dùng nhấn nút "DOWN", hành động được định nghĩa trong ac (đối tượng CounterControlListen) sẽ được thực hiện.
        button_reset=new JButton("RESET");
        button_reset.addActionListener(ac);
        label_value=new JLabel(this.counterModel.getValue()+"",JLabel.CENTER);//hiển thị văn bản hoặc hình ảnh trên đồ họa giao diện, can giua

        //add cac thanh phan vao Panel
        jPanel.add(button_up,BorderLayout.WEST);
        jPanel.add(button_down,BorderLayout.EAST);
        jPanel.add(button_reset,BorderLayout.SOUTH);
        jPanel.add(label_value,BorderLayout.CENTER);

        //add Panel vao Frame
        this.add(jPanel,BorderLayout.CENTER);

        this.setVisible(true);
    }
    public void increse(){
        this.counterModel.increse();
        this.label_value.setText(this.counterModel.getValue()+"");

    }
    public void decrese(){
        this.counterModel.decrese();
        this.label_value.setText(this.counterModel.getValue()+"");
    }
    public void reset(){
        this.counterModel.reset();
        this.label_value.setText(this.counterModel.getValue()+"");
    }

}
