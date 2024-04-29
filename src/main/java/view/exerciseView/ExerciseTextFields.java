package view.exerciseView;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ExerciseTextFields {

    private TextField timeTextField;

    private TextField repsTextField;

    private TextField setsTextField;

    private TextField exerciseNameTextField;

    private TextField exerciseWorkedMusclesTextField;

    private TextArea exerciseDescriptionTextArea;

    public ExerciseTextFields(TextField exerciseNameTextField,TextField exerciseWorkedMusclesTextField, TextArea exerciseDescriptionTextArea, TextField setsTextField,TextField repsTextField, TextField timeTextField ){
        this.exerciseNameTextField = exerciseNameTextField;
        this.exerciseDescriptionTextArea = exerciseDescriptionTextArea;
        this.setsTextField = setsTextField;
        this.repsTextField = repsTextField;
        this.timeTextField = timeTextField;
        this.exerciseWorkedMusclesTextField = exerciseWorkedMusclesTextField;
    }

    public TextField getRepsTextField() {
        return repsTextField;
    }

    public TextField getTimeTextField() {
        return timeTextField;
    }

    public TextField getSetsTextField() {
        return setsTextField;
    }

    public TextField getExerciseWorkedMusclesTextField() {
        return exerciseWorkedMusclesTextField;
    }

    public TextField getExerciseNameTextField() {
        return exerciseNameTextField;
    }

    public TextArea getExerciseDescriptionTextArea() {
        return exerciseDescriptionTextArea;
    }
}