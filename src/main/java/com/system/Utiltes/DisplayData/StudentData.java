package com.system.Utiltes.DisplayData;

import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Student;

public class StudentData {
    public static void displayStudentData(Student student) {
        // Display basic information
        System.out.println("Your Name : " + student.getName());
        System.out.println("Your Email : " + student.getEmail());
        System.out.println("Your Major : " + student.getMajor());
        System.out.println("Your birthday : " + student.getBirthday());
        System.out.println("Your Semester : " + student.getSemester());
        System.out.println("Your GPA : " + student.getJpa());
        System.out.println("Your Courses : ");
        System.out.println("----------------------------------------------------");

        // Display course information with better formatting
        if (student.getCourses() != null && !student.getCourses().isEmpty()) {
            System.out.printf("%-20s %-15s %-20s\n", "Course Name", "Class Number", "Teacher Name");
            System.out.println("-------------------- --------------- ----------------");

            for (Course course : student.getCourses()) {
                System.out.printf("%-20s %-15s %-20s\n",
                        course.getCourseName(),
                        course.getClassNo(),
                        course.getTeacherName() // Ensure this method is called and correctly returns a value
                );
            }
        } else {
            System.out.println("No courses enrolled.");
        }
    }

    public static void displayStudentMarks(Student student) {
        // Print the header
        System.out.printf("%-30s %s\n", "Course Name", "Mark");
        System.out.println("------------------------------ ------");

        // Print each course and its corresponding mark
        for (String courseName : student.getMarks().keySet()) {
            System.out.printf("%-30s %.2f\n", courseName, student.getMarks().get(courseName));
        }
    }
}
