package com.timecapsule.dao;

import com.timecapsule.db.DatabaseConnection;
import com.timecapsule.model.User;

import java.sql.*;

public class UserDAO {

    public static boolean register(String username, String passwordHash) {

        String sql = "INSERT INTO users(username,password_hash) VALUES(?,?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, passwordHash);

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public static User getUserByUsername(String username) {

        String sql = "SELECT * FROM users WHERE BINARY username=?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password_hash")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}