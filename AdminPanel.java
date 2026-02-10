package quizapp.gui;

import quizapp.dao.QuestionDAO;
import quizapp.dao.UserDAO;
import quizapp.dao.QuizScoreDAO;
import quizapp.model.Question;
import quizapp.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JFrame {
    private JTabbedPane tabbedPane;
    private QuestionDAO questionDAO;
    private UserDAO userDAO;
    private QuizScoreDAO scoreDAO;
    
    public AdminPanel() {
        questionDAO = new QuestionDAO();
        userDAO = new UserDAO();
        scoreDAO = new QuizScoreDAO();
        
        setTitle("Admin Panel");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }
    
    private void initComponents() {
        tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("Questions", createQuestionsPanel());
        tabbedPane.addTab("Users", createUsersPanel());
        tabbedPane.addTab("Statistics", createStatisticsPanel());
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(231, 76, 60));
        headerPanel.setPreferredSize(new Dimension(900, 60));
        JLabel headerLabel = new JLabel("Admin Panel");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.WHITE);
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(new Color(192, 57, 43));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);
        logoutBtn.addActionListener(e -> {
            new MainMenu().setVisible(true);
            dispose();
        });
        headerPanel.add(headerLabel);
        headerPanel.add(Box.createHorizontalStrut(500));
        headerPanel.add(logoutBtn);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        add(mainPanel);
    }
    
    private JPanel createQuestionsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Question", "Difficulty"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        table.getColumnModel().getColumn(1).setPreferredWidth(400);
        loadQuestionsData(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add Question");
        JButton editBtn = new JButton("Edit Question");
        JButton deleteBtn = new JButton("Delete Question");
        JButton refreshBtn = new JButton("Refresh");
        
        addBtn.addActionListener(e -> {
            new AddQuestionDialog(this).setVisible(true);
            loadQuestionsData(model);
        });
        
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int questionId = (int) model.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this question?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (questionDAO.deleteQuestion(questionId)) {
                        JOptionPane.showMessageDialog(this, "Question deleted!");
                        loadQuestionsData(model);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a question!");
            }
        });
        
        refreshBtn.addActionListener(e -> loadQuestionsData(model));
        
        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Username", "Full Name", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable table = new JTable(model);
        loadUsersData(model);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        JPanel buttonPanel = new JPanel();
        JButton refreshBtn = new JButton("Refresh");
        JButton deleteBtn = new JButton("Delete User");
        
        refreshBtn.addActionListener(e -> loadUsersData(model));
        
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int userId = (int) model.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "Delete this user and all their scores?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    if (userDAO.deleteUser(userId)) {
                        JOptionPane.showMessageDialog(this, "User deleted!");
                        loadUsersData(model);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a user!");
            }
        });
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(deleteBtn);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.anchor = GridBagConstraints.WEST;
        
        int totalPlayers = scoreDAO.getTotalPlayersCount();
        int beginnerHigh = scoreDAO.getHighestScore("Beginner");
        int intermediateHigh = scoreDAO.getHighestScore("Intermediate");
        int advancedHigh = scoreDAO.getHighestScore("Advanced");
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(createStatLabel("Total Players: " + totalPlayers), gbc);
        gbc.gridy = 1;
        panel.add(createStatLabel("Highest Score (Beginner): " + beginnerHigh), gbc);
        gbc.gridy = 2;
        panel.add(createStatLabel("Highest Score (Intermediate): " + intermediateHigh), gbc);
        gbc.gridy = 3;
        panel.add(createStatLabel("Highest Score (Advanced): " + advancedHigh), gbc);
        
        return panel;
    }
    
    private JLabel createStatLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        return label;
    }
    
    private void loadQuestionsData(DefaultTableModel model) {
        model.setRowCount(0);
        List<Question> questions = questionDAO.getAllQuestions();
        for (Question q : questions) {
            model.addRow(new Object[]{
                q.getQuestionId(),
                q.getQuestionText().substring(0, Math.min(50, q.getQuestionText().length())) + "...",
                q.getDifficultyLevel()
            });
        }
    }
    
    private void loadUsersData(DefaultTableModel model) {
        model.setRowCount(0);
        List<User> users = userDAO.getAllUsers();
        for (User u : users) {
            model.addRow(new Object[]{
                u.getUserId(),
                u.getUsername(),
                u.getFullName(),
                u.getEmail()
            });
        }
    }
}
