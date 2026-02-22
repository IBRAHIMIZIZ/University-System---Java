package com.system.Utiltes.DisplayData;

import com.system.Model.DTO.TeacherReq.TeacherStudentsDataReq;
import com.system.Model.DTO.TeacherRes.CourseRes2;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Teacher;

import java.util.ArrayList;

public class TeacherData {
    public static void displayTeacherData(Teacher teacher) {
        System.out.println("Your Name : " + teacher.getName());
        System.out.println("Your Email : " + teacher.getEmail());
        System.out.println("Your birthday : " + teacher.getBirthday());
        System.out.println("Your Major : " + teacher.getMajor());
        displayTeacherCourses(teacher.getCourseList());
    }
    public static void displayStudentCourseData(ArrayList<TeacherStudentsDataReq> studentCourseData) {
        // Define the column headers
        String headerFormat = "%-12s%-12s%-20s%-20s%-10s%n";
        String separatorFormat = "%-12s%-12s%-20s%-20s%-10s%n";
        String dataFormat = "%-12d%-12d%-20s%-20s%-10.2f%n";

        // Print headers with exact spacing
        System.out.printf(headerFormat, "Student ID", "Course ID", "Course Name", "Student Name", "Mark");
        System.out.printf(separatorFormat, "-----------", "---------", "-------------------", "-------------------", "-----");

        // Print each student's course data with exact spacing
        for (TeacherStudentsDataReq data : studentCourseData) {
            // Print Student ID, Course ID, Course Name, Student Name, and Mark
            System.out.printf(dataFormat,
                    data.getStudentId(),
                    data.getCourseId(),
                    data.getCourseName(),
                    data.getStudentName(),
                    data.getMark());
        }
    }
    public static void displayStudentsInCourse(ArrayList<CourseRes2> studentResList) {
        // Define the column headers with space for padding between columns
        String headerFormat = "%-15s %-25s %-10s%n";
        String separatorFormat = "%-15s %-25s %-10s%n";
        String dataFormat = "%-15d %-25s %-10.2f%n";

        // Print headers with exact spacing
        System.out.printf(headerFormat, "Student ID", "Student Name", "Mark");
        System.out.printf(separatorFormat, "---------------", "-------------------------", "----------");

        // Print each student's data with exact spacing
        for (CourseRes2 student : studentResList) {
            // Print student ID, name, and mark
            System.out.printf(dataFormat, student.getStudentId(), student.getStudentName(), student.getMark());
        }
    }
    public static void displayTeacherCourses(ArrayList<Course> courses) {
        printHeaders();
        printSeparatorLine();
        int[] COLUMN_WIDTHS = {10, 20, 20, 15};
        String[] HEADERS = {"Course ID", "Course Name", "Number of Students", "Class Number"};

        // Print course data with exact spacing
        for (Course course : courses) {
            System.out.printf("%-" + COLUMN_WIDTHS[0] + "d", course.getCourseID());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[1] + "s", course.getCourseName());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[2] + "d", course.getNumberOfStudents());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[3] + "d", course.getClassNo());
            System.out.println();
        }

        System.out.println(); // Add a newline after printing the courses
    }

    private static void printHeaders() {
        int[] COLUMN_WIDTHS = {10, 20, 20, 15};
        String[] HEADERS = {"Course ID", "Course Name", "Number of Students", "Class Number"};
        // Print headers with exact spacing
        for (int i = 0; i < HEADERS.length; i++) {
            System.out.printf("%-" + COLUMN_WIDTHS[i] + "s", HEADERS[i]);
            if (i < HEADERS.length - 1) {
                System.out.print("  "); // Space between columns
            }
        }
        System.out.println();
    }

    private static void printSeparatorLine() {
        int[] COLUMN_WIDTHS = {10, 20, 20, 15};
        String[] HEADERS = {"Course ID", "Course Name", "Number of Students", "Class Number"};
        // Print separator line
        for (int width : COLUMN_WIDTHS) {
            for (int j = 0; j < width; j++) {
                System.out.print("-");
            }
            System.out.print("  "); // Space between columns
        }
        System.out.println();
    }
}
