package Controller;

import Dao.user;
import Model.user;
import View.student;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentController {
    private student stu;
    private user userDao;

    public StudentController(student stu, user userDao) {
        this.stu = stu;
        this.user = userDao;
        this.stu.addRegisterListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String email = stu.getEmail();
                String password = stu.getPassword();
                String gender = stu.getGender();
                String qualification = stu.getQualification();

                user user = new user(email, password, gender, qualification);
                int result = userDao.insert(user);
                if (result > 0) {
                    JOptionPane.showMessageDialog(stu.getFrame(), "Registration Successful");
                } else {
                    JOptionPane.showMessageDialog(stu.getFrame(), "Registration Failed");
                }
            }
        });
    }
}
