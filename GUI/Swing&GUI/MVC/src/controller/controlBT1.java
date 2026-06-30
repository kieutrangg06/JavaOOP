package controller;
import view.viewBT1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class controlBT1 implements ActionListener {
    private viewBT1 view;

    public controlBT1(viewBT1 view) {
        this.view = view;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String src=e.getActionCommand();
        System.out.println("Da nhan nut:"+src);

        if (src.equals("1")){
            this.view.change1();
        }
        else if (src.equals("2")){
            this.view.change2();
        }
        else if (src.equals("3")){
            this.view.change3();
        }
        else if (src.equals("4")){
            this.view.change4();
        }
    }
}
