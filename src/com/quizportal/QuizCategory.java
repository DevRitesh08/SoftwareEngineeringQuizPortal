package com.quizportal;

public enum QuizCategory {
    ALGORITHMS("Algorithms Quiz"),
    DATA_STRUCTURES("Data Structures Quiz"),
    SYSTEM_DESIGN("System Design Quiz"),
    JAVA_PROGRAMMING("Java Programming Quiz");

    private final String displayName;

    QuizCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
