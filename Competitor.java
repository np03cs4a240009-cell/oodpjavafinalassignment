package competitorapp;

import java.sql.*;

/**
 * Competitor class represents a competitor in a competition
 * Stores competitor details including ID, name, level, country, and scores
 * Provides methods to calculate overall score and format output
 * Includes database CRUD operations
 * 
 * @author Student
 * @version 3.0
 */
public class Competitor {
    // Instance variables
    private int competitorID;
    private Name name;
    private String level;
    private String country;  // Extra attribute
    private int[] scores;    // Array of scores (added in Part 2)
    
    // Competition levels
    public static final String BEGINNER = "Beginner";
    public static final String INTERMEDIATE = "Intermediate";
    public static final String ADVANCED = "Advanced";
    
    /**
     * Constructor for Competitor without scores (Part 1)
     * @param competitorID The unique ID of the competitor
     * @param name The name object of the competitor
     * @param level The competition level (Beginner, Intermediate, Advanced)
     * @param country The country of the competitor
     */
    public Competitor(int competitorID, Name name, String level, String country) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
        this.scores = new int[5]; // Default 5 scores
    }
    
    /**
     * Constructor for Competitor with scores (Part 2)
     * @param competitorID The unique ID of the competitor
     * @param name The name object of the competitor
     * @param level The competition level (Beginner, Intermediate, Advanced)
     * @param country The country of the competitor
     * @param scores Array of integer scores
     */
    public Competitor(int competitorID, Name name, String level, String country, int[] scores) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
        this.scores = scores;
    }
    
    /**
     * Get the overall score calculated based on level
     * Beginner: Average of all scores
     * Intermediate: Average excluding lowest score
     * Advanced: Average of top 3 scores
     * @return The calculated overall score as a double
     */
    public double getOverallScore() {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        
        // Sort scores to find top scores
        int[] sortedScores = scores.clone();
        java.util.Arrays.sort(sortedScores);
        
        double sum = 0;
        int count = 0;
        
        switch (level) {
            case BEGINNER:
                // Average of all scores
                for (int score : scores) {
                    sum += score;
                }
                count = scores.length;
                break;
                
            case INTERMEDIATE:
                // Average excluding lowest score
                for (int i = 1; i < sortedScores.length; i++) {
                    sum += sortedScores[i];
                }
                count = sortedScores.length - 1;
                break;
                
            case ADVANCED:
                // Average of top 3 scores
                int topScores = Math.min(3, sortedScores.length);
                for (int i = sortedScores.length - topScores; i < sortedScores.length; i++) {
                    sum += sortedScores[i];
                }
                count = topScores;
                break;
                
            default:
                // Default to average of all scores
                for (int score : scores) {
                    sum += score;
                }
                count = scores.length;
        }
        
        return count > 0 ? sum / count : 0.0;
    }
    
    /**
     * Get full details of the competitor as a formatted string
     * @return String containing all competitor details
     */
    public String getFullDetails() {
        StringBuilder details = new StringBuilder();
        details.append("Competitor number ").append(competitorID);
        details.append(", name ").append(name.getFullName());
        details.append(", country ").append(country).append(".\n");
        details.append(name.getFirstName()).append(" is a ").append(level);
        
        if (scores != null && scores.length > 0) {
            details.append(" and received these scores: ");
            for (int i = 0; i < scores.length; i++) {
                details.append(scores[i]);
                if (i < scores.length - 1) {
                    details.append(", ");
                }
            }
            details.append(".\n");
            details.append("This gives an overall score of ");
            details.append(String.format("%.1f", getOverallScore())).append(".");
        } else {
            details.append(" and has an overall score of ");
            details.append(String.format("%.1f", getOverallScore())).append(".");
        }
        
        return details.toString();
    }
    
    /**
     * Get short details of the competitor
     * Format: CN [ID] ([INITIALS]) has overall score [SCORE]
     * @return String containing short competitor details
     */
    public String getShortDetails() {
        return String.format("CN %d (%s) has overall score %.1f.",
            competitorID, name.getInitials(), getOverallScore());
    }
    
    /**
     * Get the scores as a formatted string
     * @return String of scores separated by spaces
     */
    public String getScoresString() {
        if (scores == null || scores.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < scores.length; i++) {
            sb.append(scores[i]);
            if (i < scores.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
    
    // Database operations
    
    /**
     * Save this competitor to the database
     * @param conn Database connection
     * @throws SQLException if database operation fails
     */
    public void saveToDatabase(Connection conn) throws SQLException {
        String sql = "INSERT INTO Competitors (CompetitorID, FirstName, MiddleName, LastName, Level, Country, Score1, Score2, Score3, Score4, Score5) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, competitorID);
            pstmt.setString(2, name.getFirstName());
            pstmt.setString(3, name.getMiddleName());
            pstmt.setString(4, name.getLastName());
            pstmt.setString(5, level);
            pstmt.setString(6, country);
            
            // Set scores
            for (int i = 0; i < 5; i++) {
                if (scores != null && i < scores.length) {
                    pstmt.setInt(7 + i, scores[i]);
                } else {
                    pstmt.setInt(7 + i, 0);
                }
            }
            
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Update this competitor in the database
     * @param conn Database connection
     * @throws SQLException if database operation fails
     */
    public void updateInDatabase(Connection conn) throws SQLException {
        String sql = "UPDATE Competitors SET FirstName=?, MiddleName=?, LastName=?, Level=?, Country=?, Score1=?, Score2=?, Score3=?, Score4=?, Score5=? WHERE CompetitorID=?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name.getFirstName());
            pstmt.setString(2, name.getMiddleName());
            pstmt.setString(3, name.getLastName());
            pstmt.setString(4, level);
            pstmt.setString(5, country);
            
            // Set scores
            for (int i = 0; i < 5; i++) {
                if (scores != null && i < scores.length) {
                    pstmt.setInt(6 + i, scores[i]);
                } else {
                    pstmt.setInt(6 + i, 0);
                }
            }
            
            pstmt.setInt(11, competitorID);
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Delete this competitor from the database
     * @param conn Database connection
     * @throws SQLException if database operation fails
     */
    public void deleteFromDatabase(Connection conn) throws SQLException {
        String sql = "DELETE FROM Competitors WHERE CompetitorID = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, competitorID);
            pstmt.executeUpdate();
        }
    }
    
    /**
     * Load a competitor from the database by ID
     * @param conn Database connection
     * @param id The competitor ID to load
     * @return Competitor object or null if not found
     * @throws SQLException if database operation fails
     */
    public static Competitor loadFromDatabase(Connection conn, int id) throws SQLException {
        String sql = "SELECT * FROM Competitors WHERE CompetitorID = ?";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Name name = new Name(
                    rs.getString("FirstName"),
                    rs.getString("MiddleName"),
                    rs.getString("LastName")
                );
                
                int[] scores = new int[5];
                for (int i = 0; i < 5; i++) {
                    scores[i] = rs.getInt("Score" + (i + 1));
                }
                
                return new Competitor(
                    rs.getInt("CompetitorID"),
                    name,
                    rs.getString("Level"),
                    rs.getString("Country"),
                    scores
                );
            }
        }
        
        return null;
    }
    
    // Getters and Setters
    
    public int getCompetitorID() {
        return competitorID;
    }
    
    public void setCompetitorID(int competitorID) {
        this.competitorID = competitorID;
    }
    
    public Name getName() {
        return name;
    }
    
    public void setName(Name name) {
        this.name = name;
    }
    
    public String getLevel() {
        return level;
    }
    
    public void setLevel(String level) {
        this.level = level;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public int[] getScoreArray() {
        return scores;
    }
    
    public void setScoreArray(int[] scores) {
        this.scores = scores;
    }
}
