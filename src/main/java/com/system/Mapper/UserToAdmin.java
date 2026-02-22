package com.system.Mapper;

import com.system.Model.Entityes.Admin;
import com.system.Model.Entityes.User;

public class UserToAdmin {

    public static Admin createAdmin(User user) {
        Admin admin = new Admin();
        admin.setId(user.getId());
        admin.setName(user.getName());
        admin.setBirthday(user.getBirthday());
        admin.setEmail(user.getEmail());
        return admin;
    }


}
