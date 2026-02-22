package com.system.Model.Entityes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {

    private Integer id;

    private String name;

    private String email;

    private String birthday;

    private String role;

    private Password password;
//     why we have the string role if we don't use it
    public User(Integer id, String name, String email,String birthday , String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthday = birthday;
        this.role = "student";
    }

    public User(String name, Integer id, String email,String birthday , String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.birthday = birthday;
        this.role =role;
    }

    public User(User user) {
        this.id = user.getId();
        this.name = user.getName();
        this.email = user.getEmail();
        this.role = user.getRole();
        this.birthday = user.getBirthday();
        this.password = user.getPassword();
    }

}
