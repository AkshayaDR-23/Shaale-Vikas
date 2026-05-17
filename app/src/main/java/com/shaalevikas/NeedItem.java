package com.shaalevikas;

import com.google.firebase.firestore.IgnoreExtraProperties;

@IgnoreExtraProperties
public class NeedItem {
    private String title;
    private String schoolName;
    private String address;
    private String contact;
    private String description;
    private int costEstimate;
    private int progressPercentage;
    private String status;
    private String beforeImage;
    private String afterImage;

    // Required for Firestore
    public NeedItem() {}

    // Constructor used in MainActivity
    public NeedItem(String title, String description, int costEstimate, 
                   int progressPercentage, String beforeImage, String afterImage) {
        this.title = title;
        this.description = description;
        this.costEstimate = costEstimate;
        this.progressPercentage = progressPercentage;
        this.beforeImage = beforeImage;
        this.afterImage = afterImage;
        this.status = "In Progress";
    }

    // Constructor used in AddNeedActivity
    public NeedItem(String title, String schoolName, String address, String contact, 
                   String description, int costEstimate, int progressPercentage, 
                   String status, String beforeImage, String afterImage) {
        this.title = title;
        this.schoolName = schoolName;
        this.address = address;
        this.contact = contact;
        this.description = description;
        this.costEstimate = costEstimate;
        this.progressPercentage = progressPercentage;
        this.status = status;
        this.beforeImage = beforeImage;
        this.afterImage = afterImage;
    }

    // Getters
    public String getTitle() { return title; }
    public String getSchoolName() { return schoolName; }
    public String getAddress() { return address; }
    public String getContact() { return contact; }
    public String getDescription() { return description; }
    public int getCostEstimate() { return costEstimate; }
    public int getProgressPercentage() { return progressPercentage; }
    public String getStatus() { return status; }
    public String getBeforeImage() { return beforeImage; }
    public String getAfterImage() { return afterImage; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }
    public void setAddress(String address) { this.address = address; }
    public void setContact(String contact) { this.contact = contact; }
    public void setDescription(String description) { this.description = description; }
    public void setCostEstimate(int costEstimate) { this.costEstimate = costEstimate; }
    public void setProgressPercentage(int progressPercentage) { this.progressPercentage = progressPercentage; }
    public void setStatus(String status) { this.status = status; }
    public void setBeforeImage(String beforeImage) { this.beforeImage = beforeImage; }
    public void setAfterImage(String afterImage) { this.afterImage = afterImage; }
}