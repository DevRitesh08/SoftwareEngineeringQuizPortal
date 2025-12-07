package com.quizportal;

import com.quizportal.ui.RoundedPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

@SuppressWarnings("serial")
public class HomeFrame extends JFrame {

    private User currentUser;
    private Random random = new Random();

    public HomeFrame(User user) {
        this.currentUser = user;

        setTitle("Quiz Portal - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(null);

        getContentPane().setBackground(new Color(245, 247, 250));

        // ------------------ HEADER BAR ------------------
        JPanel topBar = new JPanel(null);
        topBar.setBounds(0, 0, 900, 70);
        topBar.setBackground(new Color(230, 232, 235));
        add(topBar);

        JLabel heading = new JLabel("Software Engineering Quiz Portal");
        heading.setFont(new Font("Poppins", Font.BOLD, 24));
        heading.setBounds(20, 15, 500, 40);
        topBar.add(heading);

        // LOGIN / LOGOUT BUTTONS
        if (currentUser == null) {
            JButton loginBtn = new JButton("Login");
            loginBtn.setFont(new Font("Poppins", Font.PLAIN, 14));
            loginBtn.setBounds(750, 20, 100, 30);
            loginBtn.addActionListener(e -> new LoginFrame().setVisible(true));
            topBar.add(loginBtn);
        } else {
            JLabel userLbl = new JLabel("Hello, " + currentUser.getFirstName());
            userLbl.setFont(new Font("Poppins", Font.PLAIN, 14));
            userLbl.setBounds(700, 10, 160, 20);
            topBar.add(userLbl);

            JButton logoutBtn = new JButton("Logout");
            logoutBtn.setFont(new Font("Poppins", Font.PLAIN, 12));
            logoutBtn.setBounds(750, 35, 100, 25);
            logoutBtn.addActionListener(e -> {
                dispose();
                new HomeFrame(null).setVisible(true);
            });
            topBar.add(logoutBtn);
        }

        // ------------------ CATEGORY CARDS ------------------
        int x = 120, y = 120;

        add(makeCard("Algorithms Quiz", new Color(33,150,243), "assets/algo.png",
                x, y, () -> openQuiz(QuizCategory.ALGORITHMS)));

        add(makeCard("Data Structures Quiz", new Color(76,175,80), "assets/ds.png",
                x+320, y, () -> openQuiz(QuizCategory.DATA_STRUCTURES)));

        add(makeCard("System Design Quiz", new Color(255,152,0), "assets/system.png",
                x, y+160, () -> openQuiz(QuizCategory.SYSTEM_DESIGN)));

        add(makeCard("Java Programming Quiz", new Color(156,39,176), "assets/java.png",
                x+320, y+160, () -> openQuiz(QuizCategory.JAVA_PROGRAMMING)));

        add(makeCard("Random Quiz", new Color(244,67,54), "assets/random.png",
                x, y+320,
                () -> {
                    QuizCategory[] values = QuizCategory.values();
                    QuizCategory randomCategory = values[random.nextInt(values.length)];
                    openQuiz(randomCategory);
                }));

        add(makeCard("Time Complexity Calculator", new Color(3,169,244), "assets/tc.png",
                x+320, y+320, () -> new TimeComplexityFrame().setVisible(true)));
    }

    // ----------------- CARD BUILDER FUNCTION --------------------
    private JPanel makeCard(String title, Color color, String iconPath,
                           int x, int y, Runnable action) {

        RoundedPanel card = new RoundedPanel();
        card.setPanelColor(color);
        card.setLayout(null);
        card.setBounds(x, y, 280, 130);

        // ICON
        ImageIcon icon = new ImageIcon(iconPath);
        Image img = icon.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH);
        JLabel iconLabel = new JLabel(new ImageIcon(img));
        iconLabel.setBounds(210, 15, 50, 50);
        card.add(iconLabel);

        // TEXT
        JLabel label = new JLabel(title);
        label.setFont(new Font("Poppins", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        label.setBounds(20, 15, 260, 30);
        card.add(label);

        // BUTTON
        JButton btn = new JButton("Open");
        btn.setFont(new Font("Poppins", Font.PLAIN, 14));
        btn.setBackground(Color.WHITE);
        btn.setForeground(color.darker());
        btn.setBounds(20, 70, 120, 35);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);

        btn.addActionListener(e -> action.run());
        card.add(btn);

        return card;
    }

    private void openQuiz(QuizCategory category) {
        new QuizFrame(currentUser, category).setVisible(true);
    }
}
