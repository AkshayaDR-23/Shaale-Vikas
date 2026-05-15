package com.shaalevikas;

public class ImpactItem {
    private String title;
    private String description;
    private String beforeImageUrl;
    private String afterImageUrl;

    public ImpactItem() {
        // Required for Firebase
    }

    public ImpactItem(String title, String description, String beforeImageUrl, String afterImageUrl) {
        this.title = title;
        this.description = description;
        this.beforeImageUrl = beforeImageUrl;
        this.afterImageUrl = afterImageUrl;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getBeforeImageUrl() { return beforeImageUrl; }
    public String getAfterImageUrl() { return afterImageUrl; }
}