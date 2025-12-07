package com.quizportal;

import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class SignupFrame extends JFrame {

    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private UserDAO userDAO = new UserDAO();

    public SignupFrame() {
        setTitle("Create Account - Software Engineering Quiz Portal");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 380);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(title);

        card.add(Box.createVerticalStrut(20));

        JLabel nameLabel = new JLabel("Full Name");
        nameField = new JTextField(20);
        JLabel emailLabel = new JLabel("Email Address");
        emailField = new JTextField(20);
        JLabel passwordLabel = new JLabel("Password");
        passwordField = new JPasswordField(20);

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(nameField);
        card.add(Box.createVerticalStrut(12));
        card.add(emailLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(emailField);
        card.add(Box.createVerticalStrut(12));
        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(20));

        JButton signupButton = new JButton("Sign Up");
        signupButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        signupButton.addActionListener(e -> doSignup());
        card.add(signupButton);

        card.add(Box.createVerticalStrut(10));

        JPanel loginPanel = new JPanel();
        loginPanel.setOpaque(false);
        loginPanel.add(new JLabel("Already have an account?"));
        JButton loginButton = new JButton("Login");
        loginButton.setBorderPainted(false);
        loginButton.setContentAreaFilled(false);
        loginButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        loginPanel.add(loginButton);
        card.add(loginPanel);

        add(card, BorderLayout.CENTER);
    }

    private void doSignup() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (userDAO.emailExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already registered.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = new User(name, email, password);
        boolean ok = userDAO.createUser(user);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Account created! Please login.");
            dispose();
            new LoginFrame().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Failed to create account.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
