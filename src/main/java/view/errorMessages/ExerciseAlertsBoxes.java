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
     * Display error message when exercise image has an incorrect path
     */
    public static void exerciseImageMissing() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText("Default image not found");
        alert.setContentText("Couldn't load exercise image path.");
        alert.showAndWait();
    }

    /**
     * Display error message when exercise couldn't be saved
     */
    public static void exerciseSaveError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText("Error while saving exercise");
        alert.setContentText("There was an error while trying to save the exercise in the database.");
        alert.showAndWait();
    }

    /**
     * Display error message when muscle list couldn't be loaded
     */
    public static void muscleListError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(DEFAULT_ERROR_TITLE);
        alert.setHeaderText("Error while loading muscle list");
        alert.setContentText("There was an error while trying to load the muscle list for exercise creation.");
        alert.showAndWait();
    }
}
