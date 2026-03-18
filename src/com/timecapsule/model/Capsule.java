package com.timecapsule.model;

import java.time.LocalDateTime;

public class Capsule {

    private int id;
    private String title;
    private String message;
    private LocalDateTime unlockTime;
    private String status;

    public Capsule(int id, String title, String message, LocalDateTime unlockTime, String status) {
        this.id = id;
        this.title = title;
        this.message = message;
        this.unlockTime = unlockTime;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getUnlockTime() {
        return unlockTime;
    }

    public String getStatus() {
        return status;
    }
}