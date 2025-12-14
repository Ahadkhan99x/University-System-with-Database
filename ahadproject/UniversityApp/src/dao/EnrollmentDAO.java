package dao;

import util.DatabaseConnection;
import java.sql.*;

public class EnrollmentDAO {

    // 1. ENROLL STUDENT IN COURSE
    public void enroll(String studentId, String courseCode) {
        String sql = "INSERT INTO enrollment (student_id, course_code, enroll_date) VALUES (?, ?, CURRENT_DATE)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setString(2, courseCode);
            
            stmt.executeUpdate();
            System.out.println("✅ Success! Student " + studentId + " enrolled in " + courseCode);
            
        } catch (SQLException e) {
            System.out.println("❌ Enrollment failed (Check IDs): " + e.getMessage());
        }
    }

    // 2. DROP COURSE
    public void dropCourse(String studentId, String courseCode) {
        String sql = "DELETE FROM enrollment WHERE student_id = ? AND course_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setString(2, courseCode);
            int rows = stmt.executeUpdate();
            
            if (rows > 0) System.out.println("✅ Course dropped successfully.");
            else System.out.println("⚠️ Record not found.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. ASSIGN GRADE (For Grading Module)
    public void assignGrade(String studentId, String courseCode, String grade) {
        String sql = "UPDATE enrollment SET grade = ? WHERE student_id = ? AND course_code = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, grade);
            stmt.setString(2, studentId);
            stmt.setString(3, courseCode);
            int rows = stmt.executeUpdate();
            
            if (rows > 0) System.out.println("✅ Grade '" + grade + "' assigned successfully.");
            else System.out.println("⚠️ Enrollment record not found.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. VIEW STUDENT SCHEDULE
    public void viewStudentSchedule(String studentId) {
        String sql = "SELECT e.course_code, c.title, e.grade FROM enrollment e " +
                     "JOIN courses c ON e.course_code = c.code " +
                     "WHERE e.student_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            System.out.println("\n--- SCHEDULE FOR: " + studentId + " ---");
            System.out.printf("%-10s %-30s %-5s\n", "CODE", "TITLE", "GRADE");
            System.out.println("------------------------------------------------");
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                String grade = rs.getString("grade");
                if (grade == null) grade = "N/A"; // Not graded yet
                
                System.out.printf("%-10s %-30s %-5s\n", 
                    rs.getString("course_code"), 
                    rs.getString("title"), 
                    grade);
            }
            if (!found) System.out.println("No courses found for this student.");
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}