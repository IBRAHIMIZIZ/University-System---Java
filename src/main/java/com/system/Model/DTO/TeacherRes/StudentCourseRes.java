package com.system.Model.DTO.TeacherRes;

import lombok.Data;

import java.util.Hashtable;
@Data
public class StudentCourseRes {
    private Integer StudentId ;

    private String StudentName ;

    private Hashtable<String,Integer> classNo ;

    private Hashtable<String,Double> Marks ;

    public Double getMark(String mark) {
        return Marks.get(mark);
    }
    // this one used to store data i hashtable

    @Override
    public String toString() {
        return "StudentCourseRes{" +
                "StudentId=" + StudentId +
                ", StudentName='" + StudentName + '\'' +
                ", classNo=" + classNo +
                ", Marks=" + Marks +
                '}';
    }
}
