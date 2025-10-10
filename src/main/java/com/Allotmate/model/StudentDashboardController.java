import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;

public class StudentDashboardController {

    @FXML private TextField rankField;
    @FXML private TableView<College> resultsTable;
    @FXML private TableColumn<College, String> collegeCol;
    @FXML private TableColumn<College, String> branchCol;
    @FXML private TableColumn<College, Integer> cutoffCol;

    private PredictionEngine predictionEngine;

    public void initialize() {
        // setup columns
        collegeCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getName()));
        branchCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getBranch()));
        cutoffCol.setCellValueFactory(c -> new javafx.beans.property.SimpleIntegerProperty(c.getValue().getCutoffRank()).asObject());

        // temporary data setup
        DataManager dataManager = new DataManager();
        predictionEngine = new PredictionEngine(dataManager.getAllColleges());
    }

    @FXML
    private void handlePredict() {
        try {
            int rank = Integer.parseInt(rankField.getText());
            var results = predictionEngine.predictColleges(rank);
            resultsTable.setItems(FXCollections.observableArrayList(results));
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter a valid number for rank.");
            alert.showAndWait();
        }
    }
}
