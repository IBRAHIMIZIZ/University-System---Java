package com.system.Model.Dao;

import com.system.Controller.DataBaseConnection;
import com.system.Model.Entityes.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class AdminDao {
    public static ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();
        try {
            connection = db.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM users WHERE role != 'admin'");
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                users.add(new User(resultSet.getString("name"),
                        resultSet.getInt("id"),
                        resultSet.getString("birthday"),
                        resultSet.getString("email"),
                        resultSet.getString("role")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return users;
    }

    public static ArrayList<Teacher> getAllTeachers() {
        ArrayList<Teacher> teachers = new ArrayList<>();
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();
        String query = "SELECT u.id, u.name, u.birthday, u.email, t.Specialization " +
                "FROM users u " +
                "LEFT JOIN teachers t ON u.id = t.id " +
                "WHERE u.role = 'teacher'";
        try {
            connection = db.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Teacher teacher = new Teacher(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("birthday"),
                        resultSet.getString("email")
                );
                teacher.setMajor(resultSet.getString("Specialization"));
                teachers.add(teacher);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }

        return teachers;
    }

    public static ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();

        try {
            connection = db.getDatabaseConnection();
            String query = "SELECT u.id, u.name, u.email, u.birthday, s.major, s.JPA, s.Semester " +
                    "FROM users u " +
                    "JOIN students s ON u.id = s.id " +
                    "WHERE u.role = 'student'";
            preparedStatement = connection.prepareStatement(query);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("email"),
                        resultSet.getString("birthday")
                );
                student.setMajor(resultSet.getString("major"));
                student.setJpa(resultSet.getDouble("JPA"));
                student.setSemester(resultSet.getInt("Semester"));
                students.add(student);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }

        return students;
    }

    public void deleteUser(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();
        Integer id = user.getId();
        String role = user.getRole();

        try {
            connection = db.getDatabaseConnection();
            connection.setAutoCommit(false); // Start transaction

            // Delete user-related data
            try (PreparedStatement deleteUserStmt = connection.prepareStatement("DELETE FROM users WHERE id = ?")) {
                deleteUserStmt.setInt(1, id);
                deleteUserStmt.executeUpdate();
            }
            try (PreparedStatement deletePasswordStmt = connection.prepareStatement("DELETE FROM passwords WHERE user_id = ?")) {
                deletePasswordStmt.setInt(1, id);
                deletePasswordStmt.executeUpdate();
            }

            // Role-specific delete operations
            if ("teacher".equals(role)) {
                try (PreparedStatement deleteTeacherCoursesStmt = connection.prepareStatement("DELETE FROM teacher_course WHERE teacher_id = ?")) {
                    deleteTeacherCoursesStmt.setInt(1, id);
                    deleteTeacherCoursesStmt.executeUpdate();
                }
                try (PreparedStatement deleteTeacherStmt = connection.prepareStatement("DELETE FROM teachers WHERE id = ?")) {
                    deleteTeacherStmt.setInt(1, id);
                    deleteTeacherStmt.executeUpdate();
                }
            } else if ("student".equals(role)) {
                try (PreparedStatement deleteStudentCoursesStmt = connection.prepareStatement("DELETE FROM student_courses WHERE user_id = ?")) {
                    deleteStudentCoursesStmt.setInt(1, id);
                    deleteStudentCoursesStmt.executeUpdate();
                }
                try (PreparedStatement deleteStudentStmt = connection.prepareStatement("DELETE FROM students WHERE id = ?")) {
                    deleteStudentStmt.setInt(1, id);
                    deleteStudentStmt.executeUpdate();
                }
                try (PreparedStatement deleteStudentMarksStmt = connection.prepareStatement("DELETE FROM student_marks WHERE user_id = ?")) {
                    deleteStudentMarksStmt.setInt(1, id);
                    deleteStudentMarksStmt.executeUpdate();
                }
            }

            // Commit transaction
            connection.commit();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            if (connection != null) {
                try {
                    connection.rollback(); // Rollback transaction on error
                } catch (SQLException rollbackEx) {
                    System.out.println("Rollback error: " + rollbackEx.getMessage());
                }
            }
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, null, null); // Close resources
        }
    }

    public Boolean checkCourse(Integer teacherId, Integer courseId) {
        Boolean result = false;
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();

        try {
            connection = db.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("SELECT COUNT(*) FROM teacher_course WHERE teacher_id = ? AND course_id = ?");
            preparedStatement.setInt(1, teacherId);
            preparedStatement.setInt(2, courseId);
            resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                result = resultSet.getInt(1) == 0;
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }

        return result;
    }


    public void addTeacherToCourse(Integer teacherId, Integer courseId) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();

        if (checkCourse(teacherId, courseId)) { // Check if the teacher is already associated with the course
            try {
                connection = db.getDatabaseConnection();
                preparedStatement = connection.prepareStatement("INSERT INTO teacher_course (teacher_id, course_id) VALUES (?, ?)");
                preparedStatement.setInt(1, teacherId);
                preparedStatement.setInt(2, courseId);
                preparedStatement.executeUpdate();
                System.out.println("Teacher added to course successfully.");
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                DataBaseConnection.closeDatabaseConnection(connection, preparedStatement);
            }
        } else {
            System.out.println("Teacher is already assigned to this course.");
        }
    }


    public Admin getAdmin(Admin admin) {
        Connection connection = null;
        ResultSet resultSet = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection db = new DataBaseConnection();
        try {
            connection = db.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("SELECT * FROM admin WHERE Admin_id = ?");
            preparedStatement.setInt(1, admin.getId());
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                admin.setId(resultSet.getInt("Admin_id"));
                admin.setName(resultSet.getString("username"));
                admin.setPinCode(resultSet.getInt("pin_code"));
            } else {
                System.out.println("No admin found with the given ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return admin;
    }

}
