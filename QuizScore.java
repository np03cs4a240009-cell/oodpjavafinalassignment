package quizapp.model;

import java.sql.Timestamp;

/**
 * QuizScore - Model class representing a quiz score record
 * @author Your Name
 * @version 1.0
 */
public class QuizScore {
    private int scoreId;
    private int userId;
    private String username;
    private String difficultyLevel;
    private int score;
    private int totalQuestions;
    private Timestamp quizDate;
    
    // Constructors
    public QuizScore() {}
    
    public QuizScore(int userId, String difficultyLevel, int score, int totalQuestions) {
        this.userId = userId;
        this.difficultyLevel = difficultyLevel;
        this.score = score;
        this.totalQuestions = totalQuestions;
    }
    
    // Getters and Setters
    public int getScoreId() {
        return scoreId;
    }
    
    public void setScoreId(int scoreId) {
        this.scoreId = scoreId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getDifficultyLevel() {
        return difficultyLevel;
    }
    
    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }
    
    public int getScore() {
        return score;
    }
    
    public void setScore(int score) {
        this.score = score;
    }
    
    public int getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public Timestamp getQuizDate() {
        return quizDate;
    }
    
    public void setQuizDate(Timestamp quizDate) {
        this.quizDate = quizDate;
    }
    
    public double getPercentage() {
        return (double) score / totalQuestions * 100;
    }
    
    @Override
    public String toString() {
        return "QuizScore{" +
                "scoreId=" + scoreId +
                ", userId=" + userId +
                ", difficultyLevel='" + difficultyLevel + '\'' +
                ", score=" + score + "/" + totalQuestions +
                ", percentage=" + String.format("%.2f", getPercentage()) + "%" +
                '}';
    }
}
