package com.system.Controller;

import com.system.Model.Dao.AdminDao;
import com.system.Model.Entityes.*;

import java.util.ArrayList;

public class AdminController {
    private final AdminDao adminDao = new AdminDao();

    public Admin getAdmin(Admin admin) {
        return adminDao.getAdmin(admin);
    }

    public ArrayList<User> getAllUsers() {
        return adminDao.getAllUsers();
    }

    public ArrayList<Student> getAllStudents() {
        return adminDao.getAllStudents();
    }

    public ArrayList<Teacher> getAllTeachers() {
        return adminDao.getAllTeachers();
    }

    public void deleteUser(User user) {
        adminDao.deleteUser(user);
    }
    public void addTeacherToCourse(Integer teacherId, Integer courseId) {
        adminDao.addTeacherToCourse(teacherId, courseId);
    }


}
