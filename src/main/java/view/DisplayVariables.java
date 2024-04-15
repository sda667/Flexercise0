package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DisplayVariables {
    public ListView<String> exerciseListView;
    public TextField pauseTextField;
    public TextField setsTextField;
    public TextField timeTextField;
    public TextField repsTextField;
    public CheckBox timerCheckbox;
    public Button exerciseModifyButton;
    public Button programModifyButton;
    public VBox sessionMenu;
    public Label sessionDetailsLabel;
    public Button programStartButton;
    public MenuBar menuBar;
    public VBox statisticsMenu;
    public GridPane statisticGrid;
    public Label statisticDetailsLabel;
    @FXML
    protected ExerciseViewController exerciseViewController; //Controleur de la vue des exercices
    @FXML
    protected GridPane programGrid;
    @FXML
    protected Label exerciseMusclesSelected;
    @FXML
    protected GridPane exerciseGrid;
    @FXML
    protected VBox exerciseMenu;
    @FXML
    protected VBox programMenu;
    @FXML
    protected Label exerciseDetailsLabel;
    @FXML
    protected Label programDetailsLabel;
    @FXML
    protected VBox newExercisePane;
    @FXML
    protected VBox newProgramPane;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextField exerciseWorkedMusclesTextField;
    @FXML
    protected TextArea exerciseDescriptionTextArea;
    @FXML
    protected ComboBox<String> exerciseDifficultyComboBox;
    @FXML
    protected TextField programNameTextField;
    @FXML
    protected TextArea programDescriptionTextArea;
    @FXML
    protected ComboBox<String> programExerciseListComboBox;
    @FXML
    protected Label programExerciseListLabel;
    @FXML
    protected ComboBox<String> programDifficultyComboBox;


    protected Exercise lastExerciseSelected;
    protected Program lastProgramSelected;
    protected final List<Exercise> exercises = new ArrayList<>();
    protected final List<Program> programs = new ArrayList<>();
    protected String autoCompleteVariable = "";
    protected String musclesUsed;

    protected List<String> muscles = new ArrayList<>();
    protected int exerciseCurrentColumnIndex = 0;
    protected int exerciseCurrentRowIndex = 0;
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    protected ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected ProgramDatabase programDatabase = new ProgramDatabase();

    public DisplayController.DisplayListener listener;
    public void setListener(DisplayController.DisplayListener listener) {
        this.listener = listener;
    }

    public interface DisplayListener {
        void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException;

        void saveProgram(String programName, String programDescription, int programDifficulty, int pause, Label programExerciseListLabel) throws DatabaseException;
    }

    /**
     * Remove exercise and program details from interface
     */
    protected void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseDetailsLabel.setText("");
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

//        for (Exercise exercise : exercises){
//            addExerciseToGrid(exercise);
//        }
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


