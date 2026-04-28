package com.timecapsule.dao;

import com.timecapsule.db.DatabaseConnection;
import com.timecapsule.model.Capsule;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class CapsuleDAO {

    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static Capsule insertCapsule(String title, String message,
                                        String unlockDate, String passwordHash,
                                        String filePath) {

        String sql = "INSERT INTO capsules(title,message,unlock_time,password_hash,file_path,manually_unlocked) VALUES(?,?,?,?,?,0)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, title);
            stmt.setString(2, message);
            stmt.setString(3, unlockDate);
            stmt.setString(4, passwordHash);
            stmt.setString(5, filePath);

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                return new Capsule(
                        rs.getInt(1),
                        title,
                        message,
                        LocalDateTime.parse(unlockDate, formatter),
                        passwordHash,
                        filePath,
                        false
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public static List<Capsule> getAllCapsules() {

        List<Capsule> list = new ArrayList<>();

        String sql = "SELECT * FROM capsules";

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                list.add(new Capsule(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("message"),
                        LocalDateTime.parse(rs.getString("unlock_time"), formatter),
                        rs.getString("password_hash"),
                        rs.getString("file_path"),
                        rs.getInt("manually_unlocked") == 1
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void unlockCapsule(int id) {

        String sql = "UPDATE capsules SET manually_unlocked=1 WHERE id=?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateCapsule(int id, String title, String message,
                                     String unlockDate, String passwordHash,
                                     String filePath) {

        String sql = "UPDATE capsules SET title=?, message=?, unlock_time=?, password_hash=?, file_path=?, manually_unlocked=0 WHERE id=?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.setString(2, message);
            stmt.setString(3, unlockDate);
            stmt.setString(4, passwordHash);
            stmt.setString(5, filePath);
            stmt.setInt(6, id);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteCapsule(int id) {

        String sql = "DELETE FROM capsules WHERE id=?";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}