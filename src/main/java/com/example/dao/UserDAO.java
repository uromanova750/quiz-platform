package com.example.dao;

import java.sql.*;

public class UserDAO {
    public void saveOrUpdateUser(String email, String name) {
        String sql = "INSERT INTO users (email, name, role) VALUES (?, ?, 'student') " +
                     "ON DUPLICATE KEY UPDATE name = VALUES(name)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, name);
            stmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}