package JPanel;

import javax.swing.*;
import java.awt.*;

public class MyCaculator extends JFrame {
    public MyCaculator(){
        //Khoi tao Frame
        this.setTitle("Caculator");
        this.setSize(400,600);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        //Tao Panel chua textfield
        JPanel jPanel_head=new JPanel();
        jPanel_head.setLayout(new BorderLayout());

        JTextField textField=new JTextField(50);
        jPanel_head.add(textField);

        //Tao panel chua nut bam
        JPanel jPanelButton=new JPanel();
        jPanelButton.setLayout(new GridLayout(4,3));
        for(int i=0;i<=9;i++){
            JButton jButton=new JButton(i+"");//Chi nhan text nen can +" "
            jPanelButton.add(jButton);
        }
        JButton jButton_cong=new JButton("+");
        JButton jButton_tru=new JButton("-");
        JButton jButton_nhan=new JButton("*");
        JButton jButton_chia=new JButton("/");
        JButton jButton_bang=new JButton("=");
        JButton jButton_thang=new JButton("#");
        jPanelButton.add(jButton_cong);
        jPanelButton.add(jButton_tru);
        jPanelButton.add(jButton_nhan);
        jPanelButton.add(jButton_chia);
        jPanelButton.add(jButton_bang);
        jPanelButton.add(jButton_thang);

        //Frame chuong trinh chinh
        this.add(jPanelButton,BorderLayout.CENTER);
        this.add(jPanel_head,BorderLayout.NORTH);

        this.setVisible(true);
    }

    public static void main(String[] args) {
//        com.sun.java.swing.plaf.gtk.GTKLookAndFeel
//        com.sun.java.swing.plaf.motif.MotifLookAndFeel
//        com.sun.java.swing.plaf.windows.WindowsLookAndFeel
        try {
            // Set System L&F, moi hang moi khac
//            UIManager.setLookAndFeel("com.sun.java.swing.plaf.motif.MotifLookAndFeel");
//                    UIManager.getSystemLookAndFeelClassName();
            //Mac dinh theo may tinh
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            new MyCaculator();
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
