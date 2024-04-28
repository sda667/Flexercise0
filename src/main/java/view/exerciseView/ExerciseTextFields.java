package view.exerciseView;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ExerciseTextFields {


    public TextField timeTextField;

    public TextField repsTextField;

    public TextField setsTextField;

    public TextField exerciseNameTextField;

    public TextField exerciseWorkedMusclesTextField;

    public TextArea exerciseDescriptionTextArea;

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

    public void setRepsTextField(TextField repsTextField) {
        this.repsTextField = repsTextField;
    }

    public TextField getTimeTextField() {
        return timeTextField;
    }

    public void setTimeTextField(TextField timeTextField) {
        this.timeTextField = timeTextField;
    }

    public TextField getSetsTextField() {
        return setsTextField;
    }

    public void setSetsTextField(TextField setsTextField) {
        this.setsTextField = setsTextField;
    }

    public TextField getExerciseWorkedMusclesTextField() {
        return exerciseWorkedMusclesTextField;
    }

    public void setExerciseWorkedMusclesTextField(TextField exerciseWorkedMusclesTextField) {
        this.exerciseWorkedMusclesTextField = exerciseWorkedMusclesTextField;
    }

    public TextField getExerciseNameTextField() {
        return exerciseNameTextField;
    }

    public void setExerciseNameTextField(TextField exerciseNameTextField) {
        this.exerciseNameTextField = exerciseNameTextField;
    }

    public TextArea getExerciseDescriptionTextArea() {
        return exerciseDescriptionTextArea;
    }

    public void setExerciseDescriptionTextArea(TextArea exerciseDescriptionTextArea) {
        this.exerciseDescriptionTextArea = exerciseDescriptionTextArea;
    }

}
