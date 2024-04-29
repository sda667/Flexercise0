package view.errorMessages;

import javafx.scene.control.Alert;

/**
 * Class used to display error messages related to exercises
 * Used by {@link controller.ExerciseController}
 */
public class ExerciseAlertsBoxes {

    /**
     * Private default constructor to hide the public one
     */
    private ExerciseAlertsBoxes(){}
    private static final String DEFAULT_ERROR_TITLE = "Error";

    /**
     * Displays the customized AlertBox
     * @param header Header of AlertBox
     * @param content Main text content of AlertBox
     */
    private static void displayAlertBox(String header, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

    /**
     * Display error message when exercise image has an incorrect path
     */
    public static void exerciseImageMissing() {
        displayAlertBox("Default image not found",
                "Couldn't load exercise image path.");
    }

    /**
     * Display error message when exercise couldn't be saved
     */
    public static void exerciseSaveError() {
        displayAlertBox("Error while saving exercise",
                "There was an error while trying to save the exercise in the database.");
    }

    /**
     * Display error message when muscle list couldn't be loaded
     */
    public static void muscleListError() {
        displayAlertBox("Error while loading muscle list",
                "There was an error while trying to load the muscle list for exercise creation.");
    }
}
