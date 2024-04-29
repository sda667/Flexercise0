package view.exerciseView;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

/**
 * Record used to store the fields of the exercise view
 * @param exerciseNameTextField TextField
 * @param exerciseWorkedMusclesTextField TextField
 * @param exerciseDescriptionTextArea TextArea
 * @param setsTextField TextField
 * @param repsTextField TextField
 * @param timeTextField TextField
 */
public record ExerciseViewRecord(TextField exerciseNameTextField, TextField exerciseWorkedMusclesTextField,
                                 TextArea exerciseDescriptionTextArea, TextField setsTextField, TextField repsTextField,
                                 TextField timeTextField) {
}