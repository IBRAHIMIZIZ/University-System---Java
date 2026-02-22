package com.system.Service.UsersServices;

import com.system.Controller.DataBaseConnection;
import com.system.Model.Entityes.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Students {

    public static ArrayList<Student> getAllStudentsWithCourses() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection db = new DataBaseConnection();
        ArrayList<Student> students = new ArrayList<>();
        try {
            connection = db.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM users WHERE role = 'student'");
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email")
                );
                students.add(student);
            }
            String studentDetailsQuery = "SELECT * FROM students WHERE id = ?";
            preparedStatement = connection.prepareStatement(studentDetailsQuery);

            for (Student student : students) {
                preparedStatement.setInt(1, student.getId());
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    student.setMajor(resultSet.getString("major"));
                    student.setJpa(resultSet.getDouble("JPA"));
                    student.setSemester(resultSet.getInt("Semester"));
                    student.setBirthday(resultSet.getString("birthday"));
                }
            }

        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return students;
    }

}
