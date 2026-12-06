package com.example.justInvest;

public class Problem3a {
    private String username;
    private String password;

    public Problem3a() {

    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username == null ? null : username.strip();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}