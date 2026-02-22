package com.system.Model.Dao;

import com.system.Controller.DataBaseConnection;
import com.system.Model.DTO.TeacherReq.TeacherStudentsDataReq;
import com.system.Model.DTO.TeacherRes.CourseRes;
import com.system.Model.DTO.TeacherRes.CourseRes2;
import com.system.Model.DTO.TeacherRes.StudentRes;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Teacher;
import com.system.Repository.TeacherRepository;
import com.system.Utiltes.DisplayData.TeacherData;
import com.system.Utiltes.InputFunction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class TeacherDao {
    public void updateMark(Integer userId, Integer courseId, Double mark) { // update or insert mark for student
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(TeacherRepository.insertMark);
            preparedStatement.setDouble(1, mark);
            preparedStatement.setInt(2, userId);
            preparedStatement.setInt(3, courseId);
            preparedStatement.executeUpdate();
            System.out.println("Mark has been updated");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, preparedStatement);
        }
    }

    public Teacher getTeacher(Teacher teacher) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("select  Specialization from teachers where id = ? ");
            preparedStatement.setInt(1, teacher.getId());
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                teacher.setMajor(resultSet.getString("Specialization"));
                teacher.setCourseList(getTeacherCourses(teacher));
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return teacher;
    }

    public ArrayList<Course> getTeacherCourses(Teacher teacher) {
        ArrayList<Course> courses = CourseDao.getAllCourse();
        for (int i = 0; i < courses.size(); i++) {
            if (!Objects.equals(courses.get(i).getTeacherId(), teacher.getId()))
                courses.remove(i);
        }
        teacher.setCourseList(courses);
        return courses;
    }

    public ArrayList<TeacherStudentsDataReq> getStudentsCoursesData(Teacher teacher) {
        ArrayList<TeacherStudentsDataReq> studentsData = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement("SELECT user_id, course_id, course_name," +
                    " mark FROM student_marks WHERE course_id = ? ");

            for (Course course : teacher.getCourseList()) {
                preparedStatement.setInt(1, course.getCourseID());
                resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    studentsData.add(new TeacherStudentsDataReq(resultSet.getInt("user_id"),
                            resultSet.getInt("course_id"),
                            resultSet.getString("course_name"),
                            resultSet.getDouble("mark")
                    ));
                }
            }
            preparedStatement = connection.prepareStatement("SELECT class_no FROM courses WHERE course_id = ?");
            for (Course course : teacher.getCourseList()) {
                preparedStatement.setInt(1, course.getCourseID());
                resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    course.setClassNo(resultSet.getInt("class_no"));
                }
            }
            preparedStatement = connection.prepareStatement("SELECT name FROM users WHERE id = ?");
            for (int i = 0; i < studentsData.size(); i++) {
                preparedStatement.setInt(1, studentsData.get(i).getStudentId());
                resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    studentsData.get(i).setStudentName(resultSet.getString("name"));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            DataBaseConnection.closeDatabaseConnection(connection, resultSet, preparedStatement);
        }
        return UserDao.getUser(studentsData);
    }


    public ArrayList<StudentRes> fetchTeacherData(Teacher teacher, ArrayList<TeacherStudentsDataReq> data) {
        ArrayList<Course> courseList = teacher.getCourseList();
        ArrayList<StudentRes> studentResList = new ArrayList<>();
        Map<Integer, StudentRes> studentResMap = new HashMap<>();
        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < courseList.size(); j++) {
                if (Objects.equals(courseList.get(j).getCourseID(), data.get(i).getCourseId())) {
                    int studentId = data.get(i).getStudentId();
                    StudentRes sr;
                    if (studentResMap.containsKey(studentId)) {
                        sr = studentResMap.get(studentId);
                    } else {
                        sr = new StudentRes();
                        sr.setId(studentId);
                        sr.setName(data.get(i).getStudentName());
                        studentResList.add(sr);
                        studentResMap.put(studentId, sr);
                    }
                    sr.addMark(data.get(i).getCourseName(), data.get(i).getMark());
                    sr.addCourse(new CourseRes(
                            data.get(i).getCourseId(),
                            data.get(i).getCourseName(),
                            courseList.get(j).getClassNo()
                    ));
                }
            }
        }
        return studentResList;
    }

    public ArrayList<CourseRes2> getStudentsInCourseByCourseId(ArrayList<StudentRes> data, Integer courseId) {
        ArrayList<CourseRes2> studentResList = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            for (int j = 0; j < data.get(i).getCourses().size(); j++) {
                if (Objects.equals(data.get(i).getCourses().get(j).getCourseId(), courseId)) {
                    String courseName = data.get(i).getCourses().get(j).getCourseName();
                    CourseRes2 cr = new CourseRes2(
                            data.get(i).getId(),
                            data.get(i).getName(),
                            data.get(i).getMark(courseName)
                    );
                    studentResList.add(cr);
                }
            }
        }

        return studentResList;
    }
    public void displayData(Teacher teacher) {
        ArrayList<Course> courseList = getTeacherCourses(teacher);
        ArrayList<TeacherStudentsDataReq> studentsData = getStudentsCoursesData(teacher);
        ArrayList<StudentRes> list = fetchTeacherData(teacher, studentsData);
        TeacherData.displayTeacherCourses(courseList);
        System.out.println("enter course id :");
        Integer courseId = (int) InputFunction.inputChecker("the input must be number ");
        TeacherData.displayStudentsInCourse(getStudentsInCourseByCourseId(list, courseId));
        System.out.println("enter student id to update the mark  : ");
        Integer studentId = (int) InputFunction.inputChecker("the input must be number ");
        System.out.println("enter mark : ");
        Double mark = InputFunction.inputChecker("the input must be number ");
        updateMark(studentId, courseId, mark);
    }
}
