/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import java.sql.*;


/**
 *
 * @author User
 */
public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3307/athlete_monitoring";
    private static final String USER = "root";
    private static final String PASSWORD = "123456"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println(" JDBC Driver not found! Add mysql-connector-j.jar to Libraries.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(" Database Connection Failed!");
            e.printStackTrace(); 
        }
        return conn;
    }
}
