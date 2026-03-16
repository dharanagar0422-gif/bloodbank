package com.example.bloodbank;

public class Donor {
    private String fullName;
    private String bloodGroup;
    private String email;
    private String location;
    private String phone;

    public Donor(String fullName, String bloodGroup, String email, String location, String phone) {
        this.fullName = fullName;
        this.bloodGroup = bloodGroup;
        this.email = email;
        this.location = location;
        this.phone = phone;
    }

    public String getFullName() { return fullName; }
    public String getBloodGroup() { return bloodGroup; }
    public String getEmail() { return email; }
    public String getLocation() { return location; }
    public String getPhone() { return phone; }
}