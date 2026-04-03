package com.finalproj.Model;

public class Query {
    private String user;
    private String lawyer;
    private String content;

    public Query(String user, String lawyer, String content) {
        this.user = user;
        this.lawyer = lawyer;
        this.content = content;
    }

    // Getters and Setters
    public String getUser() { return user; }
    public void setUser(String user) { this.user = user; }

    public String getLawyer() { return lawyer; }
    public void setLawyer(String lawyer) { this.lawyer = lawyer; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}