package dao;

import model.Book; 
import util.DatabaseConnection;
import java.sql.*;

public class LibraryDAO {

    // 1. ADD BOOK
    public void addBook(String isbn, String title, String author) {
        String sql = "INSERT INTO library_books (isbn, title, author, is_borrowed) VALUES (?, ?, ?, false)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, isbn);
            stmt.setString(2, title);
            stmt.setString(3, author);
            
            stmt.executeUpdate();
            System.out.println("✅ Success! Book added to library.");
            
        } catch (SQLException e) {
            System.out.println("❌ Error adding book: " + e.getMessage());
        }
    }

    // 2. BORROW BOOK (Transaction)
    public void borrowBook(String studentId, String isbn) {
        String checkSql = "SELECT is_borrowed FROM library_books WHERE isbn = ?";
        String updateBookSql = "UPDATE library_books SET is_borrowed = true WHERE isbn = ?";
        String logTransSql = "INSERT INTO library_transactions (student_id, book_isbn, issue_date) VALUES (?, ?, CURRENT_DATE)";
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            
            // Check if book is available
            PreparedStatement checkStmt = conn.prepareStatement(checkSql);
            checkStmt.setString(1, isbn);
            ResultSet rs = checkStmt.executeQuery();
            
            if (rs.next()) {
                if (rs.getBoolean("is_borrowed")) {
                    System.out.println("⚠️ Sorry, that book is already borrowed.");
                    return;
                }
            } else {
                System.out.println("⚠️ Book ISBN not found.");
                return;
            }

            // Borrow the book
            PreparedStatement updateStmt = conn.prepareStatement(updateBookSql);
            updateStmt.setString(1, isbn);
            updateStmt.executeUpdate();

            // Log the transaction
            PreparedStatement logStmt = conn.prepareStatement(logTransSql);
            logStmt.setString(1, studentId);
            logStmt.setString(2, isbn);
            logStmt.executeUpdate();
            
            System.out.println("✅ Success! Book borrowed by Student ID: " + studentId);
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. VIEW ALL BOOKS
    public void viewLibrary() {
        String sql = "SELECT * FROM library_books";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n--- LIBRARY CATALOG ---");
            System.out.printf("%-10s %-30s %-15s %-10s\n", "ISBN", "TITLE", "AUTHOR", "STATUS");
            System.out.println("-------------------------------------------------------------------");
            
            while (rs.next()) {
                String status = rs.getBoolean("is_borrowed") ? "Borrowed" : "Available";
                System.out.printf("%-10s %-30s %-15s %-10s\n", 
                    rs.getString("isbn"), 
                    rs.getString("title"), 
                    rs.getString("author"),
                    status);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}