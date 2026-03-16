package com.example.bloodbank;

public class BloodRequest {
    private String requesterName;
    private String bloodGroup;
    private int unitsNeeded;
    private String contactInfo;

    public BloodRequest(String requesterName, String bloodGroup, int unitsNeeded, String contactInfo) {
        this.requesterName = requesterName;
        this.bloodGroup = bloodGroup;
        this.unitsNeeded = unitsNeeded;
        this.contactInfo = contactInfo;
    }

    public String getRequesterName() { return requesterName; }
    public String getBloodGroup() { return bloodGroup; }
    public int getUnitsNeeded() { return unitsNeeded; }
    public String getContactInfo() { return contactInfo; }
}