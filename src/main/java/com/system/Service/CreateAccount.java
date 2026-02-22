package com.system.Service;

import com.system.Mapper.UserToStudent;
import com.system.Mapper.UserToTeacher;
import com.system.Controller.UserController;
import com.system.Model.Entityes.Password;
import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.Teacher;
import com.system.Model.Entityes.User;
import com.system.Utiltes.Common;
import com.system.Utiltes.InputFunction;

import java.util.Scanner;

public class CreateAccount {
    static Scanner input = new Scanner(System.in);
    User newUser = new User();
    Password password = new Password();
    UserController userController = new UserController();
    UserToTeacher userToTeacher = new UserToTeacher();

    public void createAccount() {
        System.out.println("Enter your full name : ");
        newUser.setName(input.nextLine());
        setEmail();
        System.out.println("Enter your password : ");
        password.setPassword(Common.HashPassword(input.next()));
        newUser.setPassword(password);
        newUser.setRole(setRole());
        System.out.println("enter your birthday : ");
        newUser.setBirthday(InputFunction.dateInput());
        newUser = userController.saveUser(newUser);
        if (newUser.getRole().equals("student")) {
            System.out.println("Enter your major : ");
            Student s = UserToStudent.userToStudent(newUser);
            s.setMajor(InputFunction.inputString(""));
            userController.saveStudent(s);
        } else {
            Teacher t = userToTeacher.UserToTeacher(newUser);
            System.out.println("enter ur major : ");
            t.setMajor(input.next());
            userController.saveTeacher(t.getId(), t.getMajor());
        }
        System.out.println("account has been created successfully");
    }

    public void setEmail() {
        boolean flag = true;
        while (flag) {
            System.out.println("Enter your email address : ");
            String email = input.next();
            if (Common.isExist(email) == 0) {
                newUser.setEmail(email);
                flag = false;
            } else
                System.out.println("Email already taken !!!");
        }

    }

    public String setRole() {
        System.out.println("are u student or Teacher ? 1 for student 0 for teacher   ");
        int answer = InputFunction.yesOrNoInput();
        if (answer == 1) {
            return "student";
        } else {
            return "teacher";
        }
    }


}
