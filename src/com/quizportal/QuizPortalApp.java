package com.quizportal;

import javax.swing.SwingUtilities;

public class QuizPortalApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomeFrame(null).setVisible(true);
        });
    }
}
