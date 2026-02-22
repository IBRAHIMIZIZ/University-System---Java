package com.system.Service.Menus.Menus;

import com.system.Controller.CourseController;
import com.system.Controller.StudentController;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Student;
import com.system.Utiltes.Common;
import com.system.Utiltes.DisplayData.DisplayCourses;
import com.system.Utiltes.DisplayData.StudentData;
import com.system.Utiltes.InputFunction;

import java.util.ArrayList;

public class StudentMenu {


    public void Menu(Student student) {
        StudentController studentController = new StudentController();
        CourseController courseController = new CourseController();
        int choice, courseId;
        do {
            System.out.println("Welcome " + student.getName());
            System.out.println("1.show my data ");
            System.out.println("2.show my marks ");
            System.out.println("3.add course ");
            System.out.println("4.show university courses ");
            System.out.println("0.To EXIST ");
            choice = (int) InputFunction.inputChecker("the input must be numbers");
            switch (choice) {
                case 1:
                    StudentData.displayStudentData(student);
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 2:
                    StudentData.displayStudentMarks(student);
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 3:
                    addCourse(student);
                    studentController.getStudent(student);
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 4:
                    DisplayCourses.displayCourses(courseController.getCourse());
                    InputFunction.inputString("enter anything to go back to the main menu");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

    }

    public void addCourse(Student student) {
        CourseController courseController = new CourseController();
        StudentController studentController = new StudentController();
        Course course;
        ArrayList<Course> courses = courseController.getCourse();
        DisplayCourses.displayCourses(courses);
        System.out.println("enter course id");
        Integer courseId = (int) InputFunction.inputChecker("the input must be numbers");
        course = Common.selectCourse(courses, courseId);
        if (course != null) {
            if (courseController.isAvailable(course))
                studentController.addCourse(student, course);
            else
                System.out.println("Course is not available");
        } else
            System.out.println("Course not found");
    }

}
