package JFrame;

import javax.swing.*;

public class MyWindow extends JFrame {
    //Ham constructor
    public MyWindow(){
        //Tat 1 cua so, se tat tat ca, chtring stop
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public void Hienthi(){
        this.setVisible(true);
    }
    public void HienThi(String name){
        this.setVisible(true);
        this.setTitle(name);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        MyWindow myWindow=new MyWindow();
        MyWindow myWindow1=new MyWindow();
        myWindow1.Hienthi();
        myWindow.HienThi("Kieu Trang");
    }

}
