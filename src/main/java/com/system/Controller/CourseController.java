package com.system.Controller;

import com.system.Model.Dao.CourseDao;
import com.system.Model.Entityes.Course;

import java.util.ArrayList;

public class CourseController {
    private final CourseDao courseDao = new CourseDao();


    public void saveCourse(Course course) {
        courseDao.createCourse(course);
    }

    public ArrayList<Course> getCourse() {
        return courseDao.getAllCourse();
    }

    public boolean isAvailable(Course course) {
        return courseDao.isAvailable(course);
    }

    public Boolean isStudentExist(Integer studentId, Course course) {
        return this.courseDao.studentIsExist(studentId,course);
    }
}
