package com.system.Controller;

import com.system.Model.Dao.CourseDao;
import com.system.Model.Dao.StudentDao;
import com.system.Model.Entityes.Course;
import com.system.Model.Entityes.Student;

public class StudentController {
    private StudentDao studentDao = new StudentDao();
    public Student getStudent(Student student) {
        return this.studentDao.fetchData(student);
    }

    public void addCourse(Student student, Course course) {
        CourseController courseController = new CourseController();
        if (course != null) {
            if (!courseController.isStudentExist(student.getId(), course)) {
                if (courseController.isAvailable(course)) {
                    CourseDao.addStudentToCourse(student.getId(), course);
                } else
                    System.out.println("this course is not available " + course.getCourseName());
            } else
                System.out.println("this course you are already registered " + course.getCourseName());
        } else
            System.out.println("the course dose not exist");
    }

}

