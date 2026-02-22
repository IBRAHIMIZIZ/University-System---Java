package com.system.Model.Dao;

import com.system.Controller.DataBaseConnection;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Student;
import com.system.Repository.CourseRepository;
import com.system.Repository.StudentRepository;

import java.sql.*;
import java.util.ArrayList;

public class CourseDao {
    public void createCourse(Course course) {
//         ONLY ADMIN CAN ACCESS THIS METHOD
        Connection connection = null; // object the connect the project with database
        PreparedStatement preparedStatement = null; // object that allow me to query the database with predefined statements
        ResultSet resultSet = null; // object that retrieve from the database
        DataBaseConnection dataBaseConnection = new DataBaseConnection(); // class that configure the database
        // it allows rollback used


//      We did not use those variable/objects in all code because we only need them in this function to save memory
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            String saveCourseSQL = CourseRepository.saveCourse;
            preparedStatement = connection.prepareStatement(saveCourseSQL, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, course.getCourseName());
            preparedStatement.setInt(2, course.getClassNo());
            preparedStatement.executeUpdate();
            resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                course.setCourseID(resultSet.getInt(1));
            }
            String addTeacherToCourseSQL = CourseRepository.addTeacherToCourse; // Assuming this is the SQL for adding teacher
            preparedStatement = connection.prepareStatement(addTeacherToCourseSQL);
            preparedStatement.setInt(1, course.getTeacherId());
            preparedStatement.setInt(2, course.getCourseID());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
    }

    public static void addStudentToCourse(Integer studentId, Course course) { // Add course to student
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            connection.setAutoCommit(false); // Start transaction

            // Add student to course
            preparedStatement = connection.prepareStatement(StudentRepository.addCourse);
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, course.getCourseID());
            preparedStatement.setString(3, course.getCourseName());
            preparedStatement.executeUpdate();

            // Update number of students in the course
            preparedStatement = connection.prepareStatement(CourseRepository.updateNumberOfST);
            preparedStatement.setInt(1, course.getCourseID());
            preparedStatement.executeUpdate();

            // Set initial mark for the student in the course
            preparedStatement = connection.prepareStatement(CourseRepository.setInitialMark);
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, course.getCourseID());
            preparedStatement.setString(3, course.getCourseName());
            preparedStatement.executeUpdate();

            connection.commit(); // Commit transaction
        } catch (SQLException e) {
            try {
                if (connection != null) {
                    connection.rollback(); // Rollback on error
                }
            } catch (SQLException ex) {
                System.err.println("Error during transaction rollback: " + ex.getMessage());
            }
            System.err.println("Error adding student to course: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, preparedStatement);
        }
    }

    public static ArrayList<Course> getStudentCourses(Student student) {
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Integer> courseIds = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection databaseConnection = new DataBaseConnection();

        try {
            connection = databaseConnection.getDatabaseConnection();
            // Query to get the course IDs for the student
            preparedStatement = connection.prepareStatement("SELECT course_id FROM student_courses WHERE user_id = ?");
            preparedStatement.setInt(1, student.getId());
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                courseIds.add(resultSet.getInt("course_id"));
            }
            preparedStatement = connection.prepareStatement("SELECT * FROM courses WHERE course_id = ?");
            for (int courseId : courseIds) {
                preparedStatement.setInt(1, courseId);
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    courses.add(new Course(
                            resultSet.getString("course_name"), // courseName
                            resultSet.getInt("course_id"),      // courseID
                            resultSet.getInt("no_students"),    // numberOfStudents
                            resultSet.getInt("class_no"),       // classNo
                            resultSet.getBoolean("is_available") // isAvailable
                    ));
                }
            }
            fetchCourseData(getCoursesTeachersName(courses), courses);
        } catch (SQLException e) {
            System.err.println("Error retrieving student courses: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }

        student.setCourses(courses);
        return courses;
    }

    public static ArrayList<String> getCoursesTeachersName(ArrayList<Course> courses) {
        ArrayList<String> teacherNames = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection databaseConnection = new DataBaseConnection();

        try {
            connection = databaseConnection.getDatabaseConnection();

            for (Course course : courses) {
                String getTeacherIdQuery = "SELECT teacher_id FROM teacher_course WHERE course_id = ?";
                preparedStatement = connection.prepareStatement(getTeacherIdQuery);
                preparedStatement.setInt(1, course.getCourseID());
                resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    Integer teacherId = resultSet.getInt("teacher_id");
                    course.setTeacherId(teacherId);

                    String getTeacherNameQuery = "SELECT name FROM users WHERE id = ?";
                    preparedStatement = connection.prepareStatement(getTeacherNameQuery);
                    preparedStatement.setInt(1, teacherId);
                    resultSet = preparedStatement.executeQuery();

                    if (resultSet.next()) {
                        teacherNames.add(resultSet.getString("name"));
                    } else {
                        teacherNames.add("Unknown");
                    }
                } else {
                    teacherNames.add("No teacher assigned");
                }
                resultSet.close(); // Close resultSet before reusing it
                preparedStatement.close(); // Close preparedStatement before reusing it
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving teacher names: " + e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }

        return teacherNames;
    }

    public static ArrayList<Course> fetchCourseData(ArrayList<String> names, ArrayList<Course> courseList) {
        if (names.size() == courseList.size()) {
            for (int i = 0; i < courseList.size(); i++) {
                courseList.get(i).setTeacherName(names.get(i));
            }
        } else {
            System.err.println("Mismatch between number of names and courses.");
        }
        return courseList;
    }

    public static ArrayList<Course> getAllCourse() {
        ArrayList<Course> courses = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();

        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(CourseRepository.getAllCourses);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                courses.add(new Course(
                        resultSet.getString("course_name"),
                        resultSet.getInt("course_id"),
                        resultSet.getInt("no_students"),
                        resultSet.getInt("class_no"),
                        resultSet.getBoolean("is_available")
                ));
            }
            resultSet.close(); // Close resultSet
            preparedStatement.close(); // Close preparedStatement

            ArrayList<String> teacherNames = getCoursesTeachersName(courses);
            return fetchCourseData(teacherNames, courses);

        } catch (SQLException e) {
            System.err.println("Error retrieving courses: " + e.getMessage());
            return new ArrayList<>(); // Return an empty list in case of error
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
    }

    public static boolean isAvailable(Course course) {
        boolean isAvailable = false;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(CourseRepository.isAvailable);
            preparedStatement.setInt(1, course.getCourseID());
            preparedStatement.setString(2, course.getCourseName());
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                isAvailable = resultSet.getBoolean("is_available");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            assert connection != null;
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return isAvailable;
    }

    public static boolean studentIsExist(Integer studentId, Course course) {
        boolean isExist = false;
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(CourseRepository.studentExist);
            preparedStatement.setInt(1, studentId);
            preparedStatement.setString(2, course.getCourseName());
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                isExist = true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return isExist;
    }
}