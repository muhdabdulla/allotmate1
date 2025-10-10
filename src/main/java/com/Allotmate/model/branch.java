package com.Allotmate.model;

/**
 * A simple data class to hold information about an engineering branch.
 */
public class Branch {
    private final int id;
    private final String name;
    private final int cutoffRank;
    private final int collegeId; // To link this branch to a College

    public Branch(int id, String name, int cutoffRank, int collegeId) {
        this.id = id;
        this.name = name;
        this.cutoffRank = cutoffRank;
        this.collegeId = collegeId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getCutoffRank() {
        return cutoffRank;
    }

    public int getCollegeId() {
        return collegeId;
    }

    // This is important for displaying the branch name in the ComboBox.
    @Override
    public String toString() {
        return name;
    }
}

