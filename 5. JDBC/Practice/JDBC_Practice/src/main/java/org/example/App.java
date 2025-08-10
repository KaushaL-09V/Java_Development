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
        try{
            Class.forName(LOAD_DRIVER);
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            Statement statement = connection.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE
            );
            ResultSet resultSet = statement.executeQuery("select * from students");

            resultSet.last();
            System.out.println(resultSet.getInt("id"));
            System.out.println(resultSet.getString("name"));
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}


