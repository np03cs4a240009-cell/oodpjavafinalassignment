package quizapp.gui;

import quizapp.dao.QuizScoreDAO;
import quizapp.model.QuizScore;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class LeaderboardFrame extends JFrame {
    private QuizScoreDAO scoreDAO;
    private JComboBox<String> difficultyCombo;
    
    public LeaderboardFrame() {
        scoreDAO = new QuizScoreDAO();
        setTitle("Leaderboard");
        setSize(600, 500);
        setLocationRelativeTo(null);
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(241, 196, 15));
        JLabel headerLabel = new JLabel("Leaderboard");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerPanel.add(headerLabel);
        
        difficultyCombo = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        
        JPanel filterPanel = new JPanel();
        filterPanel.add(new JLabel("Difficulty:"));
        filterPanel.add(difficultyCombo);
        
        String[] columns = {"Rank", "Username", "Score", "Percentage"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        
        difficultyCombo.addActionListener(e -> loadLeaderboard(model));
        
        loadLeaderboard(model);
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(filterPanel, BorderLayout.CENTER);
        mainPanel.add(new JScrollPane(table), BorderLayout.SOUTH);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeBtn);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void loadLeaderboard(DefaultTableModel model) {
        model.setRowCount(0);
        String difficulty = (String) difficultyCombo.getSelectedItem();
        List<QuizScore> scores = scoreDAO.getHighScores(difficulty, 10);
        
        int rank = 1;
        for (QuizScore score : scores) {
            model.addRow(new Object[]{
                rank++,
                score.getUsername(),
                score.getScore() + "/" + score.getTotalQuestions(),
                String.format("%.2f%%", score.getPercentage())
            });
        }
    }
}
