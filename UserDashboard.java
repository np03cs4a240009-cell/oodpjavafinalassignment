package quizapp.gui;
import quizapp.model.User;
import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JFrame {
    private User currentUser;
    
    public UserDashboard(User user) {
        this.currentUser = user;
        setTitle("User Dashboard - " + user.getFullName());
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(500, 100));
        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName() + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        welcomeLabel.setForeground(Color.WHITE);
        headerPanel.add(welcomeLabel);
        
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setBackground(new Color(236, 240, 241));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JButton beginnerBtn = createQuizButton("Beginner Quiz");
        JButton intermediateBtn = createQuizButton("Intermediate Quiz");
        JButton advancedBtn = createQuizButton("Advanced Quiz");
        JButton scoresBtn = createQuizButton("View My Scores");
        JButton leaderboardBtn = createQuizButton("Leaderboard");
        JButton logoutBtn = createQuizButton("Logout");
        logoutBtn.setBackground(new Color(231, 76, 60));
        
        gbc.gridx = 0; gbc.gridy = 0;
        buttonPanel.add(beginnerBtn, gbc);
        gbc.gridx = 1;
        buttonPanel.add(intermediateBtn, gbc);
        gbc.gridx = 0; gbc.gridy = 1;
        buttonPanel.add(advancedBtn, gbc);
        gbc.gridx = 1;
        buttonPanel.add(scoresBtn, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        buttonPanel.add(leaderboardBtn, gbc);
        gbc.gridy = 3;
        buttonPanel.add(logoutBtn, gbc);
        
        beginnerBtn.addActionListener(e -> startQuiz("Beginner"));
        intermediateBtn.addActionListener(e -> startQuiz("Intermediate"));
        advancedBtn.addActionListener(e -> startQuiz("Advanced"));
        scoresBtn.addActionListener(e -> new UserScoresFrame(currentUser).setVisible(true));
        leaderboardBtn.addActionListener(e -> new LeaderboardFrame().setVisible(true));
        logoutBtn.addActionListener(e -> {
            new MainMenu().setVisible(true);
            dispose();
        });
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private JButton createQuizButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
    
    private void startQuiz(String difficulty) {
        new QuizFrame(currentUser, difficulty).setVisible(true);
        dispose();
    }
}
