package quizapp.dao;

import quizapp.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * AdminDAO - Data Access Object for Admin operations
 * @author Your Name
 * @version 1.0
 */
public class AdminDAO {
    
    /**
     * Authenticate admin login
     * @param username Admin username
     * @param password Admin password
     * @return true if login successful
     */
    public boolean loginAdmin(String username, String password) {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
            
        } catch (SQLException e) {
            System.err.println("Error logging in admin: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
