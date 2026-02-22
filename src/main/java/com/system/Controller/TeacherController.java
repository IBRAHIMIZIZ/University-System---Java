package com.system.Controller;

import com.system.Model.DTO.TeacherReq.TeacherStudentsDataReq;
import com.system.Model.DTO.TeacherRes.CourseRes2;
import com.system.Model.DTO.TeacherRes.StudentRes;
import com.system.Model.Dao.TeacherDao;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Teacher;
import com.system.Utiltes.DisplayData.TeacherData;
import com.system.Utiltes.InputFunction;

import java.util.ArrayList;


public class TeacherController {
    private static final TeacherDao TEACHER_DAO = new TeacherDao();

    public void updateMark(Integer userId, Integer courseId, Double mark) {
        TEACHER_DAO.updateMark(userId, courseId, mark);
    }
    public Teacher getTeacher(Teacher teacher) {
        return TEACHER_DAO.getTeacher(teacher);
    }
    public ArrayList<StudentRes> getTeacherCourse(Teacher teacher) {
        ArrayList<TeacherStudentsDataReq> req = TEACHER_DAO.getStudentsCoursesData(teacher);
        return TEACHER_DAO.fetchTeacherData(teacher,req);
    }
    public ArrayList<CourseRes2> getStudentInCourse(Teacher teacher) {
        ArrayList<Course> courseList = TEACHER_DAO.getTeacherCourses(teacher);
        ArrayList<TeacherStudentsDataReq> studentsData = TEACHER_DAO.getStudentsCoursesData(teacher);
        ArrayList<StudentRes> list = TEACHER_DAO.fetchTeacherData(teacher, studentsData);
        ArrayList<CourseRes2> courseRes2 = new ArrayList<>();
        TeacherData.displayTeacherCourses(courseList);
        System.out.println("enter course id :");
        Integer courseId = (int) InputFunction.inputChecker("the input must be number ");
        courseRes2= TEACHER_DAO.getStudentsInCourseByCourseId(list, courseId);
        TeacherData.displayStudentsInCourse(courseRes2);
        System.out.println("enter student id to update the mark  : ");
        Integer studentId = (int) InputFunction.inputChecker("the input must be number ");
        System.out.println("enter mark : ");
        Double mark = InputFunction.inputChecker("the input must be number ");
        updateMark(studentId, courseId, mark);
        return courseRes2;
    }
    public ArrayList<TeacherStudentsDataReq> getTeacherStudents(Teacher teacher) {
        teacher.setCourseList(TEACHER_DAO.getTeacherCourses(teacher));
        return TEACHER_DAO.getStudentsCoursesData(teacher);
    }
}
