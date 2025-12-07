package com.quizportal;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class ResultFrame extends JFrame {

    public ResultFrame(User user, int score, int total) {
        setTitle("Quiz Results");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 250);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Quiz Results");
        heading.setFont(new Font("SansSerif", Font.BOLD, 24));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(heading);
        card.add(Box.createVerticalStrut(20));

        String name = (user != null) ? user.getFirstName() : "Guest";
        JLabel msg = new JLabel(name + ", your score is " + score + " out of " + total);
        msg.setFont(new Font("SansSerif", Font.PLAIN, 18));
        msg.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(msg);
        card.add(Box.createVerticalStrut(20));

        JLabel iconLabel = new JLabel("\u2714"); // tick symbol
        iconLabel.setFont(new Font("SansSerif", Font.PLAIN, 40));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(iconLabel);
        card.add(Box.createVerticalStrut(20));

        JButton homeButton = new JButton("Home");
        homeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        homeButton.addActionListener(e -> {
            dispose();
            new HomeFrame(user).setVisible(true);
        });
        card.add(homeButton);

        add(card, BorderLayout.CENTER);
    }
}
