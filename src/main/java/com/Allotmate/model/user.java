package com.Allotmate.model;

/**
 * A simple data class to hold information about a student user.
 */
public class User {
    private final int id;
    private final String username;
    private final String password;
    private final int rank;

    public User(int id, String username, String password, int rank) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.rank = rank;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getRank() {
        return rank;
    }
}

