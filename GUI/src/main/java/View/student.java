package View;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class student {
    public JFrame frame;
    public JLabel lbEmail, lbPass, lblQualification;
    public JTextField tfEmail;
    public JPasswordField tfPass;
    public JButton btnRegis;
    public JRadioButton maleButton, femaleButton;
    public ButtonGroup genderGroup;
    public JComboBox<String> cboQualification;

    public student() {
        frame = new JFrame("Student Registration");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(6, 2));

        lbEmail = new JLabel("Email");
        tfEmail = new JTextField(30);
        lbPass = new JLabel("Password");
        tfPass = new JPasswordField(30);
        lblQualification = new JLabel("Qualification");
        String[] qualifications = {"Doctor", "Master", "Bachelor", "Undergraduate"};
        cboQualification = new JComboBox<>(qualifications);

        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);

        btnRegis = new JButton("Register");

        frame.add(lbEmail);
        frame.add(tfEmail);
        frame.add(lbPass);
        frame.add(tfPass);
        frame.add(lblQualification);
        frame.add(cboQualification);

        JPanel genderPanel = new JPanel(new FlowLayout());
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        frame.add(genderPanel);

        frame.add(btnRegis);
        frame.setVisible(true);
    }

    public String getEmail() {
        return tfEmail.getText();
    }

    public String getPassword() {
        return new String(tfPass.getPassword());
    }

    public String getGender() {
        if (maleButton.isSelected()) return "Male";
        if (femaleButton.isSelected()) return "Female";
        return null;
    }

    public String getQualification() {
        return (String) cboQualification.getSelectedItem();
    }

    public void addRegisterListener(ActionListener listener) {
        btnRegis.addActionListener(listener);
    }

    public JFrame getFrame() {
        return frame;
    }
}
