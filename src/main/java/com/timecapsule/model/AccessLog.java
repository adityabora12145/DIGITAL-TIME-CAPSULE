package com.timecapsule.model;

public class AccessLog {

    private int id;
    private int capsuleId;
    private String accessTime;
    private String status;

    public AccessLog(int id, int capsuleId, String accessTime, String status) {
        this.id = id;
        this.capsuleId = capsuleId;
        this.accessTime = accessTime;
        this.status = status;
    }

    public int getId() { return id; }
    public int getCapsuleId() { return capsuleId; }
    public String getAccessTime() { return accessTime; }
    public String getStatus() { return status; }
}