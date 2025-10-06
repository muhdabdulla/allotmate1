package com.Allotmate;

import com.Allotmate.model.DataManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

/**
 * The main entry point for the Allotmate JavaFX application.
 * Its only job is to launch the JavaFX system and show the initial login screen.
 */
public class Main extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // As soon as the application starts, this will trigger the DataManager's static block,
        // which in turn calls the constructor and loads all the data.
        DataManager.getInstance();

        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/allotmate/view/loginpage.fxml")));
        primaryStage.setTitle("Allotmate - Login");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
