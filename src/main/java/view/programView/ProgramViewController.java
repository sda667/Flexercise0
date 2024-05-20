package view.programView;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import model.Exercise;
import model.Program;
import view.ViewUtils;
import view.sessionView.SessionViewController;

/**
 * Class used to manage the program view
 */
public class ProgramViewController {
    @FXML
    public Button programDeleteButton;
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
    @FXML
    public TextField programPauseTextField;
    @FXML
    public Button programModifyButton;
    @FXML
    public Button programStartButton;

    public Program lastProgramSelected;
    protected Parent programRoot;
    //LISTENER
    protected ProgramViewListener listener;
    //CONTROLLER ELEMENTS
    @FXML
    protected SessionViewController sessionViewController;
    protected ProgramViewGridManager programViewGridManager = new ProgramViewGridManager();
    //Getters
    /**
     * Retrieves the program grid.
     * @return the GridPane object representing the program grid
     */
    public GridPane getProgramGrid() {return programGrid;}
    /**
     * Retrieves the last selected program.
     * @return the last selected {@link Program} object
     */
    public Program getLastProgramSelected() {return lastProgramSelected;}
    /**
     * Retrieves the exercise list of the last selected program.
     * @return an array of exercise names belonging to the last selected program
     */
    public String[] getLastProgramExerciseList() {return getLastProgramSelected().getExerciseListNames();}
    /**
     * Retrieves the pause duration of the last selected program.
     * @return the pause duration in seconds for the last selected program
     */
    public int getLastProgramSelectedPause(){return getLastProgramSelected().getPause();}
    /**
     * Retrieves the names of all programs.
     * @return an array of strings representing the names of all programs
     */
    public String[] getAllProgramsNames(){return listener.getAllProgramNames();}

    //Setters
    /**
     * Sets the last selected program.
     * @param lastProgramSelected the {@link Program} object to set as the last selected program
     */
    public void setLastProgramSelected(Program lastProgramSelected) {this.lastProgramSelected = lastProgramSelected;}
    /**
     * Sets the text of the program details label.
     * @param text the text to set in the program details label
     */
    public void setProgramDetailsLabel(String text){programDetailsLabel.setText(text);}

    //Visibility Setters
    /**
     * Sets the visibility of the program menu.
     * @param show a boolean indicating whether to show or hide the program menu
     */
    public void programMenuVisibility(boolean show){programMenu.setVisible(show);}

    /**
     * Sets the visibility of the program modify button.
     * @param show a boolean indicating whether to show or hide the program modify button
     */
    public void programModifyButtonVisibility(boolean show){programModifyButton.setVisible(show);}
    /**
     * Sets the visibility of the program start button.
     * @param show a boolean indicating whether to show or hide the program start button
     */
    public void programStartButtonVisibility(boolean show){programStartButton.setVisible(show);}

    /**
     * Sets the visibility of the program delete button.
     * @param show a boolean indicating whether to show or hide the program delete button
     */
    public void programDeleteButtonVisibility(boolean show){programDeleteButton.setVisible(show);}


    /**
     * Initialize the program view controller
     */
    public void initialize() {
        details.visibleProperty().bind(programDetailsLabel.textProperty().isNotEmpty());
    }

    /**
     * Post initialize the program view controller
     */
    @FXML
    public void postInitialize() {
        ProgramViewGridManager.setController(this);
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
     * @param sessionViewController The session view controller
     */
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }

    /**
     * Set the listener of the program view controller
     * @param listener The listener of the program view controller
     */
    public void setListener(ProgramViewListener listener) { this.listener = listener; }

    /**
     * Set the last program selected
     */
    @FXML
    protected void saveProgram() {
        // Check if any field is empty and if not, add the program to the list
        if (!isAnyProgramFieldEmpty()) {
            String programName = programNameTextField.getText();
            String programDescription = programDescriptionTextArea.getText();
            int programDifficulty = Integer.parseInt(programDifficultyComboBox.getValue());
            int pause = Integer.parseInt(programPauseTextField.getText());
            listener.saveProgram(programName, programDescription, programDifficulty, pause, programExerciseListLabel.getText().split("\n"));
            this.programResetDefaultMenu();
        }
    }

    /**
     * Modify an already existing program by prefilling the program creation fields with the information of
     * the last selected program. The program will be modified when saving it again with the same name.
     */
    public void modifyProgram() {
        programNameTextField.setText(lastProgramSelected.getTitle());
        programDescriptionTextArea.setText(lastProgramSelected.getDescription());
        programPauseTextField.setText(String.valueOf(lastProgramSelected.getPause()));
        programDifficultyComboBox.setValue(String.valueOf(lastProgramSelected.getDifficulty()));
    }


    /**
     * Delete the selected program and reload display
     */
    public void deleteProgram() {
        listener.deleteProgramInDatabase(lastProgramSelected.getTitle());
        this.programResetDefaultMenu();
    }

    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        programRoot.toFront();
        programMenuVisibility(true);
        this.programResetDefaultMenu();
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
     * initialize the add ExerciseListComboBox from the database
     */
    public void initializeComboBox() {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = listener.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
    }

    /**
     * Checks if all fields for new program creation are filled
     * If not all fields are filled then a colored border is displayed to show which ones are necessary
     * @return true if all fields are filled
     */
    public boolean isAnyProgramFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programNameTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programPauseTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(programDescriptionTextArea);
        isAnyFieldEmpty |= ViewUtils.isLabelEmpty(programExerciseListLabel, programExerciseListComboBox);
        isAnyFieldEmpty |= ViewUtils.isComboEmpty(programDifficultyComboBox);
        return isAnyFieldEmpty;
    }

    /**
     * Reset all previous inputs for a clean interface in the program menu
     */
    public void resetProgramFields() {
        ViewUtils.resetField(programNameTextField);
        ViewUtils.resetField(programDescriptionTextArea);
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListComboBox.setValue("");
        programExerciseListLabel.setText("");
        ViewUtils.resetField(programPauseTextField);
    }

    /**
     * Resets the menu to its default appearance and settings
     */
    public void programResetDefaultMenu() {
        this.resetProgramFields();
        programDetailsLabel.setText("");
        this.initializeComboBox();
        programViewGridManager.updateProgramGrid();
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);
    }


    /**
     * Generates a session from a selected program and changes to the session menu
     */
    public void generateSession() {
        sessionViewController.resetSession();
        StringBuilder exerciseListInfo = new StringBuilder();
        exerciseListInfo.append("PROGRAM DETAILS\n\n" + "Pause time: ").append(lastProgramSelected.getPause()).append(" sec\n\n");
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);
            if (exercise.getExerciseTime() == 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nSets: %d%nReps: %d%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseSets(), exercise.getExerciseReps() ));
            } else if (exercise.getExerciseReps() == 0 && exercise.getExerciseSets()== 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nExercise time: %d sec%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseTime()));
            }
        }
        sessionViewController.setSessionDetailsLabel(exerciseListInfo.toString());
        sessionViewController.setSessionDetailsScrollPaneVisibility(true);
        sessionViewController.showSessionMenu();
    }

    /**
     * Interface necessary to interact with view controller
     * Implemented by {@link controller.ProgramController}
     */
    public interface ProgramViewListener{
        void saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList);
        String[] getAllProgramNames();
        String[] getExerciseNames();
        void deleteProgramInDatabase(String programName);
        Program getProgramByName(String programName);
        Exercise getExerciseByName(String exerciseName);
    }
}