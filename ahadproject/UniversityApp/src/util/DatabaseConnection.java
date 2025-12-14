package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Database Config
    private static final String URL = "jdbc:mysql://localhost:3306/university_db";
    private static final String USER = "root";       
    private static final String PASSWORD = "password"; 

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found!", e);
        }
    }

    // --- TEST METHOD (Required to run this file directly) ---
    public static void main(String[] args) {
        System.out.println("Testing connection...");
        try {
            Connection conn = getConnection();
            System.out.println("✅ SUCCESS! Connected to database.");
            conn.close();
        } catch (SQLException e) {
            System.out.println("❌ FAILED: " + e.getMessage());
            System.out.println("If Access Denied: Check if your MySQL password is empty \"\" or \"root\".");
        }
    }
}