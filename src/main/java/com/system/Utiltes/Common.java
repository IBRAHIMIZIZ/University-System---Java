package com.system.Utiltes;

import java.security.MessageDigest;
import com.system.Controller.DataBaseConnection;
import com.system.Model.Entityes.Course;
import com.system.Repository.UserRepository;

import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Objects;

public class Common {

    public static int isExist(String email) {
        Connection connection;
        PreparedStatement preparedStatement;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        ResultSet resultSet;
        int isExist = 0;
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(UserRepository.checkEmail);
            preparedStatement.setString(1, email);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                isExist = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isExist;
    }
    public static int isExist(Integer id) {
        Connection connection;
        PreparedStatement preparedStatement;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        ResultSet resultSet;
        int isExist = 0;
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(UserRepository.isExist);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                isExist = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isExist;
    }

    public static Integer getUserId(String email) {
        Connection connection;
        PreparedStatement preparedStatement;
        DataBaseConnection dataBaseConnection = new DataBaseConnection();
        ResultSet resultSet;
        Integer id = 0;
        try {
            connection = dataBaseConnection.getDatabaseConnection();
            preparedStatement = connection.prepareStatement(UserRepository.getUserId);
            preparedStatement.setString(1, email);
            resultSet = preparedStatement.executeQuery();
            resultSet.next();
            id = resultSet.getInt(1);


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return id;
    }

    public static Course selectCourse(ArrayList<Course> courses, Integer id) {
        Course course = null;
        for (int i = 0; i < courses.size(); i++) {
            if (Objects.equals(courses.get(i).getCourseID(), id)) {
                course = new Course(courses.get(i));
                break;
            }
        }
        return course;
    }
    public static String HashPassword(String password) {
        String hashedPassword = "";
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hashBytes = digest.digest(password.getBytes());

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            hashedPassword = hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }

        return hashedPassword;
    }
    public static void main(String[] args) {
        System.out.println(HashPassword("iiiradwan2004"));

    }
}
