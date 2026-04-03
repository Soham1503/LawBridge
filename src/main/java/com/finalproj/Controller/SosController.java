package com.finalproj.Controller;

public class SosController {

    public void triggerEmergencyAlert(String location) {
        // Example action: notify authorities or log SOS request
        System.out.println("⚠ Emergency Alert Triggered at: " + location);
        // You could also integrate email/SMS alert logic here
    }

    public void logSOSRequest(String userId, String type) {
        // Save emergency details into the database
        System.out.println("Logging SOS for user: " + userId + ", Type: " + type);
    }
}