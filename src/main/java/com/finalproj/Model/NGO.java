package com.finalproj.Model;

public class NGO {
    private int id;
    private String name;
    private String email;
   // private String location;
    private String pincode;
    private String year_of ;
    private String helpline_no;
    private String adress;
    private String history;

    public NGO(){
        
    }
    public NGO(int id, String name, String email, String pincode, String adress , String history ,String helpline_no ,String year_of) {
        this.id = id;
        this.name = name;
        this.email = email;
       // this.location = location;
        this.pincode = pincode;
        this.adress = adress;
        this.history =history;
        this.helpline_no = helpline_no;
        this.year_of = year_of;
        System.out.println(this.name);
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getYear_of() {
        return year_of;
    }

    public void setYear_of(String year_of) {
        this.year_of = year_of;
    }

    public String getHelpline_no() {
        return helpline_no;
    }

    public void setHelpline_no(String helpline_no) {
        this.helpline_no = helpline_no;
    }

    public String getAdress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getHistory() {
        return history;
    }

    @Override
    public String toString() {
        return "NGO [id=" + id + ", name=" + name + ", email=" + email + ", pincode=" + pincode + ", year_of=" + year_of
                + ", helpline_no=" + helpline_no + ", adress=" + adress + ", history=" + history + "]";
    }

    public void setHistory(String history) {
        this.history = history;
    }

    
}