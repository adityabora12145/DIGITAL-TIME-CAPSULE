package com.timecapsule.model;

import java.time.LocalDateTime;

public class Capsule {

    private int id;
    private String title;
    private String message;
    private LocalDateTime unlockTime;
    private String passwordHash;
    private String filePath;
    private boolean manuallyUnlocked;

    public Capsule(int id, String title, String message,
                   LocalDateTime unlockTime,
                   String passwordHash,
                   String filePath,
                   boolean manuallyUnlocked) {

        this.id = id;
        this.title = title;
        this.message = message;
        this.unlockTime = unlockTime;
        this.passwordHash = passwordHash;
        this.filePath = filePath;
        this.manuallyUnlocked = manuallyUnlocked;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public LocalDateTime getUnlockTime() { return unlockTime; }
    public String getPasswordHash() { return passwordHash; }
    public String getFilePath() { return filePath; }

    public boolean isManuallyUnlocked() { return manuallyUnlocked; }

    public void setManuallyUnlocked(boolean value) {
        this.manuallyUnlocked = value;
    }
}