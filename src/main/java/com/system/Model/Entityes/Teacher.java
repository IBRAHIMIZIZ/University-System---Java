package com.system.Model.Entityes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Hashtable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Teacher extends User {

    private String major;

    ArrayList<Course> courseList;

    public Teacher(Integer id, String name, String email, String birthday) {
    this.setId(id);
    this.setName(name);
    this.setEmail(email);
    this.setBirthday(birthday);
    }

}
