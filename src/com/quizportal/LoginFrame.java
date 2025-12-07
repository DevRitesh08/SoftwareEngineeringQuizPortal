package com.quizportal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private UserDAO userDAO = new UserDAO();

    public LoginFrame() {
        setTitle("Login - Software Engineering Quiz Portal");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel card = new JPanel();
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Login");
        title.setFont(new Font("SansSerif", Font.BOLD, 26));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(title);

        card.add(Box.createVerticalStrut(20));

        JLabel emailLabel = new JLabel("Email Address");
        emailField = new JTextField(20);
        JLabel passwordLabel = new JLabel("Password");
        passwordField = new JPasswordField(20);

        card.add(emailLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(emailField);
        card.add(Box.createVerticalStrut(15));
        card.add(passwordLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(20));

        JButton loginButton = new JButton("Login");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setPreferredSize(new Dimension(120, 35));
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doLogin();
            }
        });
        card.add(loginButton);

        card.add(Box.createVerticalStrut(10));

        JButton forgotButton = new JButton("Forgot Password?");
        forgotButton.setBorderPainted(false);
        forgotButton.setContentAreaFilled(false);
        forgotButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        forgotButton.addActionListener(e ->
                JOptionPane.showMessageDialog(LoginFrame.this,
                        "Contact your admin to reset password.",
                        "Info", JOptionPane.INFORMATION_MESSAGE));
        card.add(forgotButton);

        card.add(Box.createVerticalStrut(10));

        JPanel signupPanel = new JPanel();
        signupPanel.setOpaque(false);
        signupPanel.add(new JLabel("Don't have an account?"));
        JButton signupButton = new JButton("Sign up");
        signupButton.setBorderPainted(false);
        signupButton.setContentAreaFilled(false);
        signupButton.addActionListener(e -> {
            dispose();
            new SignupFrame().setVisible(true);
        });
        signupPanel.add(signupButton);
        card.add(signupPanel);

        add(card, BorderLayout.CENTER);
    }

    private void doLogin() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password.", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = userDAO.findByEmailAndPassword(email, password);
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Invalid credentials.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Welcome, " + user.getFirstName() + "!");
            dispose();
            new HomeFrame(user).setVisible(true);
        }
    }
}
