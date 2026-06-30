package ManagePerson;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.ResultSet;

public class loginGUI extends JFrame {
    JFrame f = new JFrame("Login");

    JLabel lblEmail = new JLabel("Email");
    JTextField tfEmail = new JTextField(30);

    JLabel lblPass = new JLabel("Password");
    JPasswordField tfPass = new JPasswordField(30);

    JButton btnLogin = new JButton("Login");

    public loginGUI() {
        f.setSize(400, 200);
        f.setLayout(new GridLayout(3, 2));
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);

        Container cont = f.getContentPane();

        cont.add(lblEmail);
        cont.add(tfEmail);

        cont.add(lblPass);
        cont.add(tfPass);

        cont.add(btnLogin);

        btnLogin.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = tfEmail.getText();
                String password = String.valueOf(tfPass.getPassword());

                try {
                    ConnectDB cDB = new ConnectDB();
                    cDB.setConnect();
                    ResultSet rs = cDB.getData("SELECT * FROM account WHERE email = '" + email + "' AND pass = '" + password + "'");

                    if (rs.next()) {
                        JOptionPane.showMessageDialog(f, "Login Successful!");
                        f.dispose(); // Đóng cửa sổ login
                        new Account(); // Mở cửa sổ quản lý tài khoản
                    } else {
                        JOptionPane.showMessageDialog(f, "Invalid Email or Password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new loginGUI();
    }
}
