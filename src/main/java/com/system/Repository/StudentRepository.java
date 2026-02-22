package com.system.Repository;

public class StudentRepository {
    public static final String getStudentCourse = "SELECT * FROM student_courses where user_id =?  ";
    public static final String getStudentInfo = "SELECT JPA , Semester , major FROM `students` WHERE `id` = ?" ;
    public static final String updateMark = "UPDATE student_marks SET mark = ? WHERE user_id = ? and course_id = ?";
    public static final String GetMarks = "SELECT course_name , mark FROM student_marks where user_id = ?";
    public static final String addCourse = "INSERT INTO `student_courses` (`user_id`, `course_id`, `course_name`) VALUES (?,?,?)";

}
