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

public class ProgramViewController {
    //JavaFX elements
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
    //Listener
    protected DisplayController.DisplayListener listener;
    //Controller elements
    @FXML
    protected ExerciseViewController exerciseViewController;
    protected final ProgramDatabase programDatabase = new ProgramDatabase();
    protected final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;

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
    public void setListener(DisplayController.DisplayListener listener) {
        this.listener = listener;
    }
    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        resetProgramFields();
        exerciseViewController.hideNewExercisePane();
        this.resetProgramFields();
        newProgramPane.setVisible(true);
        programRoot.toFront();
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
        resetProgramFields();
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
     * * * * * * * * * * * * * * *
     * * * * * * * * * * * * * * *
     * * * * * * UTILS * * * * * *
     * * * * * * * * * * * * * * *
     * * * * * * * * * * * * * * *
     */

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
