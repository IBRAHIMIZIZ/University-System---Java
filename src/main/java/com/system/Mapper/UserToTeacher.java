package com.system.Mapper;

import com.system.Model.Entityes.Teacher;
import com.system.Model.Entityes.User;

public class UserToTeacher {


    public static Teacher UserToTeacher(User user) {
        Teacher teacher = new Teacher(); ;
        teacher.setId(user.getId());
        teacher.setName(user.getName());
        teacher.setEmail(user.getEmail());
        teacher.setPassword(user.getPassword());
        teacher.setRole(user.getRole());
        teacher.setBirthday(user.getBirthday());
        return teacher;
    }
}
