package com.Allotmate.model;

/**
 * A simple data class to hold information about a college.
 */
public class College {
    private final int id;
    private final String name;

    public College(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // This is important for displaying the college name in the ComboBox.
    @Override
    public String toString() {
        return name;
    }
}

