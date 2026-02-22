package com.system.Controller;

import com.system.Model.Dao.UserDao;
import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.User;

public class UserController {
    private final UserDao userDao = new UserDao();

    public User saveUser(User user) {
        return userDao.saveUser(user);
    }

    public void saveStudent(Student student) {
        userDao.creatStudent(student);
    }

    public void saveTeacher(Integer userId, String major) {
        userDao.creatTeacher(userId, major);
    }

    public int isExist(String email) {
        return userDao.isExist(email);
    }

    public Boolean checkBirthday(Integer userId, String birthday) {
        return this.userDao.checkBirthDay(userId, birthday);
    }

    public void forgotPassword(Integer userId, String password) {
        userDao.updatePassword(userId, password);
    }

}
