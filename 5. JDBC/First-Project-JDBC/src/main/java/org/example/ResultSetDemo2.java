package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetDemo2 {
    public static String LOAD_DRIVER = "com.mysql.cj.jdbc.Driver";
    public static String URL = "jdbc:mysql://localhost:3306/studentdb";

    public static String USERNAME = "root";
    public static String PASSWORD = "@Vadher01";

    public static void main( String[] args )
    {
        try {
            //Load the Driver
            Class.forName(LOAD_DRIVER);

            //Making the connection
            Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);

            //Create Statement
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE
            );

            //Create and Execute the query
            String query = "select * from students";
            ResultSet resultSet = statement.executeQuery(query);

            //Get Data Bases on id
            while (resultSet.next()){
                System.in.read();
                System.out.println(resultSet.getInt(1)+" "+resultSet.getString(2)+" "+resultSet.getString(3));
            }
            //Close the Driver
            connection.close();     //If in Finally Block then it need to make instance Variable

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
