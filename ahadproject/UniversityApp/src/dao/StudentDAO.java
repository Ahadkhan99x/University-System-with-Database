package dao;

import model.Student;
import model.UndergraduateStudent;
import util.DatabaseConnection;
import java.sql.*;

public class StudentDAO {

    // 1. ADD STUDENT (Create)
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (id, name, email, phone, program_level, gpa) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, student.getId());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getPhone());
            stmt.setString(5, student.getProgramLevel());
            stmt.setDouble(6, student.getGpa());
            
            stmt.executeUpdate();
            System.out.println("✅ Success! Student saved to database.");
            
        } catch (SQLException e) {
            System.out.println("❌ Error saving student: " + e.getMessage());
        }
    }

    // 2. VIEW ALL STUDENTS (Read)
    public void viewAllStudents() {
        String sql = "SELECT * FROM students";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- LIST OF STUDENTS ---");
            System.out.printf("%-10s %-20s %-10s\n", "ID", "NAME", "GPA");
            System.out.println("------------------------------------------");
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-10s %-20s %-10.2f\n", 
                    rs.getString("id"), 
                    rs.getString("name"), 
                    rs.getDouble("gpa"));
            }
            
            if (!found) System.out.println("No records found.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. DELETE STUDENT (Delete)
    public void deleteStudent(String id) {
        String sql = "DELETE FROM students WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, id);
            int rows = stmt.executeUpdate();
            
            if (rows > 0) {
                System.out.println("✅ Student deleted successfully.");
            } else {
                System.out.println("⚠️ Student ID not found.");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}