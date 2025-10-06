package com.Allotmate.model;

public class User {
    private final String username;
    private final String password;
    private final String fullName;
    private final int rank;

    public User(String username, String password, String fullName, int rank) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.rank = rank;
    }

    // --- Getters ---
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public int getRank() {
        return rank;
    }
}
