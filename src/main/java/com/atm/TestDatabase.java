package com.atm;

import com.atm.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class TestDatabase {
    public static void main(String[] args) {
        System.out.println("=== Testing MySQL Database Connection ===");
        
        try {
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            Connection conn = dbConnection.getConnection();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ Database connection successful!");
                System.out.println("Database URL: " + conn.getMetaData().getURL());
                System.out.println("Database Product: " + conn.getMetaData().getDatabaseProductName());
                System.out.println("Database Version: " + conn.getMetaData().getDatabaseProductVersion());
                
                conn.close();
                System.out.println("✅ Connection closed successfully!");
            } else {
                System.out.println("❌ Database connection failed!");
            }
            
        } catch (SQLException e) {
            System.out.println("❌ Database connection error: " + e.getMessage());
            System.out.println("\nTroubleshooting:");
            System.out.println("1. Make sure MySQL server is running");
            System.out.println("2. Check the password in DatabaseConnection.java");
            System.out.println("3. Run setup_mysql.bat to create the database");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            System.out.println("MySQL JDBC driver not found. Run: mvn clean compile");
        }
    }
}
