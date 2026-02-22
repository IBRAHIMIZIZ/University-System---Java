package com.system.Service.Menus.Menus;

import com.system.Controller.AdminController;
import com.system.Controller.CourseController;
import com.system.Model.Entityes.*;
import com.system.Utiltes.Common;
import com.system.Utiltes.DisplayData.AdminData;
import com.system.Utiltes.DisplayData.DisplayCourses;
import com.system.Utiltes.InputFunction;

import java.util.ArrayList;
import java.util.Objects;

public class AdminMenu {
    public void Menu(Admin admin) {
        CourseController courseController = new CourseController();
        AdminController adminController = new AdminController();
        int choice;
        do {
            System.out.println("Welcome " + admin.getName());
            System.out.println("1.show all users :  ");
            System.out.println("2.show all teachers ");
            System.out.println("3.show all students ");
            System.out.println("4.create course ");
            System.out.println("5.show university courses ");
            System.out.println("6.delete user : ");
            System.out.println("7.add teacher to course : ");
            System.out.println("0.To EXIST ");
            choice = (int) InputFunction.inputChecker("the input must be numbers");
            switch (choice) {
                case 1:
                    AdminData.displayUsers(adminController.getAllUsers());
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 2:
                    AdminData.displayTeachers(adminController.getAllTeachers());
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 3:
                    AdminData.displayStudentData(adminController.getAllStudents());
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 4:
                    System.out.println("enter ur pin code ");
                    Integer pinCode = (int) InputFunction.inputChecker("must be numbers !!");
                    if (admin.getPinCode().equals(pinCode)) {
                        Course course;
                        String s = InputFunction.inputString("enter course name : ");
                        System.out.println("enter class number : ");
                        Integer no = (int) InputFunction.inputChecker("must be numbers !!");
                        course = new Course(s, no);
                        AdminData.displayTeachers(adminController.getAllTeachers());
                        System.out.println("enter teacher id : ");
                        Integer teacherId = (int) InputFunction.inputChecker("must be numbers ");
                        if (Common.isExist(teacherId) != 0) {
                            course.setTeacherId(teacherId);
                            courseController.saveCourse(course);
                        } else {
                            System.out.println("invalid teacher id");
                        }
                    } else {
                        System.out.println("invalid pin code !!!");
                    }
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 5:
                    DisplayCourses.displayCourses(courseController.getCourse());
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 6:
                    System.out.println("enter ur pin code ");
                    pinCode = (int) InputFunction.inputChecker("must be numbers !!");
                    if (admin.getPinCode().equals(pinCode)) {
                        ArrayList<User> users = adminController.getAllUsers();
                        AdminData.displayUsers(users);
                        System.out.println("enter user id to delete it : ");
                        Integer userId = (int) InputFunction.inputChecker("must be numbers !!");
                        User user = getUser(users, userId);
                        if (user != null) {
                            adminController.deleteUser(user);
                        } else {
                            System.out.println("invalid user id");
                        }
                    } else
                        System.out.println("invalid pin code !!!");
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 7:
                    System.out.println("Enter your pin code: ");
                    pinCode = (int) InputFunction.inputChecker("Must be numbers only!");
                    if (admin.getPinCode() == pinCode) {
                        ArrayList<Teacher> teachers = adminController.getAllTeachers();
                        ArrayList<Course> courses = courseController.getCourse();
                        DisplayCourses.displayCourses(courses);
                        System.out.println("Enter course ID: ");
                        Integer courseId = (int) InputFunction.inputChecker("Must be numbers only!");
                        AdminData.displayTeachers(teachers);
                        System.out.println("Enter teacher ID: ");
                        Integer teacherId = (int) InputFunction.inputChecker("Must be numbers only!");
                        Course course = getCourse(courses, courseId);
                        if (course != null) {
                            adminController.addTeacherToCourse(teacherId, courseId);
                        } else {
                            System.out.println("Invalid course ID!");
                        }
                    } else {
                        System.out.println("Invalid pin code!");
                    }
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;

                case 0:
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }

    public User getUser(ArrayList<User> users, Integer userId) {
        for (User user : users) {
            if (Objects.equals(user.getId(), userId))
                return user;
        }
        return null;
    }

    public Teacher getTeacher(ArrayList<Teacher> teachers, Integer userId) {
        for (Teacher teacher : teachers) {
            if (Objects.equals(teacher.getId(), userId))
                return teacher;
        }
        return null;
    }

    public Course getCourse(ArrayList<Course> courses, Integer courseId) {
        for (Course course : courses) {
            if (course.getCourseID().equals(courseId))
                return course;
        }
        return null;
    }
}
