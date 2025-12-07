package com.quizportal;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@SuppressWarnings("serial")
public class QuizFrame extends JFrame {

    private User currentUser;
    private QuizCategory category;
    private List<Question> questions;
    private ButtonGroup[] groups;
    private JRadioButton[][] optionButtons;
    private QuizResultDAO resultDAO = new QuizResultDAO();

    public QuizFrame(User user, QuizCategory category) {
        this.currentUser = user;
        this.category = category;
        this.questions = QuestionBank.getQuestionsForCategory(category);

        setTitle(category.getDisplayName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(category.getDisplayName());
        heading.setFont(new Font("SansSerif", Font.BOLD, 24));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(heading);
        card.add(Box.createVerticalStrut(20));

        int n = questions.size();
        groups = new ButtonGroup[n];
        optionButtons = new JRadioButton[n][4];

        for (int i = 0; i < n; i++) {
            Question q = questions.get(i);
            JPanel qPanel = new JPanel();
            qPanel.setLayout(new BoxLayout(qPanel, BoxLayout.Y_AXIS));
            qPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel qLabel = new JLabel((i + 1) + ". " + q.getText());
            qLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
            qPanel.add(qLabel);
            qPanel.add(Box.createVerticalStrut(5));

            ButtonGroup group = new ButtonGroup();
            groups[i] = group;

            String[] opts = q.getOptions();
            JPanel optionsPanel = new JPanel();
            optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));

            for (int j = 0; j < 4; j++) {
                JRadioButton optBtn = new JRadioButton((char) ('A' + j) + ". " + opts[j]);
                optionButtons[i][j] = optBtn;
                group.add(optBtn);
                optionsPanel.add(optBtn);
            }

            qPanel.add(optionsPanel);
            qPanel.add(Box.createVerticalStrut(15));
            card.add(qPanel);
        }

        JButton submitButton = new JButton("Submit Quiz");
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.addActionListener(e -> submitQuiz());
        card.add(Box.createVerticalStrut(20));
        card.add(submitButton);

        JScrollPane scrollPane = new JScrollPane(card);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void submitQuiz() {
        int score = 0;
        int total = questions.size();

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int selectedIndex = -1;
            for (int j = 0; j < 4; j++) {
                if (optionButtons[i][j].isSelected()) {
                    selectedIndex = j;
                    break;
                }
            }
            if (selectedIndex == q.getCorrectIndex()) {
                score++;
            }
        }

        resultDAO.saveResult(currentUser, category.name(), score, total);
        dispose();
        new ResultFrame(currentUser, score, total).setVisible(true);
    }
}
