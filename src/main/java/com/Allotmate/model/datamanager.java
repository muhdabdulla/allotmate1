package com.Allotmate.model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages all application data.
 * This class follows the Singleton pattern to ensure only one instance exists.
 * It loads all data from colleges.csv into memory on startup.
 */
public class DataManager {

    // Singleton instance
    private static final DataManager instance = new DataManager();

    // Data storage
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, College> colleges = new HashMap<>();
    private final Map<String, List<Branch>> branchesByCollegeId = new HashMap<>();

    /**
     * Private constructor to prevent direct instantiation.
     * This is where the CSV file is read.
     */
    private DataManager() {
        loadDataFromCSV();
    }

    /**
     * Provides access to the single instance of DataManager.
     * @return The singleton instance.
     */
    public static DataManager getInstance() {
        return instance;
    }

    /**
     * Reads the colleges.csv file and populates the data maps.
     */
    private void loadDataFromCSV() {
        // The path is relative to the resources folder for this class.
        String csvFile = "colleges.csv";
        try (InputStream is = getClass().getResourceAsStream(csvFile);
             BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

            String line;
            while ((line = br.readLine()) != null) {
                // Skip empty lines or comments
                if (line.trim().isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split(",");
                String type = parts[0];

                switch (type) {
                    case "USER":
                        // Format: USER,username,password,FullName,rank
                        User user = new User(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]));
                        users.put(user.getUsername(), user);
                        break;
                    case "COLLEGE":
                        // Format: COLLEGE,id,name
                        College college = new College(parts[1], parts[2]);
                        colleges.put(college.getId(), college);
                        break;
                    case "BRANCH":
                        // Format: BRANCH,id,collegeId,name,cutoffRank
                        Branch branch = new Branch(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]));
                        // Add the branch to the list for its corresponding college
                        branchesByCollegeId.computeIfAbsent(branch.getCollegeId(), k -> new ArrayList<>()).add(branch);
                        break;
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading data from CSV: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Authenticates a user against the loaded data.
     * @param username The username to check.
     * @param password The password to check.
     * @return The User object if authentication is successful, otherwise null.
     */
    public User authenticateUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    /**
     * Gets a list of all colleges.
     * @return A list of all College objects.
     */
    public List<College> getAllColleges() {
        return new ArrayList<>(colleges.values());
    }

    /**
     * Gets a list of branches for a specific college.
     * @param collegeId The ID of the college.
     * @return A list of Branch objects for the given college.
     */
    public List<Branch> getBranchesForCollege(String collegeId) {
        return branchesByCollegeId.getOrDefault(collegeId, Collections.emptyList());
    }
}
