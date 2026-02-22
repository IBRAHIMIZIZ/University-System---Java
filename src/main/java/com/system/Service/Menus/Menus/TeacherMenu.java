package com.system.Service.Menus.Menus;

import com.system.Controller.TeacherController;
import com.system.Model.Entityes.Teacher;
import com.system.Utiltes.DisplayData.TeacherData;
import com.system.Utiltes.InputFunction;

public class TeacherMenu {
    public void teacherMenu(Teacher teacher) {
        int choice, courseId;
        TeacherController teacherController = new TeacherController();
        do {
            System.out.println("Welcome " + teacher.getName());
            System.out.println("1.show my data ");
            System.out.println("2.show student in course : ");
            System.out.println("3.show all courses : ");
            System.out.println("0.To EXIST ");
            choice = (int) InputFunction.inputChecker("the input must be numbers");
            switch (choice) {
                case 1:
                    teacherController.getTeacher(teacher);
                    TeacherData.displayTeacherData(teacher);
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 2:
                    teacherController.getStudentInCourse(teacher);
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 3:
                    TeacherData.displayStudentCourseData(teacherController.getTeacherStudents(teacher));
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

    }

}

