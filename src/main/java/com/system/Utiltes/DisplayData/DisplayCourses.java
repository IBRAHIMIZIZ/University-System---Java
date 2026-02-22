package com.system.Utiltes.DisplayData;

import com.system.Model.Entityes.Course;

import java.util.ArrayList;

public class DisplayCourses {
    public static void displayCourses(ArrayList<Course> courses) {
        // Define column headers and their exact widths
        String[] headers = {"Course ID", "Course Name", "Class Number", "Status", "Teacher Name"};
        int[] columnWidths = {10, 20, 15, 15, 20};

        // Print headers with exact spacing
        for (int i = 0; i < headers.length; i++) {
            System.out.printf("%-" + columnWidths[i] + "s", headers[i]);
            if (i < headers.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        // Print separator line
        for (int width : columnWidths) {
            for (int j = 0; j < width; j++) {
                System.out.print("-");
            }
            System.out.print(" | ");
        }
        System.out.println();

        // Print course data with exact spacing
        for (Course course : courses) {
            System.out.printf("%-" + columnWidths[0] + "s", course.getCourseID());
            System.out.print(" | ");
            System.out.printf("%-" + columnWidths[1] + "s", course.getCourseName());
            System.out.print(" | ");
            System.out.printf("%-" + columnWidths[2] + "s", course.getClassNo());
            System.out.print(" | ");
            String status = course.getIsAvailable() ? "Available" : "Not Available";
            System.out.printf("%-" + columnWidths[3] + "s", status);
            System.out.print(" | ");
            System.out.printf("%-" + columnWidths[4] + "s", course.getTeacherName());
            System.out.println();
        }
    }
}
