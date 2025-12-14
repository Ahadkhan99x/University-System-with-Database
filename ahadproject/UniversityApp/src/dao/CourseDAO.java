package dao;

import model.Course;
import model.RegularCourse; // We use RegularCourse as the default type
import util.DatabaseConnection;
import java.sql.*;

public class CourseDAO {

    // 1. ADD COURSE
    public void addCourse(Course course) {
        String sql = "INSERT INTO courses (code, title, credit_hours, capacity) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, course.getCode());
            stmt.setString(2, course.getTitle());
            stmt.setInt(3, course.getCreditHours());
            stmt.setInt(4, 30); // Default capacity of 30
            
            stmt.executeUpdate();
            System.out.println("✅ Success! Course added to database.");
            
        } catch (SQLException e) {
            System.out.println("❌ Error saving course: " + e.getMessage());
        }
    }

    // 2. VIEW ALL COURSES
    public void viewAllCourses() {
        String sql = "SELECT * FROM courses";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- COURSE CATALOG ---");
            System.out.printf("%-10s %-30s %-10s\n", "CODE", "TITLE", "CREDITS");
            System.out.println("--------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-10s %-30s %-10d\n", 
                    rs.getString("code"), 
                    rs.getString("title"), 
                    rs.getInt("credit_hours"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}