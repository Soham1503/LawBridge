package com.finalproj.Model;

import java.sql.Connection;

public class Lawyer {
    private int id;
    private String Fullname;
    private String email;
    private String phone;
    private String address;
    private String pincode;
    private String llb_;
    private String bar_sco;
    private String area_expertise;
    private String experience;
    private String cases;

    public Lawyer() {
        
    }


    public Lawyer(int id, String fullname, String email, String phone, String address, String pincode, String llb_,
            String bar_sco, String area_expertise, String experience, String cases) {
        this.id = id;
        this.Fullname = fullname;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.pincode = pincode;
        this.llb_ = llb_;
        this.bar_sco = bar_sco;
        this.area_expertise = area_expertise;
        this.experience = experience;
        this.cases = cases;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getFullname() {
        return Fullname;
    }


    public void setFullname(String fullname) {
        this.Fullname = fullname;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhone() {
        return phone;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String getAddress() {
        return address;
    }


    public void setAddress(String address) {
        this.address = address;
    }


    public String getPincode() {
        return pincode;
    }


    public void setPincode(String pincode) {
        this.pincode = pincode;
    }


    public String getLlb_() {
        return llb_;
    }


    public void setLlb_(String llb_) {
        this.llb_ = llb_;
    }


    public String getBar_sco() {
        return bar_sco;
    }


    public void setBar_sco(String bar_sco) {
        this.bar_sco = bar_sco;
    }


    public String getArea_expertise() {
        return area_expertise;
    }


    public void setArea_expertise(String area_expertise) {
        this.area_expertise = area_expertise;
    }


    public String getExperience() {
        return experience;
    }


    public void setExperience(String experience) {
        this.experience = experience;
    }


    public String getCases() {
        return cases;
    }


    public void setCases(String cases) {
        this.cases = cases;
    }    
}