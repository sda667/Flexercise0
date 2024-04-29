package view.exerciseView;

import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.util.List;

public class ExerciseFieldGroup {
    private final TextField exerciseNameTextField;
    private final TextField exerciseWorkedMusclesTextField;
    private final List<String> muscles;
    private final TextArea exerciseDescriptionTextArea;
    private final ComboBox<String> exerciseDifficultyComboBox;
    private final Label exerciseMusclesSelectedLabel;
    private final TextField setsTextField;
    private final TextField repsTextField;
    private final CheckBox timerCheckbox;
    private final TextField timeTextField;

    private ExerciseFieldGroup(Builder builder) {
        this.exerciseNameTextField = builder.exerciseNameTextField;
        this.exerciseWorkedMusclesTextField = builder.exerciseWorkedMusclesTextField;
        this.muscles = builder.muscles;
        this.exerciseDescriptionTextArea = builder.exerciseDescriptionTextArea;
        this.exerciseDifficultyComboBox = builder.exerciseDifficultyComboBox;
        this.exerciseMusclesSelectedLabel = builder.exerciseMusclesSelectedLabel;
        this.setsTextField = builder.setsTextField;
        this.repsTextField = builder.repsTextField;
        this.timerCheckbox = builder.timerCheckbox;
        this.timeTextField = builder.timeTextField;
    }

    // Getters pour chaque champ privé

    public static class Builder {
        private TextField exerciseNameTextField;
        private TextField exerciseWorkedMusclesTextField;
        private List<String> muscles;
        private TextArea exerciseDescriptionTextArea;
        private ComboBox<String> exerciseDifficultyComboBox;
        private Label exerciseMusclesSelectedLabel;
        private TextField setsTextField;
        private TextField repsTextField;
        private CheckBox timerCheckbox;
        private TextField timeTextField;

        public Builder withExerciseNameTextField(TextField exerciseNameTextField) {
            this.exerciseNameTextField = exerciseNameTextField;
            return this;
        }

        public Builder withExerciseWorkedMusclesTextField(TextField exerciseWorkedMusclesTextField) {
            this.exerciseWorkedMusclesTextField = exerciseWorkedMusclesTextField;
            return this;
        }

        public Builder withMuscles(List<String> muscles) {
            this.muscles = muscles;
            return this;
        }

        public Builder withExerciseDescriptionTextArea(TextArea exerciseDescriptionTextArea) {
            this.exerciseDescriptionTextArea = exerciseDescriptionTextArea;
            return this;
        }

        public Builder withExerciseDifficultyComboBox(ComboBox<String> exerciseDifficultyComboBox) {
            this.exerciseDifficultyComboBox = exerciseDifficultyComboBox;
            return this;
        }

        public Builder withExerciseMusclesSelectedLabel(Label exerciseMusclesSelectedLabel) {
            this.exerciseMusclesSelectedLabel = exerciseMusclesSelectedLabel;
            return this;
        }

        public Builder withSetsTextField(TextField setsTextField) {
            this.setsTextField = setsTextField;
            return this;
        }

        public Builder withRepsTextField(TextField repsTextField) {
            this.repsTextField = repsTextField;
            return this;
        }

        public Builder withTimerCheckbox(CheckBox timerCheckbox) {
            this.timerCheckbox = timerCheckbox;
            return this;
        }

        public Builder withTimeTextField(TextField timeTextField) {
            this.timeTextField = timeTextField;
            return this;
        }

        public ExerciseFieldGroup build() {
            return new ExerciseFieldGroup(this);
        }
    }

    public TextField getExerciseNameTextField() {
        return exerciseNameTextField;
    }

    public TextField getExerciseWorkedMusclesTextField() {
        return exerciseWorkedMusclesTextField;
    }

    public List<String> getMuscles() {
        return muscles;
    }

    public TextArea getExerciseDescriptionTextArea() {
        return exerciseDescriptionTextArea;
    }

    public ComboBox<String> getExerciseDifficultyComboBox() {
        return exerciseDifficultyComboBox;
    }

    public Label getExerciseMusclesSelectedLabel() {
        return exerciseMusclesSelectedLabel;
    }

    public TextField getSetsTextField() {
        return setsTextField;
    }

    public TextField getRepsTextField() {
        return repsTextField;
    }

    public CheckBox getTimerCheckbox() {
        return timerCheckbox;
    }

    public TextField getTimeTextField() {
        return timeTextField;
    }
}
