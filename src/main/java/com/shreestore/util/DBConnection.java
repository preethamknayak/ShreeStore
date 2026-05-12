package com.shreestore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/shree_store?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Preetham@2004"; // <-- change this

    public static Connection getConnection() {
        Connection connection = null;

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create Connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Database Connected Successfully");

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {
            System.out.println("❌ Database Connection Failed");
            e.printStackTrace();
        }

        return connection;
    }

    // Test Method (temporary)
    public static void main(String[] args) {
        Connection conn = getConnection();

        if (conn != null) {
            System.out.println("✅ Connection Test Successful");
        } else {
            System.out.println("❌ Connection Test Failed");
        }
    }
}