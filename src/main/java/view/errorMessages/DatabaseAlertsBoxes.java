package view.errorMessages;

import javafx.scene.control.Alert;

/**
 * Class used to show error alerts to the user when an exception happens.
 * Used by {@link controller.DatabaseException}
 */
public class DatabaseAlertsBoxes {

    private DatabaseAlertsBoxes(){} //Explicit constructor

    private static final String DEFAULT_ERROR_TITLE = "Error";
    public static final String RELOAD_WARNING_MESSAGE =
            "\nYou may need to restart the application to ensure correct functionality. " +
            "If the problem persists, please contact the developers.";

    /**
     * Displays the customized AlertBox
     * @param header Header of AlertBox
     * @param content Main text content of AlertBox
     */
    public static void displayAlertBox(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Used during exception handling to display a custom error message to the user.
     * @param message message displayed to user when error happens
     * @param criticalErrorWarning whether to show an additional error message for critical errors
     */
    public static void customDatabaseAccessError(String message, boolean criticalErrorWarning) {
        if (criticalErrorWarning) {
            displayAlertBox(DEFAULT_ERROR_TITLE, message + RELOAD_WARNING_MESSAGE);
        } else {
            displayAlertBox(DEFAULT_ERROR_TITLE, message);
        }
    }

    /**
     * Used during exception handling to display a default error message to the user.
     */
    public static void defaultDatabaseAccessError() {
        DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to access the database. ", true);
    }
}