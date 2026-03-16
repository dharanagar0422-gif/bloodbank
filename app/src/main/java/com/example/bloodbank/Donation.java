package com.example.bloodbank;

public class Donation {
    private String date;
    private String location;

    public Donation(String date, String location) {
        this.date = date;
        this.location = location;
    }

    public String getDate() { return date; }
    public String getLocation() { return location; }
}