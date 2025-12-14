package dao;

import model.Faculty;
import model.Professor; 
import model.Lecturer;
import util.DatabaseConnection;
import java.sql.*;
import java.util.UUID;

public class FacultyDAO {

    // 1. ADD FACULTY (Hire)
    public void addFaculty(Faculty faculty) {
        String sql = "INSERT INTO faculty (id, name, email, phone, role, salary, dept_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Generate a random ID if one isn't set (or use the one from the object)
            String id = (faculty.getId() == null) ? UUID.randomUUID().toString().substring(0, 8) : faculty.getId();
            
            stmt.setString(1, id);
            stmt.setString(2, faculty.getName());
            stmt.setString(3, faculty.getEmail());
            stmt.setString(4, faculty.getPhone());
            stmt.setString(5, faculty.getRole()); // "Professor" or "Lecturer"
            stmt.setDouble(6, faculty.getSalary());
            stmt.setInt(7, 1); // Defaulting to Dept ID 1 (Computer Science) for now
            
            stmt.executeUpdate();
            System.out.println("✅ Success! Faculty member hired.");
            
        } catch (SQLException e) {
            System.out.println("❌ Error saving faculty: " + e.getMessage());
        }
    }

    // 2. VIEW ALL FACULTY
    public void viewAllFaculty() {
        String sql = "SELECT * FROM faculty";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- FACULTY DIRECTORY ---");
            System.out.printf("%-10s %-20s %-15s %-10s\n", "ID", "NAME", "ROLE", "SALARY");
            System.out.println("------------------------------------------------------------");
            
            while (rs.next()) {
                System.out.printf("%-10s %-20s %-15s %-10.2f\n", 
                    rs.getString("id"), 
                    rs.getString("name"), 
                    rs.getString("role"),
                    rs.getDouble("salary"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}