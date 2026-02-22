package com.system.Repository;

public class UserRepository {
    public static final String saveUser = "insert into users values(?,?,?,?,?)";
    public static final String savePassword = "insert into passwords values(?,?,?)";
    public static final String getUser = "select name, email from users where id = ?";
    public static final String getUserId = "select id from users where email = ?";//
    public static final String getLastUserId = "SELECT MAX(id) AS max_id FROM users";
    public static final String creatStudent = "insert into students values(?,?,?,?)";
    public static final String creatTeacher = "insert into teachers values(?,?)";
    public static final String checkEmail = "SELECT COUNT(*) FROM users WHERE email = ?";
    public static final String isExist = "SELECT COUNT(*) FROM users WHERE id = ?";
    public static final String getUserData = "SELECT * FROM users WHERE id = ?";
    public static final String getUserName = "select name from users where id = ?";
    public static final String getPassword = "select id , password from passwords where user_id  = ?";
}
