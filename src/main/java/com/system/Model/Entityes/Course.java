package com.system.Model.Entityes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Course {
    private Integer courseID;

    private String courseName;

    private Integer teacherId;

    private Integer numberOfStudents;

    private Integer classNo;

    private Boolean isAvailable;

    private String teacherName;

    private ArrayList<Student> students;

    public Course(String courseName, Integer classNo) {
        this.courseName = courseName;
        this.classNo = classNo;
    }


    public Course(Course course) {
        this.courseID = course.getCourseID();
        this.courseName = course.getCourseName();
        this.teacherId = course.getTeacherId();
        this.numberOfStudents = course.getNumberOfStudents();
        this.classNo = course.getClassNo();
        this.isAvailable = course.getIsAvailable();
    }

    public Course(String courseName, Integer courseID, Integer numberOfStudents, Integer classNo, boolean isAvailable) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.numberOfStudents = numberOfStudents;
        this.classNo = classNo;
        this.isAvailable = true;
    }

    public void setStudents(Student student) {
        this.students.add(student);
    }


}
