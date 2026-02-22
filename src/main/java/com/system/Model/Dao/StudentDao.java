package com.system.Model.Dao;

import com.system.Controller.DataBaseConnection;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Student;
import com.system.Repository.CourseRepository;
import com.system.Repository.StudentRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Hashtable;

import static com.system.Model.Dao.CourseDao.fetchCourseData;
import static com.system.Model.Dao.CourseDao.getCoursesTeachersName;

public class StudentDao {
    public Student getStudent(Student student) {
        DataBaseConnection databaseConnection = new DataBaseConnection();

        try (Connection connection = databaseConnection.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(StudentRepository.getStudentInfo)) {

            preparedStatement.setInt(1, student.getId());  // Set the parameter before executing the query
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    student.setJpa(resultSet.getDouble("JPA"));
                    student.setMajor(resultSet.getString("major"));
                    student.setSemester(resultSet.getInt("Semester"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving student information: " + e.getMessage());
        }

        return student;
    }

    public Hashtable<String, Double> getMarks(Student student) {
        Hashtable<String, Double> marks = new Hashtable<>();
        DataBaseConnection databaseConnection = new DataBaseConnection();

        try (Connection connection = databaseConnection.getDatabaseConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(StudentRepository.GetMarks)) {

            preparedStatement.setInt(1, student.getId());  // Set the parameter before executing the query
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    marks.put(resultSet.getString("course_name"), resultSet.getDouble("mark"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving student marks: " + e.getMessage());
        }

        student.setMarks(marks);
        return marks;
    }

    public Student fetchData(Student student) {
        getStudent(student);
        getStudentCourses(student);
        getMarks(student);
        return student;
    }

    public static ArrayList<Course> getStudentCourses(Student student) {
        ArrayList<Course> courses = new ArrayList<>();
        DataBaseConnection databaseConnection = new DataBaseConnection();

        try (Connection connection = databaseConnection.getDatabaseConnection();
             PreparedStatement preparedStatement1 = connection.prepareStatement("SELECT course_id FROM student_courses WHERE user_id = ?")) {

            preparedStatement1.setInt(1, student.getId());  // Set the parameter before executing the query
            try (ResultSet resultSet1 = preparedStatement1.executeQuery()) {

                StringBuilder courseIds = new StringBuilder();
                while (resultSet1.next()) {
                    if (courseIds.length() > 0) courseIds.append(",");
                    courseIds.append(resultSet1.getInt("course_id"));
                }

                if (courseIds.length() > 0) {
                    try (PreparedStatement preparedStatement2 = connection.prepareStatement("SELECT * FROM courses WHERE course_id IN (" + courseIds.toString() + ")");
                         ResultSet resultSet2 = preparedStatement2.executeQuery()) {

                        while (resultSet2.next()) {
                            courses.add(new Course(
                                    resultSet2.getString("course_name"),
                                    resultSet2.getInt("course_id"),
                                    resultSet2.getInt("no_students"),
                                    resultSet2.getInt("class_no"),
                                    resultSet2.getBoolean("is_available")
                            ));
                        }
                    }
                }

                fetchCourseData(getCoursesTeachersName(courses), courses);
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving student courses: " + e.getMessage());
        }

        student.setCourses(courses);
        return courses;
    }


    public void getClassNo(Student student) { // Get class number and number of students
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection databaseConnection = new DataBaseConnection();
        int counter = 0;
        try {
            for (Course course : student.getCourses()) {
                connection = databaseConnection.getDatabaseConnection();
                preparedStatement = connection.prepareStatement(CourseRepository.getClassNo);
                preparedStatement.setInt(1, course.getCourseID());
                resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    course.setClassNo(resultSet.getInt("class_no"));
                    course.setNumberOfStudents(resultSet.getInt("no_students"));
                }
                counter++;
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving class number and student count: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }

    }

}
