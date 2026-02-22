package com.system.Repository;

public class TeacherRepository {
    public static final String insertMark = "update student_marks set mark = ?" +
            " where user_id = ? and course_id = ?";
    public static final String getTeacherCoursesIds = "select course_id from teacher_course where teacher_id = ?";
    public static final String getCourseData = "select course_name , class_no from courses where course_id  = ?";
    public static final String getStudentsInCourse = "select user_id from student_courses where course_id = ?";
    public static final String getNames = "select name from users where id = ?";
    public static final String getMarks = "select mark from student_marks where user_id = ? and course_id = ? ";
}