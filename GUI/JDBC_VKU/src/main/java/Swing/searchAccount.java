package Swing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;
import java.sql.SQLException;
//Cach ve bieu do trong java//

public class searchAccount extends JFrame {
    private JFrame f = new JFrame("Search Account");
    private JPanel jpTable = new JPanel();

    //Tao bang phair tao model, co ten cac cot cua bang
    private String[] columnNames = {"Email", "Password", "Gender", "Nation", "Study Fields"};
    private DefaultTableModel model = new DefaultTableModel(columnNames, 0);
    private JTable tbAccount = new JTable(model);
    private JScrollPane scpanel = new JScrollPane(tbAccount);

    JPanel panelForm = new JPanel();

    private JPanel jpEmail = new JPanel(new GridLayout(1, 2));
    private JLabel jlbEmail = new JLabel("Email:");
    private JTextField jtfEmail = new JTextField(30);

    private JPanel jpName = new JPanel(new GridLayout(1, 2));
    private JLabel jlbName = new JLabel("Name:");
    private JTextField jtfName = new JTextField(30);

    private JPanel jpGender = new JPanel(new GridLayout(1, 2));
    private JLabel jlbGender = new JLabel("Gender:");
    private JTextField jtfGender = new JTextField(30);

    private JButton jbDisplay = new JButton("Display");

    public searchAccount() {
        f.setSize(800, 600);
        f.setLocationRelativeTo(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        jpTable.setLayout(new BorderLayout());
        jpTable.add(scpanel, BorderLayout.CENTER);

        panelForm.setLayout(new GridLayout(4, 1, 10, 10));

        jpEmail.add(jlbEmail);
        jpEmail.add(jtfEmail);

        jpName.add(jlbName);
        jpName.add(jtfName);

        jpGender.add(jlbGender);
        jpGender.add(jtfGender);

        panelForm.add(jpEmail);
        panelForm.add(jpName);
        panelForm.add(jpGender);
        panelForm.add(jbDisplay);

        f.add(jpTable, BorderLayout.CENTER);
        f.add(panelForm, BorderLayout.SOUTH);

        jbDisplay.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB=new ConnectDB();
                    ResultSet rs=cDB.getData("select*from search");
                    while (rs.next()){
                        String email=rs.getString("email");
                        String name=rs.getString("name");
                        String gender=rs.getString("gender");
                        String row[]=new String[]{email,name,gender};
                        model.addRow(row);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new searchAccount();
    }
}
