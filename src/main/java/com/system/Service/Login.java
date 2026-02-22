package com.system.Service;

import com.system.Controller.AdminController;
import com.system.Controller.StudentController;
import com.system.Controller.TeacherController;
import com.system.Mapper.UserToAdmin;
import com.system.Mapper.UserToStudent;
import com.system.Mapper.UserToTeacher;
import com.system.Model.Dao.UserDao;
import com.system.Model.Entityes.Admin;
import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.Teacher;
import com.system.Model.Entityes.User;
import com.system.Utiltes.Common;

import java.util.Scanner;

public class Login {
    static Scanner input = new Scanner(System.in);
    private static final UserDao USER_DAO = new UserDao();

    public User loginUser() {
        User user = new User();
        System.out.println("Enter your email:");
        user.setEmail(input.next());
        if (Common.isExist(user.getEmail()) != 1) {
            return createNotFoundUser("Not Found");
        }
        System.out.println("Enter password:");
        String password = Common.HashPassword(input.next());
        user.setId(Common.getUserId(user.getEmail()));
        user = USER_DAO.getUser(user);
        if (password.equals(user.getPassword().getPassword())) {
            System.out.println("Login successful");
            return user;
        } else {
            user.setRole("Wrong Password");
            return user;
        }
    }

    public Object fetchData(User user) {
        if (user == null) {
            return createNotFoundUser("User object is null.");
        }

        String role = user.getRole();
        if (role == null) {
            return createNotFoundUser("User role is null.");
        }

        switch (role) {
            case "student":
                return fetchStudentData(user);
            case "teacher":
                return fetchTeacherData(user);
            case "admin":
                return fetchAdminData(user);
            default:
                return createNotFoundUser("Invalid role: " + role);
        }
    }

    private User createNotFoundUser(String message) {
        User u2 = new User();
        u2.setRole(message);
        return u2;
    }

    private Student fetchStudentData(User user) {
        Student st = UserToStudent.userToStudent(user);
        StudentController sc = new StudentController();
        sc.getStudent(st);
        return st;
    }

    private Teacher fetchTeacherData(User user) {
        Teacher t = UserToTeacher.UserToTeacher(user);
        TeacherController tc = new TeacherController();
        tc.getTeacher(t);
        return t;
    }

    private Admin fetchAdminData(User user) {
        Admin admin = UserToAdmin.createAdmin(user);
        AdminController ac = new AdminController();
        return ac.getAdmin(admin);
    }
}
