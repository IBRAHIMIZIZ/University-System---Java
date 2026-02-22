package com.system.Model.Entityes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Hashtable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student extends User {

    private Hashtable<String, Double> marks;

    private ArrayList<Course> courses;

    private double jpa;

    private Integer Semester;

    private String major;

    public Double calculateJpa() {
        if (!marks.isEmpty()) {
            for (Double mark : marks.values()) {
                this.jpa += mark;
            }
            return jpa / marks.size();
        } else
            return 0.0;
    }

    public Student(Integer id, String name, String email,String birthday) {
        this.setId(id);
        this.setName(name);
        this.setEmail(email);
        this.setBirthday(birthday);
    }

    public Student(Integer id, String name, String email, String role, String major, Integer semester) {
        this.setId(id);
        this.setName(name);
        this.setEmail(email);
        this.setRole(role);
        this.setMajor(major);
        this.setSemester(semester);
    }


    public Student(Integer id, String name, String email) {
        this.setId(id);
        this.setName(name);
        this.setEmail(email);
        this.setRole("student");
    }


}
