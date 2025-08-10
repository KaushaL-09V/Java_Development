package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;


public class PreparedStatementDemo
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

//            String query = "delete from students where id = ?";
//            //Create Statement
//            PreparedStatement preparedStatement = connection.prepareStatement(query);

//            //Create and Execute the query
//            preparedStatement.setInt(1,4);
//            //Process the Result
//            int rowImpacted = preparedStatement.executeUpdate();
//            System.out.println("rowImpacted : "+rowImpacted);


            String insertQuery = "insert into students (id,name,age) values (?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);

            preparedStatement.setInt(1,187);
            preparedStatement.setString(2,"Zeel");
            preparedStatement.setInt(3,9);

            int update = preparedStatement.executeUpdate();
            System.out.println("RowAffected: "+update);

            //Close the Driver
            connection.close();     //If in Finally Block then it need to make instance Variable
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}


