package com.shaalevikas;

public class ProgressItem {
    private String projectName;
    private int progress;
    private String status;
    private String lastUpdate;

    public ProgressItem(String projectName, int progress, String status, String lastUpdate) {
        this.projectName = projectName;
        this.progress = progress;
        this.status = status;
        this.lastUpdate = lastUpdate;
    }

    public String getProjectName() { return projectName; }
    public int getProgress() { return progress; }
    public String getStatus() { return status; }
    public String getLastUpdate() { return lastUpdate; }
}