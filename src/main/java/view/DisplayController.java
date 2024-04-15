package view;

import controller.DatabaseException;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Exercise;
import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.*;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class DisplayController extends DisplayBase {
    public interface DisplayListener {
        void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException;

        void saveProgram(String programName, String programDescription, int programDifficulty, int pause, String[] programExerciseListLabel) throws DatabaseException;
    }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }
    /**
     * Connects to database and performs all initializing functions
     */
    @FXML
    public void initialize() throws DatabaseException {
        initializeComboBox();
        initializeProgramsFromDatabase();
    }

    /**
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    protected void showNewExercisePane() {
        exerciseViewController.showNewExercisePane();
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        exerciseViewController.hideNewExercisePane();
        this.resetProgramFields();
        newProgramPane.setVisible(true);
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void hideNewProgramPane() {
        newProgramPane.setVisible(false);
        this.resetProgramFields();
    }

    /**
     * Check if the field is empty
     *
     * @param field The field who check
     * @return True if empty
     */
    private boolean isFieldEmpty(TextInputControl field) {
        if (field.getText().isEmpty()) {
            field.setStyle("-fx-border-color: red;");
            return true;
        } else {
            field.setStyle("-fx-border-color: lightgreen;");
            return false;
        }
    }

    /**
     * Check if the combobox is empty
     *
     * @param box The combobox who check
     * @return True if empty
     */
    private boolean isComboEmpty(ComboBox<String> box) {
        if (box.getValue() == null || box.getValue().isEmpty()) {
            box.setStyle("-fx-border-color: red;");
            return true;
        } else {
            try {
                box.setStyle("-fx-border-color: lightgreen;");
            } catch (NumberFormatException e) {
                box.setStyle("-fx-border-color: red;");
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if all fields for new exercise creation are filled
     *
     * @return true if any field is empty, false otherwise
     */
    @FXML
    protected boolean isAnyExerciseFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= isFieldEmpty(exerciseNameTextField);
        isAnyFieldEmpty |= isFieldEmpty(exerciseDescriptionTextArea);
        isAnyFieldEmpty |= isComboEmpty(exerciseDifficultyComboBox);
        if (exerciseTimerCheckbox.isSelected()) {
            isAnyFieldEmpty |= isFieldEmpty(exerciseTimerTextField);
        } else {
            isAnyFieldEmpty |= isFieldEmpty(exerciseSetsTextField);
            isAnyFieldEmpty |= isFieldEmpty(exerciseRepsTextField);
        }

        return isAnyFieldEmpty;
    }

    /**
     * Checks if exercise list for new program is empty and changes border color to green or red accordingly
     *
     * @return true if exercise list for new program is empty, else false
     */
    @FXML
    protected boolean isProgramListLabelEmpty() {
        if (programExerciseListLabel.getText().isEmpty()) {
            programExerciseListComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            programExerciseListComboBox.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if all fields for new program creation are filled
     *
     * @return true if any fields is empty, false otherwise
     */
    @FXML
    protected boolean isAnyProgramFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= isFieldEmpty(programNameTextField);
        isAnyFieldEmpty |= isFieldEmpty(programPauseTextField);
        isAnyFieldEmpty |= isFieldEmpty(programDescriptionTextArea);
        isAnyFieldEmpty |= isProgramListLabelEmpty();
        isAnyFieldEmpty |= isComboEmpty(programDifficultyComboBox);
        return isAnyFieldEmpty;
    }

    /**
     * Adds a new program to the list of programs and updates the UI grid accordingly
     * and also resets the program fields of the menu after adding the program.
     *
     * @param currentProgram The program to be added.
     */
    @FXML
    public void addProgram(Program currentProgram) {
        this.addProgramToGrid(currentProgram);
        resetProgramFields();
    }

    /**
     * Gather inputs and save program
     */
    @FXML
    protected void saveProgram() throws DatabaseException {
        /*
        Check if any field is empty and if not, add the program to the list
         */
        if (!isAnyProgramFieldEmpty()) {
            String programName = programNameTextField.getText();
            String programDescription = programDescriptionTextArea.getText();
            int programDifficulty = Integer.parseInt(programDifficultyComboBox.getValue());
            int pause = Integer.parseInt(programPauseTextField.getText());
            listener.saveProgram(programName, programDescription, programDifficulty, pause, programExerciseListLabel.getText().split("\n"));
        }
        //Show the program menu
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);


    }

    /**
     * Reset all previous inputs for a clean interface in the program menu
     */
    private void resetProgramFields() {
        programNameTextField.setText("");
        programDescriptionTextArea.setText("");
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programDescriptionTextArea.setStyle("");
        programNameTextField.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListLabel.setText("");
        programPauseTextField.setStyle("");
        programPauseTextField.setText("");
        programExerciseListComboBox.setValue("");
    }

    /**
     * Remove exercise and program details from interface
     */
    private void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseViewController.exerciseDetailsLabel.setText("");
    }

    /**
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    private void initializeExercisesFromDatabaseToGrid() throws DatabaseException {
        try {
            String[] ExerciseNames = exerciseDatabase.getExerciseNames();
            for (String exercise : ExerciseNames) {
                if (!Objects.equals(exercise, "FirstTest")) {
                    Button newExerciseButton = createNewExerciseButton(exercise);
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
        } catch (DatabaseException e) {
            throw new DatabaseException("An error occurred when retrieving the exercises in the DB. Please reload the program", e);
        }
    }

    /**
     * Creates a new Button with the specified exercise name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the exercise when clicked.
     * @param exercise the name of the exercise associated with the button
     * @return the newly created Button
     * @throws RuntimeException if there is an issue accessing the exercise database
     */
    @NotNull
    private Button createNewExerciseButton(String exercise) {
        Button newExerciseButton = new Button(exercise);
        newExerciseButton.setPrefWidth(100);
        newExerciseButton.setPrefHeight(100);

        // Set the action for the button to show exercise details
        newExerciseButton.setOnAction(e -> {

            Exercise selectedExercise;
            try {
                selectedExercise = exerciseDatabase.getExerciseByName(exercise);
            } catch (DatabaseException exc) {
                throw new RuntimeException(exc);
            }
            showExerciseDetails(selectedExercise);
        });
        return newExerciseButton;
    }


    /**
     * Reload exercise grid with all existing exercises
     */
    private void updateExerciseGrid() throws DatabaseException {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        initializeExercisesFromDatabaseToGrid();
    }

    /**
     * Reload program grid with all existing exercises
     */
    private void updateProgramGrid() throws DatabaseException {
        programCurrentColumnIndex = 0;
        programCurrentRowIndex = 0;
        programGrid.getChildren().clear();
        initializeProgramsFromDatabase();
    }


    /**
     * Add a program to the grid in the program menu
     *
     * @param newProgram Program being added
     */
    private void addProgramToGrid(Program newProgram) {
        Button newProgramButton = new Button(newProgram.getTitle());
        newProgramButton.setPrefWidth(200);
        newProgramButton.setPrefHeight(200);

        newProgramButton.setOnAction(e -> showProgramDetails(newProgram));

        // Add the new button to the GridPane at the current column and row indices
        GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
        GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
        programGrid.getChildren().add(newProgramButton);

        // Update the column and row indices for the next button
        programCurrentColumnIndex++;
        if (programCurrentColumnIndex >= 3) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
        }
    }


    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    private void initializeProgramsFromDatabase() throws DatabaseException {
        try {
            String[] allProgramNames = programDatabase.getAllProgramNames();

            for (String programName : allProgramNames) {
                Button newProgramButton = createNewButton(programName);
                // Add the new button to the GridPane at the current column and row indices
                GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
                GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
                programGrid.getChildren().add(newProgramButton);

                // Update the column and row indices for the next button
                programCurrentColumnIndex++;
                if (programCurrentColumnIndex >= 3) {
                    programCurrentColumnIndex = 0;
                    programCurrentRowIndex++;
                }
            }
        } catch (DatabaseException e) {
            throw new DatabaseException("An error occurred when retrieving the programs in the DB. Please reload the program", e);
        }
    }

    /**
     * Creates a new Button with the specified program name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the program when clicked.
     * @param programName the name of the program associated with the button
     * @return the newly created Button
     * @throws RuntimeException if there is an issue accessing the program database
     */
    @NotNull
    private Button createNewButton(String programName) {
        Button newProgramButton = new Button(programName);
        newProgramButton.setPrefWidth(200);
        newProgramButton.setPrefHeight(200);
        // Set the action for the button to show exercise details
        newProgramButton.setOnAction(e -> {
            Program selectedProgram;
            try {
                selectedProgram = programDatabase.getProgramByName(programName);
            } catch (DatabaseException exc) {
                throw new RuntimeException(exc);
            }
            showProgramDetails(selectedProgram);
        });
        return newProgramButton;
    }


    /**
     * Show details of an exercise on the app
     *
     * @param selectedExercise Exercise with the details to be shown
     */
    private void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + selectedExercise.getMuscles() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty() + "\n" +
                "Timer : " + selectedExercise.hasTimer() + "\n" +
                "Time : " + selectedExercise.getTime() + "\n" +
                "Sets : " + selectedExercise.getSets() + "\n" +
                "Reps : " + selectedExercise.getReps())
        ;
        exerciseModifyButton.setVisible(true);
        lastExerciseSelected = selectedExercise;
    }

    /**
     * Show details of a program on the app
     *
     * @param selectedProgram Program with the details to be shown
     */
    private void showProgramDetails(Program selectedProgram) {
        programDetailsLabel.setText("Name : " + selectedProgram.getTitle() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + Arrays.toString(selectedProgram.getExerciseListNames()) + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty() + "\n" +
                "Pause time : " + selectedProgram.getPause());
        programModifyButton.setVisible(true);
        programStartButton.setVisible(true);
        lastProgramSelected = selectedProgram;
    }


    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        exerciseMenu.setVisible(false);
        programMenu.setVisible(false);
        sessionMenu.setVisible(true);
        statisticsMenu.setVisible(false);
        newExercisePane.setVisible(false);
        newProgramPane.setVisible(false);
        sessionMenu.setVisible(true);
        this.resetDetailsLabels();
    }

    /**
     * Generates a session from a selected program and changes to the session menu
     */
    public void generateSession() throws DatabaseException {
        StringBuilder exerciseListInfo = new StringBuilder();
        exerciseListInfo.append("Program details\n\n\n");
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = exerciseDatabase.getExerciseByName(exerciseName);

            if (exercise.getTime() == 0) {
                exerciseListInfo.append(String.format("Name: %s\nReps: %d\nSets: %d\n\n",
                        exercise.getName(), exercise.getReps(), exercise.getSets()));
            } else if (exercise.getReps() == 0 && exercise.getSets() == 0) {
                exerciseListInfo.append(String.format("Name: %s\nTime: %d\n\n",
                        exercise.getName(), exercise.getTime()));
            }

        }
        sessionDetailsLabel.setText(exerciseListInfo.toString());
        sessionDetailsScrollPane.setVisible(true);
        showSessionMenu();
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        exerciseViewController.exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);
        sessionDetailsScrollPane.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        programMenu.setVisible(false);
        exerciseViewController.exerciseMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        exerciseViewController.exerciseModifyButton.setVisible(false);
        sessionDetailsScrollPane.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Change view to exercise menu
     */
    public void showStatisticsMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(false);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(true);
        exerciseModifyButton.setVisible(false);
        this.resetDetailsLabels();
    }


    private void initializeComboBox() throws DatabaseException {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = exerciseDatabase.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
    }


    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList() {
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }

    /**
     * Modify an already existing program by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyProgram() throws DatabaseException {
        showNewProgramPane();
        programNameTextField.setText(lastProgramSelected.getTitle());
        programDescriptionTextArea.setText(lastProgramSelected.getDescription());
        programPauseTextField.setText(String.valueOf(lastProgramSelected.getPause()));
        programDifficultyComboBox.setValue(String.valueOf(lastProgramSelected.getDifficulty()));
        programDatabase.deleteProgram(lastProgramSelected.getTitle());
        programStartButton.setVisible(false);
        programModifyButton.setVisible(false);
        resetDetailsLabels();
        updateProgramGrid();
    }

    /**
     * Handles the start of the exercises routine. It initializes the list of exercises
     * for the program selected, start the timer and show details for the ongoing exercise.
     * @throws DatabaseException if there is an issue with the exercise database
     */
    public void handleStart() throws DatabaseException {
        if (timeline != null) {
            timeline.stop();
        }
        stopAndHidePretimer();
        timerLabel.setVisible(true);
        List<Exercise> exerciseList = new ArrayList<>();
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = exerciseDatabase.getExerciseByName(exerciseName);
            exerciseList.add(exercise);
        }
        if (lastProgramSelected.getExerciseListNames().length != 0 && currentExerciseIndex < lastProgramSelected.getExerciseListNames().length) {
            Exercise currentExercise = exerciseList.get(currentExerciseIndex);
            currentExerciseNameLabel.setText("Exercise : " + currentExercise.getName());
            currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
            sets.setVisible(false);
            reps.setVisible(false);
            if(currentExercise.hasTimer()) {
                timeSeconds = currentExercise.getTime();
                timeline = new Timeline();
                timeline.setCycleCount(Timeline.INDEFINITE);
                timeline.getKeyFrames().add(
                        new KeyFrame(Duration.seconds(1), e -> {
                            timeSeconds--;
                            updateTimer();
                            if (timeSeconds <= 0) {
                                try {
                                    handleExerciseEnd(exerciseList);
                                } catch (DatabaseException ex) {
                                    throw new RuntimeException(ex);
                                }
                            }

                        })
                );
                timeline.playFromStart();
            }else{
                timerLabel.setVisible(false);
                sets.setVisible(true);
                reps.setVisible(true);
                currentExerciseNameLabel.setText("Exercice : " + currentExercise.getName());
                currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
                sets.setText("sets : " +  currentExercise.getSets());
                reps.setText("reps : "+currentExercise.getReps());
            }
        }
    }

    public void stopAndHidePretimer() {
        pretimer.setVisible(false);
    }

    public void stopAndHideTimer(){
        timerLabel.setVisible(false);
    }

    public void stopAndHidePause() {
        timerPause.setVisible(false);
    }

    public void handlePreTimer(){
        pretimer.setText("Pre-timer : 5");
        pretimer.setVisible(true);
        stopAndHideTimer();
        Timeline preTimer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    int remainingTime = Integer.parseInt(pretimer.getText().replaceAll("[^0-5]", ""));
                    remainingTime--;
                    pretimer.setText("Pre-timer : " + remainingTime);
                    if (remainingTime == 0) {
                        pretimer.setVisible(false);
                        timerLabel.setVisible(true);
                        try {
                            handleStart();
                        } catch (DatabaseException ex) {
                            ex.printStackTrace();
                        }
                    }
                })
        );
        preTimer.setCycleCount(5);
        preTimer.play();
    }

    /**
     * Handles the pre-timer countdown before starting the exercise routine.Once the pre-timer
     * reaches zero, it hides the pre-timer, makes the main timer visible,
     * and starts the exercise routine by calling handleStart().
     */
    public void handlePause(){
        timerPause.setText("Pause : 10");
        timerPause.setVisible(true);
        stopAndHideTimer();
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        Timeline pauseTimeLine = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    int remainingTime = Integer.parseInt(timerPause.getText().replaceAll("[^0-9]", ""));
                    remainingTime--;
                    timerPause.setText("Pause : " + remainingTime);
                    if (remainingTime == 0) {
                        timerPause.setVisible(false);
                        timerLabel.setVisible(true);
                        try {
                            handleStart();
                        } catch (DatabaseException ex) {
                            ex.printStackTrace();
                        }
                    }
                })
        );
        pauseTimeLine.play();
    }

    /**
     * Stops the timeline if it is currently running.
     */
    public void handleStop() {
        if (timeline != null) {
            timeline.stop();
        }
    }
    private void updateTimer() {
        int seconds = timeSeconds % 60;
        timerLabel.setText(String.format("Timer : %02d", seconds));
    }

    /**
     * Handles the end of the current exercise in the exercise routine.
     * If there are more exercises remaining, it increments the current exercise
     * index, pauses the routine, hides the pause display, and starts the next exercise.
     * If there are no more exercises remaining, it stops the timeline.
     * @param exerciseList the list of exercises in the exercise routine
     * @throws DatabaseException if there is an issue with the exercise database
     */
    private void handleExerciseEnd(List<Exercise> exerciseList) throws DatabaseException {
        if (currentExerciseIndex <  exerciseList.size()) {
            currentExerciseIndex++;
            handlePause();
            stopAndHidePause();
            handleStart();
        } else {
            timeline.stop();
        }
    }

    /**
     * Handles the action event for moving to the next exercise in the routine.
     * Increments the current exercise index and starts the next exercise.
     */
    public void handleExerciseNext() {
        try {
            currentExerciseIndex++;
            handleStart();
        } catch (DatabaseException e) {
            e.printStackTrace(); // Gérer l'exception correctement dans votre application
        }
    }
}
