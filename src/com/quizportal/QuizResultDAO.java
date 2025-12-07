package com.quizportal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class QuizResultDAO {

    public void saveResult(User user, String category, int score, int total) {
        if (user == null) {
            // guest mode - don't save
            return;
        }
        String sql = "INSERT INTO quiz_results (user_id, category, score, total) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, user.getId());
            ps.setString(2, category);
            ps.setInt(3, score);
            ps.setInt(4, total);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
