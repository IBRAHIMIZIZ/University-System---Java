package com.system.Utiltes.DisplayData;

import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.Teacher;
import com.system.Model.Entityes.User;

import java.util.ArrayList;

public class AdminData {
    public static void displayTeachers(ArrayList<Teacher> teachers) {
        // Define column widths and headers
        int[] COLUMN_WIDTHS = {5, 20, 15, 25, 20};
        String[] HEADERS = {"ID", "Name", "Birthday", "Email", "Specialization"};

        // Print headers and separator line
        for (int i = 0; i < HEADERS.length; i++) {
            System.out.printf("%-" + COLUMN_WIDTHS[i] + "s", HEADERS[i]);
            if (i < HEADERS.length - 1) {
                System.out.print("  "); // Space between columns
            }
        }
        System.out.println();
        for (int i = 0; i < COLUMN_WIDTHS.length; i++) {
            for (int j = 0; j < COLUMN_WIDTHS[i]; j++) {
                System.out.print("-");
            }
            if (i < COLUMN_WIDTHS.length - 1) {
                System.out.print("  "); // Space between columns
            }
        }
        System.out.println();

        // Print each teacher's data with exact spacing
        for (Teacher teacher : teachers) {
            System.out.printf("%-" + COLUMN_WIDTHS[0] + "d", teacher.getId());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[1] + "s", teacher.getName());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[2] + "s", teacher.getEmail());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[3] + "s",teacher.getBirthday());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[4] + "s", teacher.getMajor() != null ? teacher.getMajor() : "N/A");
            System.out.println();
        }

        System.out.println(); // Add a newline after printing the teachers
    }
    /////////////////////////////
    public static void displayUsers(ArrayList<User> users) {
        // Define column widths and headers
        int[] COLUMN_WIDTHS = {5, 20, 15, 25, 10};
        String[] HEADERS = {"ID", "Name", "Birthday", "Email", "Role"};

        // Print headers and separator line
        for (int i = 0; i < HEADERS.length; i++) {
            System.out.printf("%-" + COLUMN_WIDTHS[i] + "s", HEADERS[i]);
            if (i < HEADERS.length - 1) {
                System.out.print("  "); // Space between columns
            }
        }
        System.out.println();
        for (int i = 0; i < COLUMN_WIDTHS.length; i++) {
            for (int j = 0; j < COLUMN_WIDTHS[i]; j++) {
                System.out.print("-");
            }
            if (i < COLUMN_WIDTHS.length - 1) {
                System.out.print("  "); // Space between columns
            }
        }
        System.out.println();

        // Print each user's data with exact spacing
        for (User user : users) {
            System.out.printf("%-" + COLUMN_WIDTHS[0] + "d", user.getId());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[1] + "s", user.getName());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[2] + "s",user.getEmail() );
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[3] + "s", user.getBirthday());
            System.out.print("  "); // Space between columns
            System.out.printf("%-" + COLUMN_WIDTHS[4] + "s", user.getRole());
            System.out.println();
        }

        System.out.println(); // Add a newline after printing the users
    }

    public static void displayStudentData(ArrayList<Student> students) {
        // Define column widths
        int idWidth = 10;
        int nameWidth = 20;
        int emailWidth = 25;
        int birthdayWidth = 15;
        int majorWidth = 15;
        int jpaWidth = 10;
        int semesterWidth = 10;

        // Print table header
        System.out.printf("%-" + idWidth + "s %-" + nameWidth + "s %-" + emailWidth + "s %-" + birthdayWidth + "s %-" + majorWidth + "s %-" + jpaWidth + "s %-" + semesterWidth + "s\n",
                "ID", "Name", "Email", "Birthday", "Major", "JPA", "Semester");
        System.out.println("-".repeat(idWidth + nameWidth + emailWidth + birthdayWidth + majorWidth + jpaWidth + semesterWidth));

        // Print table rows
        for (Student student : students) {
            System.out.printf("%-" + idWidth + "d %-" + nameWidth + "s %-" + emailWidth + "s %-" + birthdayWidth + "s %-" + majorWidth + "s %-" + jpaWidth + ".2f %-" + semesterWidth + "d\n",
                    student.getId(),
                    student.getName(),
                    student.getEmail(),
                    student.getBirthday(),
                    student.getMajor(),
                    student.getJpa(),
                    student.getSemester());
        }
    }
}
