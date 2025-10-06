package com.Allotmate.model;


/**
 * Represents a specific branch within a college.
 * Overrides toString() to display the branch name in a ComboBox.
 */
public class Branch {
    private final String id;
    private final String collegeId;
    private final String name;
    private final int cutoffRank;

    public Branch(String id, String collegeId, String name, int cutoffRank) {
        this.id = id;
        this.collegeId = collegeId;
        this.name = name;
        this.cutoffRank = cutoffRank;
    }

    // --- Getters ---
    public String getId() {
        return id;
    }

    public String getCollegeId() {
        return collegeId;
    }

    public String getName() {
        return name;
    }

    public int getCutoffRank() {
        return cutoffRank;
    }

    /**
     * This is crucial for displaying the branch name in the JavaFX ComboBox.
     * @return The name of the branch.
     */
    @Override
    public String toString() {
        return name;
    }
}
