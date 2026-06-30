package Test;

import Controller.student;
import Dao.userDao;
import View.student;

public class test {
    public static void main(String[] args) {
        student view = new student();
        userDao userDao = new userDao();
        StudentController controller = new StudentController(view, userDao);
    }
}

