package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ExerciseViewBase {
    public TextField setsTextField;
    public TextField timeTextField;
    public TextField repsTextField;
    public CheckBox timerCheckbox;
    public Button exerciseModifyButton;
    @FXML
    protected Label exerciseMusclesSelected;
    @FXML
    protected GridPane exerciseGrid;
    @FXML
    protected VBox exerciseMenu;
    @FXML
    protected Label exerciseDetailsLabel;
    @FXML
    protected VBox newExercisePane;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextField exerciseWorkedMusclesTextField;
    @FXML
    protected TextArea exerciseDescriptionTextArea;
    @FXML
    protected ComboBox<String> exerciseDifficultyComboBox;
    @FXML
    protected ComboBox<String> programExerciseListComboBox;
    @FXML
    protected Label programExerciseListLabel;


    protected Exercise lastExerciseSelected;

    protected final List<Exercise> exercises = new ArrayList<>();
    protected final List<Program> programs = new ArrayList<>();
    protected String autoCompleteVariable = "";
    protected String musclesUsed;

    protected List<String> muscles = new ArrayList<>();
    protected int exerciseCurrentColumnIndex = 0;
    protected int exerciseCurrentRowIndex = 0;
    protected ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    public DisplayController.DisplayListener listener;

    public ExerciseViewBase() throws DatabaseException {
    }

    public void setListener(DisplayController.DisplayListener listener) {
        this.listener = listener;
    }

    /**
     * Reload exercise grid with all existing exercises
     */
    protected void updateExerciseGrid() throws DatabaseException {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        List<Exercise> excerice = exerciseDatabase.getExercises();

        for (Exercise exercice : excerice) {
            addExerciseToGrid(exercice);
        }
    }


    /**
     * Add an exercise to the grid in the exercise menu
     *
     * @param newExercise Exercise being added
     */
    protected void addExerciseToGrid(Exercise newExercise) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = new Button(newExercise.getName());
            newExerciseButton.setPrefWidth(100);
            newExerciseButton.setPrefHeight(100);

            newExerciseButton.setOnAction(e -> showExerciseDetails(newExercise));

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, this.exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, this.exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            exerciseCurrentColumnIndex++;
            if (exerciseCurrentColumnIndex >= 5) {
                exerciseCurrentColumnIndex = 0;
                exerciseCurrentRowIndex++;
            }
        }
    }


    /**
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    protected void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + selectedExercise.getMuscles() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty()+ "\n" +
                "Timer : " + selectedExercise.hasTimer()+ "\n" +
                "Time : " + selectedExercise.getTime()+ "\n" +
                "Sets : " + selectedExercise.getSets()+ "\n" +
                "Reps : " + selectedExercise.getReps())
        ;
        exerciseModifyButton.setVisible(true);
        lastExerciseSelected = selectedExercise;
    }

}


