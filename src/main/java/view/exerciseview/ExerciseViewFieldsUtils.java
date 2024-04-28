package view.exerciseview;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import view.ViewUtils;

import java.util.List;

public class ExerciseViewFieldsUtils {
    // Private constructor to prevent instantiation
    private ExerciseViewFieldsUtils() {
        throw new IllegalStateException("Utility class");
    }
    /**
     * Checks if all fields for new exercise creation are filled
     *
     * @return true if any field is empty, false otherwise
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
     */
    public static void resetExerciseFields(TextField exerciseNameTextField, TextField exerciseWorkedMusclesTextField, List<String> muscles, TextArea exerciseDescriptionTextArea, ComboBox<String> exerciseDifficultyComboBox, Label exerciseMusclesSelected, String musclesUsed, TextField setsTextField, TextField repsTextField, CheckBox timerCheckbox, TextField timeTextField) {
        ViewUtils.resetField(exerciseNameTextField);
        exerciseWorkedMusclesTextField.clear();
        exerciseWorkedMusclesTextField.setStyle("");
        muscles.clear();
        ViewUtils.resetField(exerciseDescriptionTextArea);
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        exerciseDifficultyComboBox.setStyle("");
        exerciseMusclesSelected.setText("");
        repsTextField.setText("");
        setsTextField.setText("");
        timerCheckbox.setSelected(false);
        timeTextField.setText("");
        timeTextField.setDisable(true);

    }
}
