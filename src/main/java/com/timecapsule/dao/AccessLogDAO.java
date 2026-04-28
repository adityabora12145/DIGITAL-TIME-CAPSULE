package com.timecapsule.dao;

import com.timecapsule.db.DatabaseConnection;
import com.timecapsule.model.AccessLog;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.*;

public class AccessLogDAO {

    public static void logAccess(int capsuleId, String status) {

        String sql = "INSERT INTO access_logs(capsule_id, access_time, status) VALUES(?,?,?)";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, capsuleId);
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setString(3, status);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<AccessLog> getAllLogs() {

        List<AccessLog> logs = new ArrayList<>();

        String sql = "SELECT * FROM access_logs ORDER BY id DESC";

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                logs.add(new AccessLog(
                        rs.getInt("id"),
                        rs.getInt("capsule_id"),
                        rs.getTimestamp("access_time").toString(),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return logs;
    }

    public static List<AccessLog> getLogsByCapsule(int capsuleId) {

        List<AccessLog> logs = new ArrayList<>();

        String sql = "SELECT * FROM access_logs WHERE capsule_id=? ORDER BY id DESC";

        try (Connection conn = DatabaseConnection.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, capsuleId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                logs.add(new AccessLog(
                        rs.getInt("id"),
                        rs.getInt("capsule_id"),
                        rs.getTimestamp("access_time").toString(),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return logs;
    }
}