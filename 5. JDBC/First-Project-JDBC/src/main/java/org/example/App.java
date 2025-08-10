package org.example;

import java.sql.*;


public class App 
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
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);


            //Create Statement
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE
            );

            //Create and Execute the query
            String query = "select * from students";
            ResultSet resultSet = statement.executeQuery(query);

            //Process the Result
//            while(resultSet.next()){
//                int id = resultSet.getInt("id");
//                String name = resultSet.getString("name");
//                String age = resultSet.getString("age");
//                System.out.println("ID: "+id+" |Name: "+name+" |age: "+age);
//            }


            //For type SCROLLABLE and INSENSITIVE(I can go anywhere(Random access) and update (Not consider in result_set))
            resultSet.last();
            System.out.println("Fatching last row....");
            System.out.println("Id: "+resultSet.getInt("id"));
            System.out.println("Name: "+resultSet.getString("name"));

            resultSet.first();
            System.out.println("Fatching First row....");
            System.out.println("Id: "+resultSet.getInt("id"));
            System.out.println("Name: "+resultSet.getString("name"));

            resultSet.updateString("name","Kaushal");
            resultSet.updateRow();


            //Insert Rows
            resultSet.moveToInsertRow();
            resultSet.updateInt("id",21);
            resultSet.updateString("name","Yash");
            resultSet.updateInt("age",19);
            resultSet.insertRow();

            resultSet.last();
            System.out.println("Fetching last row....");
            System.out.println("Id: "+resultSet.getInt("id"));
            System.out.println("Name: "+resultSet.getString("name"));

            //Close the Driver
            connection.close();     //If in Finally Block then it need to make instance Variable

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

/*

Syntax:
Statement statement = connection.createStatement(int resultSetType, int resultSetConcurrency);

Parameters:
    -->resultSetType :– Defines the scrollability and sensitivity of the ResultSet.
        -->ResultSet.TYPE_FORWARD_ONLY :- Cursor can only move forward.
        -->ResultSet.TYPE_SCROLL_INSENSITIVE :- Cursor can move both forward and backward, but changes made to the database after the ResultSet is created are not visible.
        -->ResultSet.TYPE_SCROLL_SENSITIVE :- Cursor can move both forward and backward, and changes made to the database after the ResultSet is created are visible.
    -->resultSetConcurrency :– Defines whether the ResultSet can be updated.
        -->ResultSet.CONCUR_READ_ONLY :- The ResultSet cannot be updated.
        -->ResultSet.CONCUR_UPDATABLE :- The ResultSet can be updated, and these changes will be reflected in the database.
Example:
Statement statement = connection.createStatement(
    ResultSet.TYPE_SCROLL_INSENSITIVE,
    ResultSet.CONCUR_UPDATABLE
);


---------------------------------------------------------------------------------------------
|   SCROLLABLE: Allows moving the cursor in both directions.                                |
|   CONCUR_UPDATABLE: Enables database modifications through code.                          |
|   SENSITIVE: Reflects real-time database changes.                                         |
|   INSENSITIVE: Does not reflect database changes in the ResultSet after it is created.    |
---------------------------------------------------------------------------------------------




 */