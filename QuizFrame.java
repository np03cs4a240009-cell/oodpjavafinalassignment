package quizapp.gui;

import quizapp.dao.QuestionDAO;
import quizapp.dao.QuizScoreDAO;
import quizapp.model.Question;
import quizapp.model.QuizScore;
import quizapp.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizFrame extends JFrame {
    private User currentUser;
    private String difficultyLevel;
    private List<Question> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    
    private JLabel questionLabel;
    private ButtonGroup optionsGroup;
    private JRadioButton optionA, optionB, optionC, optionD;
    private JButton nextBtn;
    private JLabel progressLabel;
    
    public QuizFrame(User user, String difficulty) {
        this.currentUser = user;
        this.difficultyLevel = difficulty;
        
        setTitle("Quiz - " + difficulty + " Level");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        loadQuestions();
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions available for this level!", "Error", JOptionPane.ERROR_MESSAGE);
            new UserDashboard(currentUser).setVisible(true);
            dispose();
            return;
        }
        
        initComponents();
        displayQuestion();
    }
    
    private void loadQuestions() {
        QuestionDAO questionDAO = new QuestionDAO();
        questions = questionDAO.getQuestionsByDifficulty(difficultyLevel, 10);
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(52, 152, 219));
        headerPanel.setPreferredSize(new Dimension(700, 60));
        JLabel titleLabel = new JLabel(difficultyLevel + " Quiz");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        progressLabel = new JLabel("Question 1/" + questions.size());
        progressLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        progressLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createHorizontalStrut(50));
        headerPanel.add(progressLabel);
        
        // Question Panel
        JPanel questionPanel = new JPanel();
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 20, 30));
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));
        questionPanel.add(questionLabel);
        
        // Options Panel
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        optionsPanel.setBackground(Color.WHITE);
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 30, 50));
        
        optionsGroup = new ButtonGroup();
        optionA = createOptionButton();
        optionB = createOptionButton();
        optionC = createOptionButton();
        optionD = createOptionButton();
        
        optionsGroup.add(optionA);
        optionsGroup.add(optionB);
        optionsGroup.add(optionC);
        optionsGroup.add(optionD);
        
        optionsPanel.add(optionA);
        optionsPanel.add(optionB);
        optionsPanel.add(optionC);
        optionsPanel.add(optionD);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("Arial", Font.BOLD, 16));
        nextBtn.setBackground(new Color(46, 204, 113));
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFocusPainted(false);
        nextBtn.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        nextBtn.addActionListener(e -> checkAnswerAndProceed());
        buttonPanel.add(nextBtn);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(questionPanel, BorderLayout.CENTER);
        mainPanel.add(optionsPanel, BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private JRadioButton createOptionButton() {
        JRadioButton btn = new JRadioButton();
        btn.setFont(new Font("Arial", Font.PLAIN, 16));
        btn.setBackground(Color.WHITE);
        return btn;
    }
    
    private void displayQuestion() {
        if (currentQuestionIndex < questions.size()) {
            Question q = questions.get(currentQuestionIndex);
            questionLabel.setText("<html><div style='width:600px'>" + (currentQuestionIndex + 1) + ". " + q.getQuestionText() + "</div></html>");
            optionA.setText("A. " + q.getOptionA());
            optionB.setText("B. " + q.getOptionB());
            optionC.setText("C. " + q.getOptionC());
            optionD.setText("D. " + q.getOptionD());
            optionsGroup.clearSelection();
            progressLabel.setText("Question " + (currentQuestionIndex + 1) + "/" + questions.size());
        }
    }
    
    private void checkAnswerAndProceed() {
        if (optionsGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select an answer!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        char selectedAnswer = getSelectedAnswer();
        char correctAnswer = questions.get(currentQuestionIndex).getCorrectAnswer();
        
        if (selectedAnswer == correctAnswer) {
            score++;
        }
        
        currentQuestionIndex++;
        
        if (currentQuestionIndex < questions.size()) {
            displayQuestion();
        } else {
            finishQuiz();
        }
    }
    
    private char getSelectedAnswer() {
        if (optionA.isSelected()) return 'A';
        if (optionB.isSelected()) return 'B';
        if (optionC.isSelected()) return 'C';
        if (optionD.isSelected()) return 'D';
        return ' ';
    }
    
    private void finishQuiz() {
        QuizScoreDAO scoreDAO = new QuizScoreDAO();
        QuizScore quizScore = new QuizScore(currentUser.getUserId(), difficultyLevel, score, questions.size());
        scoreDAO.saveScore(quizScore);
        
        double percentage = (double) score / questions.size() * 100;
        String grade = percentage >= 80 ? "Excellent!" : percentage >= 60 ? "Good!" : percentage >= 40 ? "Fair" : "Needs Improvement";
        
        JOptionPane.showMessageDialog(this,
            "Quiz Completed!\n\n" +
            "Your Score: " + score + "/" + questions.size() + "\n" +
            "Percentage: " + String.format("%.2f", percentage) + "%\n" +
            "Grade: " + grade,
            "Results",
            JOptionPane.INFORMATION_MESSAGE);
        
        new UserDashboard(currentUser).setVisible(true);
        dispose();
    }
}
