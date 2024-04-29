package view.exerciseView;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
public record ExerciseViewRecord(TextField exerciseNameTextField, TextField exerciseWorkedMusclesTextField,
                                 TextArea exerciseDescriptionTextArea, TextField setsTextField, TextField repsTextField,
                                 TextField timeTextField) {
}