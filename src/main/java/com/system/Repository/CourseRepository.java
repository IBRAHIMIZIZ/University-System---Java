package com.system.Repository;

public class CourseRepository {
    public static final String saveCourse = " INSERT INTO courses (course_name, class_no) VALUES" +
            " (?,?)";
    public static final String addStudent = "insert into student_courses values (?,?,?)";
    public static final String addTeacherToCourse = "insert into teacher_course values(null,?,?)";
    public static final String deleteCourse = "delete from courses where course_id = ?";
    public static final String updateNumberOfST = "UPDATE courses SET no_students = no_students+1 WHERE course_id = ?";
    public static final String setInitialMark = "INSERT INTO `student_marks` (`id`, `user_id`, `course_id`, `course_name`, `mark`) VALUES" +
            " (NULL, ?, ?, ?, '0.00');";
    public static final String getClassNo = "SELECT class_no , no_students FROM courses WHERE course_id = ?";
    public static final String getAllCourses = "SELECT * FROM `courses`";
    public static final String isAvailable = "SELECT is_available FROM courses WHERE course_id = ? And course_name = ?";
    public static final String studentExist =  "SELECT 1 FROM student_courses WHERE user_id = ? AND course_name = ?" ;
}
