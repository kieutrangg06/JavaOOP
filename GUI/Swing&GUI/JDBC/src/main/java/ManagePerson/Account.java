package ManagePerson;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class Account extends JFrame {
    JFrame jFrame=new JFrame("Manage Person");

    JPanel jpEmail=new JPanel(new GridLayout(1,2));
    JLabel jlbEmail=new JLabel("Email");
    JTextField jtfEmail=new JTextField(30);

    JPanel jpPass=new JPanel(new GridLayout(1,2));
    JLabel jlbPass=new JLabel("Password");
    JPasswordField jpfPass=new JPasswordField(30);

    JPanel jpGender=new JPanel(new GridLayout(1,3));
    JLabel jlbGender=new JLabel("Gender");
    //Chọn một trong số nhiều tùy chọn
    JRadioButton rdbMale=new JRadioButton("Male");
    JRadioButton rdbFemale=new JRadioButton("Female");
    //Nhóm các nút lại, chỉ một nút có thể được chọn tại một thời điểm
    ButtonGroup btgGender=new ButtonGroup();

    JPanel jpNational=new JPanel(new GridLayout(1,2));
    JLabel jlbNational=new JLabel("National");
    String nation[]={"Việt Nam","Lào","Thái Lan","Campuchia"};
    //Hiển thị danh sách các tùy chọn mà người dùng có thể chọn một
    JComboBox cbNational=new JComboBox<>(nation);

    JPanel jpStudy=new JPanel(new GridLayout(1,3));
    JLabel jlbStudy=new JLabel("Study");
    //Cho phép người dùng chọn một hoặc nhiều tùy chọn từ một danh sách
    JCheckBox cbComputer=new JCheckBox("Computer Science");
    JCheckBox cbEconomic=new JCheckBox("Economic");

    JPanel jpEnter=new JPanel(new BorderLayout());
    JButton jbEnter=new JButton("Enter");

    JPanel jpButton=new JPanel(new GridLayout(1,3));
    JButton jbUpdate=new JButton("Update");
    JButton jbDelete=new JButton("Delete");
    JButton jbSelect=new JButton("Select");
    JButton jbSearch=new JButton("Search email");

    JPanel jpTable=new JPanel(new GridLayout());
    String[] title={"Email","Password","Gender","National","Study"};
    //Cấu trúc bảng
    DefaultTableModel dftbModel=new DefaultTableModel(title,0);
    JTable tbAccount=new JTable(dftbModel);

    public Account(){
        jFrame.setSize(800,600);
        jFrame.setLayout(new GridLayout(8,3));
        jFrame.setLocationRelativeTo(null);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container cont=jFrame.getContentPane();

        jpEmail.add(jlbEmail);
        jpEmail.add(jtfEmail);

        jpPass.add(jlbPass);
        jpPass.add(jpfPass);

        jpGender.add(jlbGender);
        jpGender.add(rdbFemale);
        jpGender.add(rdbMale);
        btgGender.add(rdbMale);
        btgGender.add(rdbFemale);

        jpNational.add(jlbNational);
        jpNational.add(cbNational);

        jpStudy.add(jlbStudy);
        jpStudy.add(cbComputer);
        jpStudy.add(cbEconomic);

        jpEnter.add(jbEnter,BorderLayout.CENTER);

        jpButton.add(jbDelete);
        jpButton.add(jbUpdate);
        jpButton.add(jbSelect);
        jpButton.add(jbSearch);

        cont.add(jpEmail);
        cont.add(jpPass);
        cont.add(jpGender);
        cont.add(jpNational);
        cont.add(jpStudy);
        cont.add(jpEnter);
        cont.add(jpButton);

        tbAccount.setSize(400,300);
        cont.add(new JScrollPane(tbAccount));

        jbEnter.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB=new ConnectDB();
                    cDB.setConnect();

                    String gender=null;
                    if(rdbFemale.isSelected()){
                        gender=rdbFemale.getText();
                    }
                    if (rdbMale.isSelected()){
                        gender=rdbMale.getText();
                    }

                    String national=cbNational.getSelectedItem().toString();

                    String study="";
                    if(cbComputer.isSelected()){
                        study=study.concat(cbComputer.getText());
                    }
                    if(cbEconomic.isSelected()){
                        study=study.concat(cbEconomic.getText());
                    }

                    int record= cDB.act("Insert into account values('"+jtfEmail.getText()+"','"+jpfPass.getText()+"','"+gender+"','"+national+"','"+study+"')");
                    if(record>0){
                        JOptionPane.showMessageDialog(null,"Enter OK");
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        jbUpdate.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB=new ConnectDB();
                    cDB.setConnect();

                    String gender=null;
                    if(rdbFemale.isSelected()){
                        gender=rdbFemale.getText();
                    }
                    if (rdbMale.isSelected()){
                        gender=rdbMale.getText();
                    }

                    String national=cbNational.getSelectedItem().toString();

                    String study="";
                    if(cbComputer.isSelected()){
                        study=study.concat(cbComputer.getText());
                    }
                    if(cbEconomic.isSelected()){
                        study=study.concat(cbEconomic.getText());
                    }

                    int record= cDB.act("Update account set pass='" + jpfPass.getText() + "',gender ='" + gender + "',national='" + national + "',study='" + study + "' where email ='" + jtfEmail.getText() + "'");
                    if(record>0){
                        JOptionPane.showMessageDialog(null,"Update OK");
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        jbDelete.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB=new ConnectDB();
                    cDB.setConnect();

                    int record= cDB.act("Delete from account where email ='" + jtfEmail.getText()+"'");
                    if(record>0){
                        JOptionPane.showMessageDialog(null,"Delete OK");
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        jbSelect.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB=new ConnectDB();
                    ResultSet rs = cDB.getData("select * from account");

                    while (rs.next()){
                        String email=rs.getString("email");
                        String pass = rs.getString("pass");
                        String gender = rs.getString("gender");
                        String national = rs.getString("national");
                        String study = rs.getString("study");
                        String row[]=new String[]{email, pass, gender, national, study};
                        dftbModel.addRow(row);
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        jbSearch.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ConnectDB cDB = new ConnectDB();
                    ResultSet rs = cDB.getData("select * from account where email='" + jtfEmail.getText() + "'");
                    dftbModel.setRowCount(0);
                    while (rs.next()) {
                        String email = rs.getString("email");
                        String pass = rs.getString("pass");
                        String gender = rs.getString("gender");
                        String national = rs.getString("national");
                        String study = rs.getString("study");
                        String row[] = {email, pass, gender, national, study};
                        dftbModel.addRow(row);
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

//        ListSelectionModel cell = tbAccount.getSelectionModel();
//        cell.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
//
//        cell.addListSelectionListener(new ListSelectionListener() {
//            @Override
//            public void valueChanged(ListSelectionEvent e) {
//                String selectedData = null;
//
//                int[] selectedRow = tbAccount.getSelectedRows();
//                int[] selectedColumns = tbAccount.getSelectedColumns();
//                for (int i = 0; i < selectedRow.length; i++) {
//                    selectedData = (String) tbAccount.getName();
//                }
//                System.out.println("Selected: " + selectedData);
//            }
//        });
//
//        tbAccount.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
//            @Override
//            public void valueChanged(ListSelectionEvent e) {
//                cbComputer.setSelected(false);
//                cbEconomic.setSelected(false);
//                jtfEmail.setText(tbAccount.getValueAt(tbAccount.getSelectedRow(), 0).toString());
//                jpfPass.setText(tbAccount.getValueAt(tbAccount.getSelectedRow(), 1).toString());
//                String gender = tbAccount.getValueAt(tbAccount.getSelectedRow(), 2).toString();
//                if(gender.equals("Female")) rdbFemale.setSelected(true);
//                if(gender.equals("Male")) rdbMale.setSelected(true);
//                cbNational.setSelectedItem(tbAccount.getValueAt(tbAccount.getSelectedRow(), 3).toString());
//                if(tbAccount.getValueAt(tbAccount.getSelectedRow(), 4).toString().contains("Economic")) cbEconomic.setSelected(true);
//                if(tbAccount.getValueAt(tbAccount.getSelectedRow(), 4).toString().contains("Computer")) cbComputer.setSelected(true);
//            }
//        });


        jFrame.setVisible(true);
    }

    public static void main(String[] args) {
        new Account();
    }

}