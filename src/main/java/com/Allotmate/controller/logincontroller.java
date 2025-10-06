package com.Allotmate.controller;

import com.Allotmate.model.DataManager;
import com.Allotmate.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.util.Objects;

/**
 * Controller for the login-view.fxml screen.
 * Handles user input and authentication.
 */
public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Label loginMessageLabel;

    /**
     * Handles the action of clicking the login button.
     * @param event The action event.
     */
    @FXML
    public void handleLoginButtonAction(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            loginMessageLabel.setText("Please enter username and password.");
            return;
        }

        User user = DataManager.getInstance().authenticateUser(username, password);

        if (user != null) {
            loginMessageLabel.setText("Login Successful!");
            // Handoff to the dashboard
            openDashboard(user);
            // Close the login window
            closeCurrentWindow();
        } else {
            loginMessageLabel.setText("Invalid credentials. Please try again.");
        }
    }

    /**
     * Loads the student dashboard, passes the user data to its controller, and displays it.
     * @param user The authenticated user object.
     */
    private void openDashboard(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/com/allotmate/view/studentDashboard.fxml")));
            Parent root = loader.load();

            // Get the controller for the dashboard
            StudentDashboardController dashboardController = loader.getController();
            // Call the special method to pass the user data
            dashboardController.initData(user);

            Stage dashboardStage = new Stage();
            dashboardStage.setTitle("Allotmate - Student Dashboard");
            dashboardStage.setScene(new Scene(root, 600, 400));
            dashboardStage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Closes the current (login) window.
     */
    private void closeCurrentWindow() {
        Window window = loginButton.getScene().getWindow();
        if (window instanceof Stage) {
            ((Stage) window).close();
        }
    }
}
