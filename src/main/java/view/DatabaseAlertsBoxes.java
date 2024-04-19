package view;

import javafx.scene.control.Alert;

/**
 * Class used to show error alerts to the user when an exception happens.
 * Used by {@link controller.DatabaseException}
 */
public class DatabaseAlertsBoxes {
    /**
     * Used during exception handling to display an error message to the user.
     * @param message message displayed to user when error happens
     */
    public  void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("A database error occured");
        alert.setContentText(message);
        alert.showAndWait();
    }
}


