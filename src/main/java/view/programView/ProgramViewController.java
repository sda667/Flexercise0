package view.programView;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import controller.ProgramController;
import view.exerciseView.ExerciseViewController;
import view.exerciseView.ExerciseViewGridManager;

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
    public VBox programMenu;
    @FXML
    protected GridPane programGrid;
    @FXML
    public Label programDetailsLabel;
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
    public ProgramViewGridManager programViewGridManager = new ProgramViewGridManager();
    public ProgramViewController() {}
    @FXML
    public void postInitialize() throws DatabaseException {
        programViewGridManager.setListener(this);
        programViewGridManager.initializeProgramsFromDatabase();
        initializeComboBox();
    }
    public void setParent(Parent programRoot) {
        this.programRoot = programRoot;
    }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setListener(ProgramController listener) { this.listener = listener; }
    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    public void showNewProgramPane() {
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
        listener.deleteProgramInDatabase(lastProgramSelected.getTitle());
        programStartButton.setVisible(false);
        programModifyButton.setVisible(false);
        resetDetailsLabels();
        programViewGridManager.updateProgramGrid();
    }
    /**
     * Show details of a program on the app
     *
     * @param selectedProgram Program with the details to be shown
     */
    public void showProgramDetails(Program selectedProgram) {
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
     * Remove exercise and program details from interface
     */
    void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseViewController.exerciseDetailsLabel.setText("");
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
     * Generates a session from a selected program and changes to the session menu
     */
    public void generateSession() throws DatabaseException {
        StringBuilder exerciseListInfo = new StringBuilder();
        exerciseListInfo.append("Program details\n\n\n");
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);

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
     * Adds a new program to the list of programs and updates the UI grid accordingly
     * and also resets the program fields of the menu after adding the program.
     *
     * @param currentProgram The program to be added.
     */
    @FXML
    public void addProgram(Program currentProgram) {
        programViewGridManager.addProgramToGrid(currentProgram);
        ProgramViewFieldsUtils.resetProgramFields(programNameTextField, programDescriptionTextArea, programDifficultyComboBox, programExerciseListComboBox, programExerciseListLabel, programPauseTextField);
    }

    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList() {
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }
    public void initializeComboBox() throws DatabaseException {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = listener.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
    }

}
