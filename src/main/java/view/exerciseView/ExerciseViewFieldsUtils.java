package view.exerciseView;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import view.ViewUtils;

import java.util.List;

/**
 * Utility class for ExerciseView
 */
public class ExerciseViewFieldsUtils {

    // Private constructor to prevent instantiation
    private ExerciseViewFieldsUtils() {
        throw new IllegalStateException("Utility class");
    }


    /**
     * Checks if all fields for new exercise creation are filled
     * @param exerciseNameTextField TextField
     * @param exerciseDescriptionTextArea TextArea
     * @param exerciseDifficultyComboBox ComboBox
     * @param timerCheckbox CheckBox
     * @param timeTextField TextField
     * @param setsTextField TextField
     * @param repsTextField TextField
     * @return boolean
     */
    @FXML
    public static boolean isAnyExerciseFieldEmpty(TextField exerciseNameTextField, TextArea exerciseDescriptionTextArea, ComboBox<String> exerciseDifficultyComboBox, CheckBox timerCheckbox, TextField timeTextField, TextField setsTextField, TextField repsTextField) {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(exerciseNameTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(exerciseDescriptionTextArea);
        isAnyFieldEmpty |= ViewUtils.isComboEmpty(exerciseDifficultyComboBox);
        if (timerCheckbox.isSelected()) {
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(timeTextField);
        } else {
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(setsTextField);
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(repsTextField);
        }
        return isAnyFieldEmpty;
    }

    /**
     * Reset all previous inputs for a clean interface in the exercise menu
     * @param exerciseTextFields TextField
     * @param muscles List
     * @param exerciseDifficultyComboBox ComboBox
     * @param exerciseMusclesSelected Label
     * @param timerCheckbox CheckBox
     */
    public static void resetExerciseFields(ExerciseViewRecord exerciseTextFields, List<String> muscles, ComboBox<String> exerciseDifficultyComboBox, Label exerciseMusclesSelected, CheckBox timerCheckbox) {
        ViewUtils.resetField(exerciseTextFields.exerciseNameTextField());
        exerciseTextFields.exerciseWorkedMusclesTextField().clear();
        exerciseTextFields.exerciseWorkedMusclesTextField().setStyle("");
        muscles.clear();
        ViewUtils.resetField(exerciseTextFields.exerciseDescriptionTextArea());
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        exerciseDifficultyComboBox.setStyle("");
        exerciseMusclesSelected.setText("");
        exerciseTextFields.repsTextField().setText("");
        exerciseTextFields.setsTextField().setText("");
        timerCheckbox.setSelected(false);
        exerciseTextFields.timeTextField().setText("");
        exerciseTextFields.timeTextField().setDisable(true);
    }
}