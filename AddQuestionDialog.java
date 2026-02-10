package quizapp.gui;

import quizapp.dao.QuestionDAO;
import quizapp.model.Question;

import javax.swing.*;
import java.awt.*;

public class AddQuestionDialog extends JDialog {
    private JTextArea questionArea;
    private JTextField optionAField, optionBField, optionCField, optionDField;
    private JComboBox<String> correctAnswerCombo, difficultyCombo;
    private QuestionDAO questionDAO;
    
    public AddQuestionDialog(JFrame parent) {
        super(parent, "Add New Question", true);
        questionDAO = new QuestionDAO();
        setSize(500, 550);
        setLocationRelativeTo(parent);
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 10, 5, 10);
        
        int row = 0;
        gbc.gridx = 0; gbc.gridy = row++;
        mainPanel.add(new JLabel("Question Text:"), gbc);
        gbc.gridy = row++; gbc.gridwidth = 2;
        questionArea = new JTextArea(3, 30);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);
        mainPanel.add(new JScrollPane(questionArea), gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Option A:"), gbc);
        gbc.gridy = row++;
        optionAField = new JTextField(30);
        mainPanel.add(optionAField, gbc);
        
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Option B:"), gbc);
        gbc.gridy = row++;
        optionBField = new JTextField(30);
        mainPanel.add(optionBField, gbc);
        
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Option C:"), gbc);
        gbc.gridy = row++;
        optionCField = new JTextField(30);
        mainPanel.add(optionCField, gbc);
        
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Option D:"), gbc);
        gbc.gridy = row++;
        optionDField = new JTextField(30);
        mainPanel.add(optionDField, gbc);
        
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Correct Answer:"), gbc);
        gbc.gridy = row++;
        correctAnswerCombo = new JComboBox<>(new String[]{"A", "B", "C", "D"});
        mainPanel.add(correctAnswerCombo, gbc);
        
        gbc.gridy = row++;
        mainPanel.add(new JLabel("Difficulty:"), gbc);
        gbc.gridy = row++;
        difficultyCombo = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});
        mainPanel.add(difficultyCombo, gbc);
        
        JPanel buttonPanel = new JPanel();
        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");
        
        saveBtn.addActionListener(e -> saveQuestion());
        cancelBtn.addActionListener(e -> dispose());
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        add(mainPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    private void saveQuestion() {
        String questionText = questionArea.getText().trim();
        String optionA = optionAField.getText().trim();
        String optionB = optionBField.getText().trim();
        String optionC = optionCField.getText().trim();
        String optionD = optionDField.getText().trim();
        String correctAnswer = (String) correctAnswerCombo.getSelectedItem();
        String difficulty = (String) difficultyCombo.getSelectedItem();
        
        if (questionText.isEmpty() || optionA.isEmpty() || optionB.isEmpty() || 
            optionC.isEmpty() || optionD.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Question question = new Question(questionText, optionA, optionB, optionC, optionD, 
                                        correctAnswer.charAt(0), difficulty);
        
        if (questionDAO.addQuestion(question)) {
            JOptionPane.showMessageDialog(this, "Question added successfully!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add question!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
