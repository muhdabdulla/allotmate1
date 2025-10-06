package com.Allotmate.controller;

import com.Allotmate.model.Branch;
import com.Allotmate.model.College;
import com.Allotmate.model.DataManager;
import com.Allotmate.model.PredictionEngine;
import com.Allotmate.model.Result;
import com.Allotmate.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

/**
 * Controller for the student-dashboard.fxml screen.
 * Manages user interaction with the dashboard.
 */
public class StudentDashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private ComboBox<College> collegeComboBox;

    @FXML
    private ComboBox<Branch> branchComboBox;

    @FXML
    private Button checkButton;

    @FXML
    private Label resultLabel;

    // To hold the logged-in user's data
    private User currentUser;

    /**
     * This method is called automatically after the FXML file has been loaded.
     */
    @FXML
    public void initialize() {
        // Populate the college dropdown as soon as the view is loaded
        collegeComboBox.getItems().setAll(DataManager.getInstance().getAllColleges());

        // Initially disable the branch dropdown and check button
        branchComboBox.setDisable(true);
        checkButton.setDisable(true);
    }

    /**
     * A special method to receive data from the LoginController.
     * @param user The logged-in user.
     */
    public void initData(User user) {
        this.currentUser = user;
        welcomeLabel.setText("Welcome, " + currentUser.getFullName() + "! (Rank: " + currentUser.getRank() + ")");
    }

    /**
     * Handles the event when a user selects a college from the ComboBox.
     */
    @FXML
    public void onCollegeSelected() {
        College selectedCollege = collegeComboBox.getValue();
        if (selectedCollege != null) {
            // Clear previous branch options and result
            branchComboBox.getItems().clear();
            resultLabel.setText("");

            // Populate the branch dropdown with branches for the selected college
            branchComboBox.getItems().setAll(DataManager.getInstance().getBranchesForCollege(selectedCollege.getId()));

            // Enable the branch dropdown
            branchComboBox.setDisable(false);
            checkButton.setDisable(true); // Keep check button disabled until a branch is also selected
        }
    }

    /**
     * Handles the event when a user selects a branch.
     */
    @FXML
    public void onBranchSelected() {
        Branch selectedBranch = branchComboBox.getValue();
        if (selectedBranch != null) {
            checkButton.setDisable(false); // Enable the check button
            resultLabel.setText("");
        }
    }


    /**
     * Handles the "Check Allotment" button click.
     */
    @FXML
    public void handlePredictButtonAction() {
        Branch selectedBranch = branchComboBox.getValue();

        if (currentUser == null || selectedBranch == null) {
            resultLabel.setText("Please select a college and a branch.");
            return;
        }

        // Call the prediction engine
        Result predictionResult = PredictionEngine.checkAllotment(currentUser, selectedBranch);

        // Update the UI with the result
        updateResultLabel(predictionResult);
    }

    /**
     * Updates the result label with text and color based on the prediction.
     * @param result The prediction result.
     */
    private void updateResultLabel(Result result) {
        String message;
        String style;

        switch (result) {
            case HIGH_CHANCE:
                message = "High Chance of Allotment!";
                style = "-fx-text-fill: green; -fx-font-weight: bold;";
                break;
            case MEDIUM_CHANCE:
                message = "Medium Chance. You are close!";
                style = "-fx-text-fill: orange; -fx-font-weight: bold;";
                break;
            case LOW_CHANCE:
                message = "Low Chance. It might be difficult.";
                style = "-fx-text-fill: #b5651d; -fx-font-weight: bold;";
                break;
            case NO_CHANCE:
            default:
                message = "No Chance of Allotment based on previous data.";
                style = "-fx-text-fill: red; -fx-font-weight: bold;";
                break;
        }
        resultLabel.setText(message);
        resultLabel.setStyle(style);
    }
}
