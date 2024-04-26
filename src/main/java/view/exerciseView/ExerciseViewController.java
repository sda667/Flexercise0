package view.exerciseView;

import controller.DatabaseException;
import controller.ExerciseController;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import model.Exercise;
import org.jetbrains.annotations.NotNull;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExerciseViewController {
    // JAVA FX ELEMENTS
    public TextField setsTextField;
    public TextField timeTextField;
    public TextField repsTextField;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextField exerciseWorkedMusclesTextField;
    @FXML
    protected TextArea exerciseDescriptionTextArea;
    public CheckBox timerCheckbox;
    public Button exerciseModifyButton;
    @FXML
    protected Label exerciseMusclesSelected;
    @FXML
    public Label exerciseDetailsLabel;
    @FXML
    protected Label programExerciseListLabel;
    @FXML
    protected GridPane exerciseGrid;
    @FXML
    public VBox exerciseMenu;
    @FXML
    public VBox newExercisePane;
    @FXML
    protected ComboBox<String> exerciseDifficultyComboBox;
    @FXML
    protected ComboBox<String> programExerciseListComboBox;
    // VARIABLES
    public Exercise lastExerciseSelected;
    protected final List<Exercise> exercises = new ArrayList<>();
    protected String autoCompleteVariable = "";
    protected String musclesUsed;
    protected List<String> muscles = new ArrayList<>();
    // CONTROLLERS
    public ExerciseController listener;
    public ExerciseViewGridManager exerciseViewGridManager = new ExerciseViewGridManager();
    @FXML
    protected ProgramViewController programViewController;
    protected SessionViewController sessionViewController;
    protected StatisticsViewController statisticsViewController;
    // FXML DISPLAY PANE
    protected Parent exerciseRoot;

    /**
     * Set the program view controller
     * @param programViewController The program view controller to set
     */
    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}
    /*
     * Set the listener for the controller
     * @param listener The listener to set
     */
    public void setListener(ExerciseController listener) {
        this.listener = listener;
    }

    /**
     * Set the parent of the controller ( the root element of the view)
     * @param exerciseRoot The parent to set
     */
    public void setParent(Parent exerciseRoot) {
        this.exerciseRoot = exerciseRoot;
    }

    /**
     *Initialize the controller after its root element has been completely processed
     */
    @FXML
    public void postInitialize() throws DatabaseException {
        exerciseViewGridManager.setListener(this);
        setupMusclesSuggestions();
        timerCheck();
        initializeExercisesFromDatabaseToGrid();
    }

    /**
     * Gather inputs and save exercise
     */
    @FXML
    protected void saveExercise() throws DatabaseException {
        if (!ExerciseViewFieldsUtils.isAnyExerciseFieldEmpty(exerciseNameTextField, exerciseDescriptionTextArea, exerciseDifficultyComboBox, timerCheckbox, timeTextField, setsTextField, repsTextField)) {
            String exerciseName = exerciseNameTextField.getText();
            String description = exerciseDescriptionTextArea.getText();
            String difficulty = exerciseDifficultyComboBox.getValue();
            boolean hasTimer = timerCheckbox.isSelected();

            int sets = 0;
            int reps = 0;
            int time = 0;
            if (hasTimer) {
                time = Integer.parseInt(timeTextField.getText());
            } else {
                sets = Integer.parseInt(setsTextField.getText());
                reps = Integer.parseInt(repsTextField.getText());
            }
            listener.saveExercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
            addExercise();
        }
    }
    /**
     * Closes side pane on the left of the window to add new exercises
     */
    @FXML
    public void hideNewExercisePane() {
        newExercisePane.setVisible(false);
        ExerciseViewFieldsUtils.resetExerciseFields(exerciseNameTextField, exerciseWorkedMusclesTextField, muscles, exerciseDescriptionTextArea, exerciseDifficultyComboBox, exerciseMusclesSelected, musclesUsed, setsTextField, repsTextField, timerCheckbox, timeTextField);
        musclesUsed = "";
    }
    /**
     * Set up the muscles suggestions
     */
    private void setupMusclesSuggestions() throws DatabaseException {
        List<String> suggestions = getSuggestions();
        ListView<String> suggestionListView = new ListView<>(FXCollections.observableArrayList(suggestions));
        setupMusclesAutoCompletion(suggestionListView);
        Popup suggestionPopup = new Popup();
        suggestionPopup.setAutoHide(true);
        suggestionPopup.getContent().add(suggestionListView);
        suggestionListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !muscles.contains(newValue)) {
                muscles.add(newValue);
                musclesUsed += newValue + '\n';
            }
            exerciseMusclesSelected.setText(musclesUsed);
            suggestionPopup.hide();
        });
        exerciseWorkedMusclesTextField.setOnMouseClicked(event -> suggestionPopup.show(exerciseWorkedMusclesTextField, event.getScreenX(), event.getScreenY()));
    }

    /**
     * create the exercise databased and add the default muscles in
     *
     * @return List of default muscles suggestions
     */
    @NotNull
    private List<String> getSuggestions() throws DatabaseException {

        // Add a listener to the textProperty of workedMusclesTextField
        String[] muscles_list = {"Pectoralis major", "Latissimus dorsi", "Deltoids", "Biceps", "Triceps", "Rectus abdominis",
                "Obliques", "Quadriceps", "Hamstrings", "Gluteus maximus", "Gastrocnemius", "Soleus", "Trapezius",
                "Rhomboids", "Erector spinae", "Serratus anterior", "Transverse abdominis", "Adductors", "Abductor muscles",
                "Tibialis anterior"};
        listener.addFirstExercise("FirstTest", muscles_list, "Blank Exercise", "Easy", true, 10, 0, 0);
        return Arrays.asList(listener.getAllMuscles());
    }
    /**
     * Set up the listener of worked muscles text field
     *
     * @param suggestionListView List of default muscles
     */
    private void setupMusclesAutoCompletion(ListView<String> suggestionListView) {
        exerciseWorkedMusclesTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            autoCompleteVariable = newValue;
            try {
                filterMusclesSuggestions(autoCompleteVariable, suggestionListView);
            } catch (DatabaseException e) {
                throw new RuntimeException(e);
            }
        });
    }
    /**
     * Filter the list of suggestions muscles
     *
     * @param filter             The letter in the text field of muscle
     * @param suggestionListView List of the default muscles
     */
    private void filterMusclesSuggestions(String filter, @NotNull ListView<String> suggestionListView) throws DatabaseException {
        List<String> filteredSuggestions = getSuggestions().stream()
                .filter(suggestion -> suggestion.toLowerCase().startsWith(filter.toLowerCase()))
                .collect(Collectors.toList());
        suggestionListView.setItems(FXCollections.observableArrayList(filteredSuggestions));
    }

    /**
     * Listens for changes in the timer checkbox. If the timer checkbox is selected, it disables the sets and
     * reps text fields and enables the time text field. If the timer checkbox is deselected, it
     * disables the time text field and enables the sets and reps text fields.
     */
    private void timerCheck() {
        timerCheckbox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                setsTextField.setDisable(true);
                repsTextField.setDisable(true);
                if (timeTextField.isDisable()) {
                    timeTextField.setDisable(false);
                }
            } else {
                timeTextField.setDisable(true);
                if (setsTextField.isDisable() || repsTextField.isDisable()) {
                    setsTextField.setDisable(false);
                    repsTextField.setDisable(false);
                }
            }
        });
    }


    /**
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    private void initializeExercisesFromDatabaseToGrid() throws DatabaseException {
        ExerciseViewGridManager.initializeExercisesFromDatabaseToGrid(listener, exerciseDetailsLabel, exerciseModifyButton, exerciseGrid);
    }
    /**
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    public void showNewExercisePane() {
        ExerciseViewFieldsUtils.resetExerciseFields(exerciseNameTextField, exerciseWorkedMusclesTextField, muscles, exerciseDescriptionTextArea, exerciseDifficultyComboBox, exerciseMusclesSelected, musclesUsed, setsTextField, repsTextField, timerCheckbox, timeTextField);
        musclesUsed = "";
        newExercisePane.setVisible(true);
        timeTextField.setDisable(true);
        exerciseRoot.toFront();
    }

    /**
     * Modify an already existing exercise by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyExercise() throws DatabaseException {
        showNewExercisePane();
        exerciseNameTextField.setText(lastExerciseSelected.getName());
        exerciseDescriptionTextArea.setText(lastExerciseSelected.getDescription());
        exerciseDifficultyComboBox.setValue(lastExerciseSelected.getDifficulty());
        timerCheckbox.setSelected(lastExerciseSelected.hasTimer());
        setsTextField.setText(String.valueOf(lastExerciseSelected.getSets()));
        repsTextField.setText(String.valueOf(lastExerciseSelected.getReps()));
        exercises.remove(lastExerciseSelected);
        listener.deleteExerciseInDatabase(lastExerciseSelected.getName());
        resetDetailsLabels();
        exerciseViewGridManager.updateExerciseGrid(exerciseGrid, listener, exerciseDetailsLabel, exerciseModifyButton);
    }
    /**
     * Adds a new exercise to the list of exercises, updates the exercise list combo box,
     * updates the exercise grid, and resets the exercise fields.
     *
     */
    @FXML
    public void addExercise() throws DatabaseException {
        programViewController.initializeComboBox();
        exerciseViewGridManager.updateExerciseGrid(exerciseGrid, listener, exerciseDetailsLabel, exerciseModifyButton);
        ExerciseViewFieldsUtils.resetExerciseFields(exerciseNameTextField, exerciseWorkedMusclesTextField, muscles, exerciseDescriptionTextArea, exerciseDifficultyComboBox, exerciseMusclesSelected, musclesUsed, setsTextField, repsTextField, timerCheckbox, timeTextField);
        musclesUsed = "";
    }
    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList(){
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }
    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        exerciseRoot.toFront();
        exerciseMenu.setVisible(true);
        sessionViewController.sessionMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        exerciseModifyButton.setVisible(false);
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
        this.resetDetailsLabels();
    }
    /**
     * Remove exercise and program details from interface
     */
    private void resetDetailsLabels() {
        programViewController.programDetailsLabel.setText("");
        exerciseDetailsLabel.setText("");
    }
}


