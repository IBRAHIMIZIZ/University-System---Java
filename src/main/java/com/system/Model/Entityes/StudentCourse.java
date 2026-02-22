package com.system.Model.Entityes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentCourse {
    private Integer id;

    private Course course;

    private ArrayList<Student> student ;



}
