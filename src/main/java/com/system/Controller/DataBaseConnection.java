package com.system.Controller;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

public class DataBaseConnection {
    private Connection databaseConnection;
    String configFilePath = "C:\\Users\\ibrah\\Desktop\\Database\\Database\\src\\main\\resources\\config.properties";
    private String DB_URL;
    private String USER;
    private String PASSWORD;

    public DataBaseConnection() {
        setConfig();
    }

    private void setConfig() {
        try {
            Properties properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(configFilePath);
            properties.load(fileInputStream);
            this.DB_URL = properties.getProperty("db.url");
            this.USER = properties.getProperty("db.username");
            this.PASSWORD = properties.getProperty("db.password");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public Connection getDatabaseConnection() {
        try {
            databaseConnection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return databaseConnection;
    }

    public static void closeDatabaseConnection(Connection connection, ResultSet resultSet, PreparedStatement preparedStatement) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                System.err.println("Error closing ResultSet: " + e.getMessage());
            }
        }
        if (preparedStatement != null) {
            try {
                preparedStatement.close();
            } catch (SQLException e) {
                System.err.println("Error closing PreparedStatement: " + e.getMessage());
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing Connection: " + e.getMessage());
            }
        }
    }


    public static void closeDatabaseConnection(Connection connection, PreparedStatement preparedStatement) {
        if (preparedStatement != null) {
            try {
                preparedStatement.close();
            } catch (SQLException e) {
                System.err.println("Error closing PreparedStatement: " + e.getMessage());
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing Connection: " + e.getMessage());
            }
        }
    }

}



