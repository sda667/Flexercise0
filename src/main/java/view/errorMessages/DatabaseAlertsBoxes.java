package view.errorMessages;

import javafx.scene.control.Alert;

/**
 * Class used to show error alerts to the user when an exception happens.
 * Used by {@link controller.DatabaseException}
 */
public class DatabaseAlertsBoxes {

    private static final String DEFAULT_ERROR_TITLE = "Error";

    /**
     * Used during exception handling to display a custom error message to the user.
     * @param message message displayed to user when error happens
     */
    public static void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText("A database error occurred");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Used during exception handling to display a custom error message to the user.
     */
    public static void databaseAccessError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText("A database error occurred");
        alert.setContentText("There was an error while trying to access the database. " +
                "You may need to restart the program to ensure correct functionality. " +
                "If the problem persists, please contact the developers.");
        alert.showAndWait();
    }
}