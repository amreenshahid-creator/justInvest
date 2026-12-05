package com.example.justInvest;

public class PasswordRecord {
    private final String username;
    private final Role role;
    private final int iterationCount;
    private final String salt;
    private final String hash;

    public PasswordRecord(String username, Role role, int iterationCount, String salt, String hash) {
        this.username = username;
        this.role = role;
        this.iterationCount = iterationCount;
        this.salt = salt;
        this.hash = hash;
    }

    public String getUsername() {
        return username;
    }

    public Role getRole() {
        return role;
    }

    public int getIterationCount() {
        return iterationCount;
    }

    public String getSalt() {
        return salt;
    }

    public String getHash() {
        return hash;
    }
}