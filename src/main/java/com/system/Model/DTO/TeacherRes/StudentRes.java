package com.system.Model.DTO.TeacherRes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Hashtable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRes {
    private Integer id;

    private String name;

    private Hashtable<String, Double> marks = new Hashtable<>();

    private ArrayList<CourseRes> courses=new ArrayList<>();

    public Double getMark(String mark) {
        return marks.get(mark);
    }
    public void addMark(String courseName , Double score) {
        marks.put(courseName, score);
    }
    public void addCourse(CourseRes course) {
        courses.add(course);
    }


}
