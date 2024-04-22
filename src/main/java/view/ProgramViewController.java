package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import controller.ProgramController;

public class ProgramViewController {
    //JavaFX ELEMENTS
    @FXML
    protected VBox newProgramPane;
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
    @FXML
    protected VBox programMenu;
    @FXML
    protected GridPane programGrid;
    @FXML
    protected Label programDetailsLabel;
    public TextField programPauseTextField;
    public Button programModifyButton;
    public Button programStartButton;
    protected Program lastProgramSelected;
    public Label sessionDetailsLabel;
    public ScrollPane sessionDetailsScrollPane;
    public VBox sessionMenu;
    protected Parent programRoot;
    //LISTENER
    protected ProgramController listener;
    //CONTROLLER ELEMENTS
    @FXML
    protected ExerciseViewController exerciseViewController;
    protected final ProgramDatabase programDatabase = new ProgramDatabase();
    protected final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    //CONSTANTS
    private static final int GRID_COLUMN_COUNT = 3;

    public ProgramViewController() throws DatabaseException {
    }
    @FXML
    public void initialize() throws DatabaseException {
        initializeProgramsFromDatabase();
        initializeComboBox();
    }
    public void setParent(Parent programRoot) {
        this.programRoot = programRoot;
    }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }
    public void setListener(ProgramController listener) {
        this.listener = listener;
    }
    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        ProgramViewFieldsUtils.resetProgramFields(programNameTextField, programDescriptionTextArea, programDifficultyComboBox, programExerciseListComboBox, programExerciseListLabel, programPauseTextField);
        exerciseViewController.hideNewExercisePane();
        ProgramViewFieldsUtils.resetProgramFields(programNameTextField, programDescriptionTextArea, programDifficultyComboBox, programExerciseListComboBox, programExerciseListLabel, programPauseTextField);
        newProgramPane.setVisible(true);
        programRoot.toFront();
    }
    /**
     * Hide side pane on the left of the window to add new programs
     */
    @FXML
    protected void hideNewProgramPane() {
        newProgramPane.setVisible(false);
        ProgramViewFieldsUtils.resetProgramFields(programNameTextField, programDescriptionTextArea, programDifficultyComboBox, programExerciseListComboBox, programExerciseListLabel, programPauseTextField);
    }
    /**
     * Gather inputs and save program
     */
    @FXML
    protected void saveProgram() throws DatabaseException {
        /*
        Check if any field is empty and if not, add the program to the list
         */
        if (!ProgramViewFieldsUtils.isAnyProgramFieldEmpty(programNameTextField, programPauseTextField, programDescriptionTextArea, programExerciseListLabel, programDifficultyComboBox, programExerciseListComboBox)) {
            String programName = programNameTextField.getText();
            String programDescription = programDescriptionTextArea.getText();
            int programDifficulty = Integer.parseInt(programDifficultyComboBox.getValue());
            int pause = Integer.parseInt(programPauseTextField.getText());
            Program program;
            program = listener.saveProgram(programName, programDescription, programDifficulty, pause, programExerciseListLabel.getText().split("\n"));
            addProgram(program);
        }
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
                if (programCurrentColumnIndex >= GRID_COLUMN_COUNT) {
                    programCurrentColumnIndex = 0;
                    programCurrentRowIndex++;
                }
            }
        } catch (DatabaseException e) {
            throw new DatabaseException("An error occurred when retrieving the programs in the DB. Please reload the program", e);
        }
    }
    /**
     * Remove exercise and program details from interface
     */
    private void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseViewController.exerciseDetailsLabel.setText("");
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
     * Change view to session menu
     */
    public void showSessionMenu() {
        exerciseViewController.exerciseMenu.setVisible(false);
        programMenu.setVisible(false);
        sessionMenu.setVisible(true);
        exerciseViewController.newExercisePane.setVisible(false);
        newProgramPane.setVisible(false);
        sessionMenu.setVisible(true);
        this.resetDetailsLabels();
    }
    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        programRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionMenu.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);
//        sessionDetailsScrollPane.setVisible(false);
        this.resetDetailsLabels();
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
        ProgramViewFieldsUtils.resetProgramFields(programNameTextField, programDescriptionTextArea, programDifficultyComboBox, programExerciseListComboBox, programExerciseListLabel, programPauseTextField);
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
        if (programCurrentColumnIndex >= GRID_COLUMN_COUNT) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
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
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList() {
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }
    public void initializeComboBox() throws DatabaseException {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = exerciseDatabase.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
    }

}
