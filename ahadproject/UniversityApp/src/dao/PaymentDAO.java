package dao;

import util.DatabaseConnection;
import java.sql.*;

public class PaymentDAO {

    // 1. PAY TUITION
    public void makePayment(String studentId, double amount, String description) {
        String sql = "INSERT INTO payments (student_id, amount, description, payment_date) VALUES (?, ?, ?, CURRENT_DATE)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            stmt.setDouble(2, amount);
            stmt.setString(3, description);
            
            stmt.executeUpdate();
            System.out.println("✅ Payment of $" + amount + " processed successfully.");
            
        } catch (SQLException e) {
            System.out.println("❌ Payment failed: " + e.getMessage());
        }
    }

    // 2. VIEW PAYMENT HISTORY
    public void viewPaymentHistory(String studentId) {
        String sql = "SELECT * FROM payments WHERE student_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();
            
            System.out.println("\n--- PAYMENT HISTORY: " + studentId + " ---");
            System.out.printf("%-10s %-15s %-30s\n", "DATE", "AMOUNT", "DESCRIPTION");
            System.out.println("----------------------------------------------------------");
            
            double totalPaid = 0;
            boolean found = false;
            while (rs.next()) {
                found = true;
                double amount = rs.getDouble("amount");
                totalPaid += amount;
                System.out.printf("%-10s $%-14.2f %-30s\n", 
                    rs.getDate("payment_date"), 
                    amount, 
                    rs.getString("description"));
            }
            
            if (!found) System.out.println("No payment records found.");
            else System.out.println("----------------------------------------------------------");
            System.out.println("TOTAL PAID: $" + totalPaid);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}