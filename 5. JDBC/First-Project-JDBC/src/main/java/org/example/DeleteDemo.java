package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;


public class DeleteDemo
{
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
            Statement statement = connection.createStatement();

            //Create and Execute the query
            String query = "delete from students where id = 40";
            int rowAffected = statement.executeUpdate(query);

            System.out.println("Row Affected: "+rowAffected);
            //Process the Result
            //Close the Driver
            connection.close();     //If in Finally Block then it need to make instance Variable

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
