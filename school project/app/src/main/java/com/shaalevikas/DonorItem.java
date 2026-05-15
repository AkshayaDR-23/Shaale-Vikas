package com.shaalevikas;

public class DonorItem {
    private String name;
    private String donation;
    private String date;

    public DonorItem(String name, String donation, String date) {
        this.name = name;
        this.donation = donation;
        this.date = date;
    }

    // Getters
    public String getName() { return name; }
    public String getDonation() { return donation; }
    public String getDate() { return date; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setDonation(String donation) { this.donation = donation; }
    public void setDate(String date) { this.date = date; }
}