package competitorapp;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * CompetitorList class manages a collection of competitors
 * Provides methods to load from database, generate reports, and analyze statistics
 * 
 * @author Student
 * @version 1.0
 */
public class CompetitorList {
    private ArrayList<Competitor> competitors;
    
    /**
     * Constructor initializes empty competitor list
     */
    public CompetitorList() {
        this.competitors = new ArrayList<>();
    }
    
    /**
     * Add a competitor to the list
     * @param competitor The competitor to add
     */
    public void addCompetitor(Competitor competitor) {
        competitors.add(competitor);
    }
    
    /**
     * Remove a competitor from the list
     * @param competitor The competitor to remove
     * @return true if removed, false otherwise
     */
    public boolean removeCompetitor(Competitor competitor) {
        return competitors.remove(competitor);
    }
    
    /**
     * Find a competitor by ID
     * @param id The competitor ID to search for
     * @return Competitor object or null if not found
     */
    public Competitor findCompetitorByID(int id) {
        for (Competitor comp : competitors) {
            if (comp.getCompetitorID() == id) {
                return comp;
            }
        }
        return null;
    }
    
    /**
     * Load all competitors from the database
     * @param conn Database connection
     * @throws SQLException if database operation fails
     */
    public void loadFromDatabase(Connection conn) throws SQLException {
        competitors.clear();
        String sql = "SELECT * FROM Competitors ORDER BY CompetitorID";
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Name name = new Name(
                    rs.getString("FirstName"),
                    rs.getString("MiddleName"),
                    rs.getString("LastName")
                );
                
                int[] scores = new int[5];
                for (int i = 0; i < 5; i++) {
                    scores[i] = rs.getInt("Score" + (i + 1));
                }
                
                Competitor competitor = new Competitor(
                    rs.getInt("CompetitorID"),
                    name,
                    rs.getString("Level"),
                    rs.getString("Country"),
                    scores
                );
                
                competitors.add(competitor);
            }
        }
    }
    
    /**
     * Get the competitor with the highest overall score
     * @return Competitor with highest score or null if list is empty
     */
    public Competitor getTopPerformer() {
        if (competitors.isEmpty()) {
            return null;
        }
        
        Competitor topPerformer = competitors.get(0);
        double highestScore = topPerformer.getOverallScore();
        
        for (Competitor comp : competitors) {
            if (comp.getOverallScore() > highestScore) {
                highestScore = comp.getOverallScore();
                topPerformer = comp;
            }
        }
        
        return topPerformer;
    }
    
    /**
     * Calculate frequency of individual scores across all competitors
     * @return Map of score to frequency count
     */
    public Map<Integer, Integer> getScoreFrequency() {
        Map<Integer, Integer> frequency = new HashMap<>();
        
        for (Competitor comp : competitors) {
            int[] scores = comp.getScoreArray();
            if (scores != null) {
                for (int score : scores) {
                    frequency.put(score, frequency.getOrDefault(score, 0) + 1);
                }
            }
        }
        
        return frequency;
    }
    
    /**
     * Generate a complete report of all competitors and statistics
     * @return String containing the full report
     */
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        
        // Header
        report.append("=".repeat(80)).append("\n");
        report.append("COMPETITOR REPORT\n");
        report.append("=".repeat(80)).append("\n\n");
        
        // Competitor Table
        report.append("COMPETITOR TABLE:\n");
        report.append("-".repeat(80)).append("\n");
        report.append(String.format("%-12s %-25s %-15s %-20s %-10s\n",
            "Competitor ID", "Name", "Level", "Scores", "Overall"));
        report.append("-".repeat(80)).append("\n");
        
        for (Competitor comp : competitors) {
            report.append(String.format("%-12d %-25s %-15s %-20s %-10.1f\n",
                comp.getCompetitorID(),
                comp.getName().getFullName(),
                comp.getLevel(),
                comp.getScoresString(),
                comp.getOverallScore()));
        }
        report.append("\n");
        
        // Full details for first competitor (if exists)
        if (!competitors.isEmpty()) {
            Competitor first = competitors.get(0);
            report.append("FULL DETAILS FOR COMPETITOR ID ").append(first.getCompetitorID()).append(":\n");
            report.append("-".repeat(80)).append("\n");
            report.append(first.getFullDetails()).append("\n\n");
        }
        
        // Short details example (if there's a second competitor)
        if (competitors.size() > 1) {
            Competitor second = competitors.get(1);
            report.append("SHORT DETAILS FOR COMPETITOR ID ").append(second.getCompetitorID()).append(":\n");
            report.append("-".repeat(80)).append("\n");
            report.append(second.getShortDetails()).append("\n\n");
        }
        
        // Statistical Summary
        report.append("STATISTICAL SUMMARY:\n");
        report.append("-".repeat(80)).append("\n");
        report.append("• Total number of competitors: ").append(competitors.size()).append("\n");
        
        Competitor topPerformer = getTopPerformer();
        if (topPerformer != null) {
            report.append("• Competitor with the highest score: ")
                  .append(topPerformer.getName().getFullName())
                  .append(" with an overall score of ")
                  .append(String.format("%.1f", topPerformer.getOverallScore()))
                  .append("\n");
        }
        
        // Score frequency
        report.append("• Frequency of individual scores:\n");
        Map<Integer, Integer> frequency = getScoreFrequency();
        
        if (!frequency.isEmpty()) {
            // Get min and max scores
            int minScore = frequency.keySet().stream().min(Integer::compareTo).orElse(0);
            int maxScore = frequency.keySet().stream().max(Integer::compareTo).orElse(5);
            
            report.append("  Score:     ");
            for (int i = minScore; i <= maxScore; i++) {
                report.append(String.format("%-4d", i));
            }
            report.append("\n");
            
            report.append("  Frequency: ");
            for (int i = minScore; i <= maxScore; i++) {
                report.append(String.format("%-4d", frequency.getOrDefault(i, 0)));
            }
            report.append("\n");
        }
        
        report.append("\n");
        report.append("=".repeat(80)).append("\n");
        
        return report.toString();
    }
    
    /**
     * Get the number of competitors in the list
     * @return Number of competitors
     */
    public int getCompetitorCount() {
        return competitors.size();
    }
    
    /**
     * Get all competitors
     * @return ArrayList of all competitors
     */
    public ArrayList<Competitor> getAllCompetitors() {
        return new ArrayList<>(competitors);
    }
}
