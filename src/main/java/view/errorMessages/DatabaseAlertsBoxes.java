package view.errorMessages;

import javafx.scene.control.Alert;

/**
 * Class used to show error alerts to the user when an exception happens.
 * Used by {@link controller.DatabaseException}
 */
public class DatabaseAlertsBoxes {

    private DatabaseAlertsBoxes(){}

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
     */
    public static void customDatabaseAccessError(String message) {
        displayAlertBox(DEFAULT_ERROR_TITLE, message);
    }

    /**
     * Used during exception handling to display a default error message to the user.
     */
    public static void defaultDatabaseAccessError() {
        DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to access the database. "
                + RELOAD_WARNING_MESSAGE);
    }


    /**
     * Display error message when exercise names couldn't be loaded
     */
    public static void exerciseNamesError() {
        displayAlertBox("Error while loading exercise names",
                "There was an error while trying to load the list of the names of all saved exercises from the database."
                        + RELOAD_WARNING_MESSAGE);
    }

    /**
     * Display error message when muscle list couldn't be loaded
     */
    public static void muscleListError() {
        displayAlertBox("Error while loading muscle list",
                "There was an error while trying to load the muscle list for exercise creation."
                        + RELOAD_WARNING_MESSAGE);
    }

    /**
     * Display error message when exercise couldn't be saved
     */
    public static void exerciseSaveError() {
        displayAlertBox("Error while saving exercise",
                "There was an error while trying to save the exercise in the database.");
    }

    /**
     * Display error message when exercise image has an incorrect path
     */
    public static void exerciseDefaultImageMissing() {
        displayAlertBox("Exercise default image not found",
                "Couldn't load path to default exercise image.");
    }

    /**
     * Display error message when exercise image has an incorrect path
     */
    public static void exerciseImageMissing() {
        displayAlertBox("Exercise image not found",
                "Couldn't load exercise image path.");
    }

    /**
     * Display error message when exercise names can't be loaded
     */
    public static void exerciseByNameError() {
        displayAlertBox("Exercise couldn't be loaded",
                "There was an error while trying to load the exercise from the database."
                        + RELOAD_WARNING_MESSAGE);
    }

    /**
     * Display error message when program names can't be loaded
     */
    public static void programNamesError() {
        displayAlertBox("Error while loading programs",
                "There was an error while trying to load the names of the programs saved in the database."
                        + RELOAD_WARNING_MESSAGE);
    }

    /**
     * Display error message when program can't be saved
     */
    public static void programSaveError() {
        displayAlertBox("Error while saving program",
                "There was an error while trying to save the program to the database.");
    }

    /**
     * Display error message when program can't be deleted
     */
    public static void programDeleteError() {
        displayAlertBox("Error while deleting program",
                "There was an error while trying to delete the program from the database.");
    }

    /**
     * Display error message when program names can't be loaded
     */
    public static void programByNameError() {
        displayAlertBox("Program couldn't be loaded",
                "There was an error while trying to load the program from the database."
                        + RELOAD_WARNING_MESSAGE);
    }
}