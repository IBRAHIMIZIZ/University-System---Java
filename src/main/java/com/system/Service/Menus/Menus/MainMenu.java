package com.system.Service.Menus.Menus;

import com.system.Controller.StudentController;
import com.system.Controller.UserController;
import com.system.Model.Entityes.Admin;
import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.Teacher;
import com.system.Model.Entityes.User;
import com.system.Service.CreateAccount;
import com.system.Service.Login;
import com.system.Utiltes.Common;
import com.system.Utiltes.InputFunction;


public class MainMenu {
    Login login = new Login();
    StudentMenu studentMenu = new StudentMenu();
    TeacherMenu teacherMenu = new TeacherMenu();
    StudentController studentController = new StudentController();
    UserController userController = new UserController();

    public void mainMenu() {

        int choice = 1;
        while (choice != 0) {
            User currentUser = login.loginUser();
            switch (currentUser.getRole()) {
                case "student":
                    Student student = (Student) login.fetchData(currentUser);
                    studentMenu.Menu(studentController.getStudent(student));
                    break;
                case "teacher":
                    Teacher teacher = (Teacher) login.fetchData(currentUser);
                    teacherMenu.teacherMenu(teacher);
                    break;
                case "admin":
                    Admin admin = (Admin) login.fetchData(currentUser);
                    AdminMenu adminMenu = new AdminMenu();
                    adminMenu.Menu(admin);
                    break;
                case "Not Found":
                    System.out.println("you dont have an account do u want to create account ?");
                    int answer = InputFunction.yesOrNoInput();
                    if (answer == 1) {
                        new CreateAccount().createAccount();
                    }
                    break;
                case "Wrong Password":
                    System.out.println("wrong password or email !!!!");
                    System.out.println("enter your birthday to forgot your password : ");
                    String birthday = InputFunction.dateInput();
                    if (userController.checkBirthday(currentUser.getId(), birthday)) {
                        System.out.println("enter your new  password : ");
                        String newPassword = Common.HashPassword(InputFunction.inputString(""));
                        userController.forgotPassword(currentUser.getId(), newPassword);
                    } else {
                        System.out.println("wrong info  !!!!");
                    }
                    break;
                default:
            }
            System.out.println("do u want to login ? ");
            choice = InputFunction.yesOrNoInput();
        }

    }
}
