package view.programView;

import controller.DatabaseException;
import controller.ProgramController;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.Program;
import view.exerciseView.ExerciseViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

public class ProgramViewController {
    //JavaFX ELEMENTS
    @FXML
    private HBox details;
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
    public HBox programMenu;
    @FXML
    protected GridPane programGrid;
    @FXML
    public Label programDetailsLabel;
    public TextField programPauseTextField;
    public Button programModifyButton;
    public Button programStartButton;
    public Program lastProgramSelected;
    public Label sessionDetailsLabel;
    public ScrollPane sessionDetailsScrollPane;
    public VBox sessionMenu;
    protected Parent programRoot;
    //LISTENER
    protected ProgramController listener;
    //CONTROLLER ELEMENTS
    @FXML
    protected ExerciseViewController exerciseViewController;
    @FXML
    protected SessionViewController sessionViewController;
    @FXML
    protected StatisticsViewController statisticsViewController;
    public ProgramViewGridManager programViewGridManager = new ProgramViewGridManager();
    public ProgramViewController() { /* TODO document why this constructor is empty */ }

    /**
     * Initialize the program view controller
     */
    public void initialize() {
        details.visibleProperty().bind(programDetailsLabel.textProperty().isNotEmpty());
    }

    /**
     * Post initialize the program view controller
     * @throws DatabaseException Exception in case of incorrect database access
     */
    @FXML
    public void postInitialize() throws DatabaseException {
        programViewGridManager.setListener(this);
        programViewGridManager.initializeProgramsFromDatabase();
        initializeComboBox();
    }

    /**
     * Set the parent of the program view
     * @param programRoot The parent of the program view
     */
    public void setParent(Parent programRoot) {
        this.programRoot = programRoot;
    }

    /**
     * Set the listener of the program view controller
     * @param exerciseViewController The exercise view controller
     */
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }

    /**
     * Set the listener of the program view controller
     * @param sessionViewController The session view controller
     */
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }

    /**
     * Set the listener of the program view controller
     * @param statisticsViewController The statistics view controller
     */
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}

    /**
     * Set the listener of the program view controller
     * @param listener The listener of the program view controller
     */
    public void setListener(ProgramController listener) { this.listener = listener; }


    /**
     * Set the last program selected
     * @throws DatabaseException Exception in case of incorrect database access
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
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void modifyProgram() throws DatabaseException {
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
     * Remove exercise and program details from interface
     */
    public void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseViewController.exerciseDetailsLabel.setText("");
    }

    /**
     * Change view to program menu
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void showProgramMenu() throws DatabaseException {
        this.initializeComboBox();
        programRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        statisticsViewController.statisticsDetailsScrollPane.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
        this.resetDetailsLabels();
    }


    /**
     * Adds a new program to the list of programs and updates the UI grid accordingly
     * and also resets the program fields of the menu after adding the program.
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
        programExerciseListComboBox.setOnAction(event -> {
            String selectedItem = programExerciseListComboBox.getSelectionModel().getSelectedItem();
            if (selectedItem != null && !selectedItem.equals("null")){
            programExerciseListLabel.setText(programExerciseListLabel.getText() + selectedItem + "\n");}
        });



    }
    /**
     * intialize the add ExceriseListComboBox from the database
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void initializeComboBox() throws DatabaseException {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = listener.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
    }


    /**
     * Generates a session from a selected program and changes to the session menu
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void generateSession() throws DatabaseException {
        sessionViewController.resetSession();
        StringBuilder exerciseListInfo = new StringBuilder();
        exerciseListInfo.append("Program details\n\n\n");
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);
            if (exercise.getExerciseTime() == 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nSets: %d%nReps: %d%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseSets(), exercise.getExerciseReps() ));
            } else if (exercise.getExerciseReps() == 0 && exercise.getExerciseSets()== 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nTime: %d%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseTime()));
            }
        }
        sessionViewController.sessionDetailsLabel.setText(exerciseListInfo.toString());
        sessionViewController.sessionDetailsScrollPane.setVisible(true);
        sessionViewController.showSessionMenu();
    }
}
