package com.ironlady.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/ironlady_db";
    private static final String USER = "root";          // your MySQL username
    private static final String PASSWORD = "root";      // your MySQL password

    public static Connection getConnection() {
        Connection con = null;
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("MySQL JDBC Driver Registered!");
            
            // Establish connection
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection Established Successfully!");
            
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("ERROR: Failed to establish connection!");
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("ERROR: Unexpected exception occurred!");
            e.printStackTrace();
        }
        return con;
    }
}