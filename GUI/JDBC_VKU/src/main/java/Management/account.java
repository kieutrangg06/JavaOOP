package Management;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.plaf.synth.SynthButtonUI;
import javax.swing.table.DefaultTableModel;

public class account extends JFrame {
    JFrame f = new JFrame();

    JLabel lblEmail = new JLabel("Email");
    JTextField tfEmail = new JTextField(30);

    JLabel lblPass = new JLabel("Password");
    JPasswordField tfPass = new JPasswordField(30);

    JRadioButton rdoMale = new JRadioButton("Male");
    JRadioButton rdoFemale = new JRadioButton("Female");
    ButtonGroup grGender = new ButtonGroup();

    JLabel lblQualication = new JLabel("Qualification");
    String qual[]= {"Vietnam", "England","Singapore","Lao"};
    JComboBox cboQualification = new JComboBox(qual);

    JCheckBox cbComputer = new JCheckBox("Computer Science");
    JCheckBox cbEconomic	= new JCheckBox("Economic");

    JButton btnRegister = new JButton("Register");
    JButton btnEdit	= new JButton("Edit");
    JButton btnDelete = new JButton("Delete");

    JButton btnAll = new JButton("Display");
    JTable tbAccount = new JTable();
    Object[] title = {"Email","Password","Gender","Qualification","Study Field"};
    DefaultTableModel model = new DefaultTableModel(title,0);

    public account() {
        f.setSize(500, 200);
        f.setLayout(new GridLayout(8, 2));

        Container cont = f.getContentPane();

        cont.add(lblEmail);
        cont.add(tfEmail);

        cont.add(lblPass);
        cont.add(tfPass);

        cont.add(rdoMale);
        cont.add(rdoFemale);
        grGender.add(rdoMale);
        grGender.add(rdoFemale);

        cont.add(lblQualication);
        cont.add(cboQualification);

        cont.add(cbComputer);
        cont.add(cbEconomic);

        cont.add(btnRegister);
        cont.add(btnEdit);
        cont.add(btnDelete);
        cont.add(btnAll);

        tbAccount.setSize(150, 150);
        
        cont.add(tbAccount);

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DBAccess dbAccess = new DBAccess();
                dbAccess.connect();
                String gender="";
                if(rdoMale.isSelected()) gender = rdoMale.getText();
                if(rdoFemale.isSelected()) gender = rdoFemale.getText();
                String qualification = cboQualification.getSelectedItem().toString();
                String study="";
                if(cbComputer.isSelected()) study = study.concat(cbComputer.getText())+";";
                if(cbEconomic.isSelected()) study = study.concat(cbEconomic.getText());
                int record = dbAccess.execute("Insert into account values('"+tfEmail.getText()+"','"+tfPass.getText()+"','"+gender+"','"+qualification+"','"+study+"')");
                if(record>0) JOptionPane.showMessageDialog(null, "Add student successfully");
            }
        });

        btnEdit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    DBAccess dbAccess = new DBAccess();
                    dbAccess.connect();
                    String gender="";
                    if(rdoFemale.isSelected()) gender= rdoFemale.getText();
                    if(rdoMale.isSelected()) gender= rdoMale.getText();
                    String qualification = cboQualification.getSelectedItem().toString();
                    String field ="";
                    if(cbComputer.isSelected()) field = field.concat(cbComputer.getText()) +";";
                    if(cbEconomic.isSelected()) field = field.concat(cbEconomic.getText());
                    int record = dbAccess.execute("Update account set pass='"+tfPass.getText()+"',gender ='"+gender+"',qualification='"+qualification+"',studyfield='"+field+"' where email ='"+tfEmail.getText()+"'");
                    if(record>0) JOptionPane.showMessageDialog(null, "Add student successfully");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    DBAccess dbAccess = new DBAccess();
                    dbAccess.connect();

                    int record = dbAccess.execute("Delete from account where email ='"+tfEmail.getText()+"'");
                    if(record>0) JOptionPane.showMessageDialog(null, "Add student successfully");
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });

        btnAll.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    DBAccess dbAccess = new DBAccess();
                    ResultSet rs = dbAccess.query("select * from account");
                    while(rs.next()) {
                        String email = rs.getString("email");
                        String pass = rs.getString("pass");
                        String gender = rs.getString("gender");
                        String qualification = rs.getString("qualification");
                        String field = rs.getString("studyfield");
                        Object row[]= new Object[] {email,pass,gender,qualification,field};
                        model.addRow(row);
                    }
                    tbAccount.setModel(model);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        });

		ListSelectionModel cell = tbAccount.getSelectionModel();
		cell.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		cell.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				String selectedData = null;

			    int[] selectedRow = tbAccount.getSelectedRows();
			    int[] selectedColumns = tbAccount.getSelectedColumns();
			    for (int i = 0; i < selectedRow.length; i++) {
			          selectedData = (String) tbAccount.getName();
			      }
			      System.out.println("Selected: " + selectedData);
			}
		});

        tbAccount.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                cbComputer.setSelected(false);
                cbEconomic.setSelected(false);
                tfEmail.setText(tbAccount.getValueAt(tbAccount.getSelectedRow(), 0).toString());
                tfPass.setText(tbAccount.getValueAt(tbAccount.getSelectedRow(), 1).toString());
                String gender = tbAccount.getValueAt(tbAccount.getSelectedRow(), 2).toString();
                if(gender.equals("Female")) rdoFemale.setSelected(true);
                if(gender.equals("Male")) rdoMale.setSelected(true);
                cboQualification.setSelectedItem(tbAccount.getValueAt(tbAccount.getSelectedRow(), 3).toString());
                if(tbAccount.getValueAt(tbAccount.getSelectedRow(), 4).toString().contains("Economic")) cbEconomic.setSelected(true);
                if(tbAccount.getValueAt(tbAccount.getSelectedRow(), 4).toString().contains("Computer")) cbComputer.setSelected(true);
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new account();
    }

}
