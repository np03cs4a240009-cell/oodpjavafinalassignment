package quizapp.gui;

import quizapp.dao.QuizScoreDAO;
import quizapp.model.QuizScore;
import quizapp.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UserScoresFrame extends JFrame {
    private User currentUser;
    private QuizScoreDAO scoreDAO;
    
    public UserScoresFrame(User user) {
        this.currentUser = user;
        this.scoreDAO = new QuizScoreDAO();
        
        setTitle("My Quiz Scores");
        setSize(700, 400);
        setLocationRelativeTo(null);
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        JLabel headerLabel = new JLabel("My Quiz History");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        String[] columns = {"Difficulty", "Score", "Total", "Percentage", "Date"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        List<QuizScore> scores = scoreDAO.getUserScores(currentUser.getUserId());
        for (QuizScore score : scores) {
            model.addRow(new Object[]{
                score.getDifficultyLevel(),
                score.getScore(),
                score.getTotalQuestions(),
                String.format("%.2f%%", score.getPercentage()),
                score.getQuizDate()
            });
        }
        
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        
        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeBtn);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
}
