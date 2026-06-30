package test;

import dao.SachDao;
import model.Sach;

import java.util.ArrayList;

public class TestSachDao {
    public static void main(String[] args) {
//        Sach sach1=new Sach("NS123","Java",87,2024);
//        Sach sach=new Sach("NS980","C++", 90.8F,2019);
//
//        SachDao.getInstance().insert(sach1);
//        SachDao.getInstance().insert(sach);
//
//        for (int i = 0; i < 1000; i++) {
//            Sach s = new Sach("LT"+i, "Lập trình i: "+i, 20000, 2015);
//            SachDao.getInstance().insert(sach);
//        }
//
//        Sach sach2 = new Sach("NS123", "Lập trình C", 100000, 2030);
//        SachDao.getInstance().update(sach2);
//
//        SachDao.getInstance().delete(sach2);

//        ArrayList<Sach> list=SachDao.getInstance().selectAll();
//        for (Sach sach:list) {
//            System.out.println(sach.toString());
//        }

        ArrayList<Sach> list2=SachDao.getInstance().selectByCondition("id='NS980'");
        for (Sach sach:list2) {
            System.out.println(sach.toString());
        }
    }
}
