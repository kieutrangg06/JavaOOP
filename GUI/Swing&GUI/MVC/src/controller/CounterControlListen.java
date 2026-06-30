package controller;

import view.CounterView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CounterControlListen implements ActionListener {//lop Interface nay giup thuc hien cac thao tac, lang nge yeu cau
    //Khai bao, tuong tac voi lop ben kia
    private CounterView ctv;

    //Khoi tao
    public CounterControlListen(CounterView ctv) {
        this.ctv = ctv;
    }

    //Lang nge
    @Override
    public void actionPerformed(ActionEvent e) {
//        System.out.println("Ban da nhan nut");

        String src=e.getActionCommand();
        System.out.println("Ban da nhan nut:"+src);

        if (src.equals("UP")){
            this.ctv.increse();
        }
        else if (src.equals("DOWN")){
            this.ctv.decrese();
        }
        else if (src.equals("RESET")) {
            this.ctv.reset();

        }

    }
}
