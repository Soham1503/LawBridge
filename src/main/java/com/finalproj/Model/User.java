package com.finalproj.Model;

import javafx.scene.control.ComboBox;

public class User {
    private String fullName;
    private String email;
    private String phone;
    private String address;
    public String chooseCase;
    private String date;
    private String time;
    private String suspectinfo;
    private String description;
    private String location;
    private String evidence;

    // public User(String fullName, String email, String phone, String address, String caseBox,String date, String time, String location ,String description ,String suspectinfo,String evidence) {
    //     this.fullName = fullName;
    //     this.email = email;
    //     this.phone = phone;
    //     this.address = address;
    //     this.chooseCase = caseBox;
    //     this.date = date;
    //     this.time = time;
    //     this.location = location;
    //     this.description = description;
    //     this.suspectinfo = suspectinfo;
    //     this.evidence = evidence;
    // }

    // // Getters and Setters
    // public int getId() { return id; }
    // public void setId(int id) { this.id = id; }

    public User(String fullName, String email, String phone, String address, String chooseCase, String date,
            String time, String suspectinfo, String description, String location, String evidence) {
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.chooseCase = chooseCase;
        this.date = date;
        this.time = time;
        this.suspectinfo = suspectinfo;
        this.description = description;
        this.location = location;
        this.evidence = evidence;
    }

    public User(){}
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getChooseCase() {
        return chooseCase;
    }

    public void setChooseCase(String chooseCase) {
        this.chooseCase = chooseCase;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getSuspectinfo() {
        return suspectinfo;
    }

    public void setSuspectinfo(String suspectinfo) {
        this.suspectinfo = suspectinfo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getEvidence() {
        return evidence;
    }

    public void setEvidence(String evidence) {
        this.evidence = evidence;
    }
    
}