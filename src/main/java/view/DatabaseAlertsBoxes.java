package view;

import javafx.scene.control.Alert;

public class DatabaseAlertsBoxes {
    public  void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("A database error occured");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
