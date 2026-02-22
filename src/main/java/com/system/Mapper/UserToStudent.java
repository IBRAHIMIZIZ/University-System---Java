package com.system.Mapper;

import com.system.Model.Entityes.Student;
import com.system.Model.Entityes.User;

public class UserToStudent {

    public static Student userToStudent(User user) {
        Student student = new Student(); ;
        student.setId(user.getId());
        student.setName(user.getName());
        student.setEmail(user.getEmail());
        student.setBirthday(user.getBirthday());
        student.setPassword(user.getPassword());
        return student;
    }
}
