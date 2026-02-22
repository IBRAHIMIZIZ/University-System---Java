package com.system.Model.DTO.TeacherReq;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TeacherStudentsDataReq {
    private Integer StudentId;

    private Integer courseId;

    private String courseName;

    private String StudentName;

    private Double mark;

    public TeacherStudentsDataReq(Integer StudentId, Integer courseId, String courseName, Double mark) {
        this.StudentId = StudentId;
        this.courseId = courseId;
        this.courseName = courseName;
        this.mark = mark;

    }
}
