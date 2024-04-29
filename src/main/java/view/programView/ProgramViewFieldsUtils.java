package view.programView;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import view.ViewUtils;

/**
 * Utility class for ProgramView
 */
public class ProgramViewFieldsUtils {

    /**
     * Checks if all fields for new program creation are filled
     * @param programNameTextField TextField
     * @param programPauseTextField TextField
     * @param programDescriptionTextArea TextArea
     * @param programExerciseListLabel Label
     * @param programDifficultyComboBox ComboBox
     * @param programExerciseListComboBox ComboBox
     * @return boolean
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
     * @param programNameTextField TextField
     * @param programPauseTextField TextField
     * @param programDescriptionTextArea TextArea
     * @param programExerciseListLabel Label
     * @param programDifficultyComboBox ComboBox
     * @param programExerciseListComboBox ComboBox
     */
    public static void resetProgramFields(TextField programNameTextField, TextArea programDescriptionTextArea, ComboBox<String> programDifficultyComboBox, ComboBox<String> programExerciseListComboBox, Label programExerciseListLabel, TextField programPauseTextField) {
        ViewUtils.resetField(programNameTextField);
        ViewUtils.resetField(programDescriptionTextArea);
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListComboBox.setValue("");
        programExerciseListLabel.setText("");
        ViewUtils.resetField(programPauseTextField);
    }
}
