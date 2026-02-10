package quizapp.dao;

import quizapp.model.Question;
import quizapp.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * QuestionDAO - Data Access Object for Question operations
 * Handles CRUD operations for quiz questions
 * @author Your Name
 * @version 1.0
 */
public class QuestionDAO {
    
    /**
     * Get random questions by difficulty level
     * @param difficultyLevel Difficulty level (Beginner, Intermediate, Advanced)
     * @param limit Number of questions to retrieve
     * @return List of shuffled questions
     */
    public List<Question> getQuestionsByDifficulty(String difficultyLevel, int limit) {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions WHERE difficulty_level = ? ORDER BY RAND() LIMIT ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, difficultyLevel);
            pstmt.setInt(2, limit);
            
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Question question = new Question();
                question.setQuestionId(rs.getInt("question_id"));
                question.setQuestionText(rs.getString("question_text"));
                question.setOptionA(rs.getString("option_a"));
                question.setOptionB(rs.getString("option_b"));
                question.setOptionC(rs.getString("option_c"));
                question.setOptionD(rs.getString("option_d"));
                question.setCorrectAnswer(rs.getString("correct_answer").charAt(0));
                question.setDifficultyLevel(rs.getString("difficulty_level"));
                questions.add(question);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting questions: " + e.getMessage());
            e.printStackTrace();
        }
        
        return questions;
    }
    
    /**
     * Get all questions (for admin panel)
     * @return List of all questions
     */
    public List<Question> getAllQuestions() {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM questions ORDER BY difficulty_level, question_id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Question question = new Question();
                question.setQuestionId(rs.getInt("question_id"));
                question.setQuestionText(rs.getString("question_text"));
                question.setOptionA(rs.getString("option_a"));
                question.setOptionB(rs.getString("option_b"));
                question.setOptionC(rs.getString("option_c"));
                question.setOptionD(rs.getString("option_d"));
                question.setCorrectAnswer(rs.getString("correct_answer").charAt(0));
                question.setDifficultyLevel(rs.getString("difficulty_level"));
                questions.add(question);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting all questions: " + e.getMessage());
            e.printStackTrace();
        }
        
        return questions;
    }
    
    /**
     * Add a new question
     * @param question Question object to add
     * @return true if addition successful
     */
    public boolean addQuestion(Question question) {
        String sql = "INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, " +
                    "correct_answer, difficulty_level) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, String.valueOf(question.getCorrectAnswer()));
            pstmt.setString(7, question.getDifficultyLevel());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error adding question: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Update an existing question
     * @param question Question object with updated data
     * @return true if update successful
     */
    public boolean updateQuestion(Question question) {
        String sql = "UPDATE questions SET question_text = ?, option_a = ?, option_b = ?, " +
                    "option_c = ?, option_d = ?, correct_answer = ?, difficulty_level = ? " +
                    "WHERE question_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, question.getQuestionText());
            pstmt.setString(2, question.getOptionA());
            pstmt.setString(3, question.getOptionB());
            pstmt.setString(4, question.getOptionC());
            pstmt.setString(5, question.getOptionD());
            pstmt.setString(6, String.valueOf(question.getCorrectAnswer()));
            pstmt.setString(7, question.getDifficultyLevel());
            pstmt.setInt(8, question.getQuestionId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error updating question: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Delete a question by ID
     * @param questionId Question ID to delete
     * @return true if deletion successful
     */
    public boolean deleteQuestion(int questionId) {
        String sql = "DELETE FROM questions WHERE question_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, questionId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Error deleting question: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Get question count by difficulty level
     * @param difficultyLevel Difficulty level
     * @return Count of questions
     */
    public int getQuestionCount(String difficultyLevel) {
        String sql = "SELECT COUNT(*) FROM questions WHERE difficulty_level = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, difficultyLevel);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
            
        } catch (SQLException e) {
            System.err.println("Error getting question count: " + e.getMessage());
            e.printStackTrace();
        }
        
        return 0;
    }
}
