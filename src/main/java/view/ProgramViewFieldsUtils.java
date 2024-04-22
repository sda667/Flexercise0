package view;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ProgramViewFieldsUtils {
    /**
     * Checks if all fields for new program creation are filled
     *
     * @return true if any fields is empty, false otherwise
     */
    public static boolean isAnyProgramFieldEmpty(TextField programNameTextField, TextField programPauseTextField, TextArea programDescriptionTextArea, Label programExerciseListLabel, ComboBox<String> programDifficultyComboBox, ComboBox<String> programExerciseListComboBox) {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programNameTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programPauseTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programDescriptionTextArea);
        isAnyFieldEmpty |= ViewUtils.isLabelEmpty(programExerciseListLabel, programExerciseListComboBox);
        isAnyFieldEmpty |= ViewUtils.isComboEmpty(programDifficultyComboBox);
        return isAnyFieldEmpty;
    }
    /**
     * Reset all previous inputs for a clean interface in the program menu
     */
    public static void resetProgramFields(TextField programNameTextField, TextArea programDescriptionTextArea, ComboBox<String> programDifficultyComboBox, ComboBox<String> programExerciseListComboBox, Label programExerciseListLabel, TextField programPauseTextField) {
        resetField(programNameTextField);
        resetField(programDescriptionTextArea);
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListComboBox.setValue("");
        programExerciseListLabel.setText("");
        resetField(programPauseTextField);
    }
    private static void resetField(TextField field) {
        field.setText("");
        field.setStyle("");
    }
    private static void resetField(TextArea area) {
        area.setText("");
        area.setStyle("");
    }
}
