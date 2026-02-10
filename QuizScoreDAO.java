package quizapp.dao;

import quizapp.model.QuizScore;
import quizapp.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * QuizScoreDAO - Data Access Object for QuizScore operations
 * @author Your Name
 * @version 1.0
 */
public class QuizScoreDAO {
    
    /**
     * Save quiz score to database
     * @param quizScore QuizScore object to save
     * @return true if save successful
     */
    public boolean saveScore(QuizScore quizScore) {
        String sql = "INSERT INTO quiz_scores (user_id, difficulty_level, score, total_questions) " +
                    "VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, quizScore.getUserId());
            pstmt.setString(2, quizScore.getDifficultyLevel());
            pstmt.setInt(3, quizScore.getScore());
            pstmt.setInt(4, quizScore.getTotalQuestions());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error saving score: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get high scores by difficulty level
     * @param difficultyLevel Difficulty level
     * @param limit Number of top scores to retrieve
     * @return List of top quiz scores
     */
    public List<QuizScore> getHighScores(String difficultyLevel, int limit) {
        List<QuizScore> scores = new ArrayList<>();
        String sql = "SELECT qs.*, u.username FROM quiz_scores qs " +
                    "JOIN users u ON qs.user_id = u.user_id " +
                    "WHERE qs.difficulty_level = ? " +
                    "ORDER BY qs.score DESC, qs.quiz_date DESC LIMIT ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, difficultyLevel);
            pstmt.setInt(2, limit);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                QuizScore score = new QuizScore();
                score.setScoreId(rs.getInt("score_id"));
                score.setUserId(rs.getInt("user_id"));
                score.setUsername(rs.getString("username"));
                score.setDifficultyLevel(rs.getString("difficulty_level"));
                score.setScore(rs.getInt("score"));
                score.setTotalQuestions(rs.getInt("total_questions"));
                score.setQuizDate(rs.getTimestamp("quiz_date"));
                scores.add(score);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting high scores: " + e.getMessage());
            e.printStackTrace();
        }
        
        return scores;
    }
    
    /**
     * Get user's quiz history
     * @param userId User ID
     * @return List of user's quiz scores
     */
    public List<QuizScore> getUserScores(int userId) {
        List<QuizScore> scores = new ArrayList<>();
        String sql = "SELECT * FROM quiz_scores WHERE user_id = ? ORDER BY quiz_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                QuizScore score = new QuizScore();
                score.setScoreId(rs.getInt("score_id"));
                score.setUserId(rs.getInt("user_id"));
                score.setDifficultyLevel(rs.getString("difficulty_level"));
                score.setScore(rs.getInt("score"));
                score.setTotalQuestions(rs.getInt("total_questions"));
                score.setQuizDate(rs.getTimestamp("quiz_date"));
                scores.add(score);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting user scores: " + e.getMessage());
            e.printStackTrace();
        }
        
        return scores;
    }
    
    /**
     * Get all quiz scores (for admin)
     * @return List of all quiz scores
     */
    public List<QuizScore> getAllScores() {
        List<QuizScore> scores = new ArrayList<>();
        String sql = "SELECT qs.*, u.username FROM quiz_scores qs " +
                    "JOIN users u ON qs.user_id = u.user_id " +
                    "ORDER BY qs.quiz_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                QuizScore score = new QuizScore();
                score.setScoreId(rs.getInt("score_id"));
                score.setUserId(rs.getInt("user_id"));
                score.setUsername(rs.getString("username"));
                score.setDifficultyLevel(rs.getString("difficulty_level"));
                score.setScore(rs.getInt("score"));
                score.setTotalQuestions(rs.getInt("total_questions"));
                score.setQuizDate(rs.getTimestamp("quiz_date"));
                scores.add(score);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all scores: " + e.getMessage());
            e.printStackTrace();
        }
        
        return scores;
    }
    
    /**
     * Get statistics: total players count
     * @return Number of unique players
     */
    public int getTotalPlayersCount() {
        String sql = "SELECT COUNT(DISTINCT user_id) FROM quiz_scores";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting player count: " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0;
    }
    
    /**
     * Get highest score for a difficulty level
     * @param difficultyLevel Difficulty level
     * @return Highest score
     */
    public int getHighestScore(String difficultyLevel) {
        String sql = "SELECT MAX(score) FROM quiz_scores WHERE difficulty_level = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, difficultyLevel);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting highest score: " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0;
    }
}
