package org.example;

import java.sql.*;

public class ConnectionDetails {
    public static final String LOAD_DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/truckmgt";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "@Vadher01";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USERNAME,PASSWORD);
    }
}
