package com.Allotmate.model;

/**
 * Represents a college.
 * Overrides toString() to display the college name nicely in a ComboBox.
 */
public class College {
    private final String id;
    private final String name;

    public College(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // --- Getters ---
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    /**
     * This is crucial for displaying the college name in the JavaFX ComboBox.
     * @return The name of the college.
     */
    @Override
    public String toString() {
        return name;
    }
}
