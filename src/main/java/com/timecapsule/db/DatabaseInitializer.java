package com.timecapsule.db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() {

        String capsuleTable = "CREATE TABLE IF NOT EXISTS capsules (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "title TEXT," +
                "message TEXT," +
                "unlock_time DATETIME," +
                "password_hash TEXT," +
                "file_path TEXT," +
                "manually_unlocked INT DEFAULT 0" +
                ")";

        String logTable = "CREATE TABLE IF NOT EXISTS access_logs (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "capsule_id INT," +
                "access_time DATETIME," +
                "status VARCHAR(20)" +
                ")";

        try (Connection conn = DatabaseConnection.connect();
             Statement stmt = conn.createStatement()) {

            stmt.execute(capsuleTable);
            stmt.execute(logTable);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}