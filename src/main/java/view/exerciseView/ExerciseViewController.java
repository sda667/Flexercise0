package view.exerciseView;


import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Popup;
import javafx.stage.Stage;
import model.Exercise;
import model.ExerciseDetails;
import org.jetbrains.annotations.NotNull;
import view.ViewUtils;
import view.musicView.MusicViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Class used to manage the exercise view and its elements
 */
public class ExerciseViewController {
    // JAVA FX ELEMENTS
    @FXML
    public Label imagePathLabel;
    @FXML
    public TextField setsTextField;
    @FXML
    public TextField timeTextField;
    @FXML
    public TextField repsTextField;
    @FXML
    public Button exerciseDeleteButton;
    @FXML
    private HBox details;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextField exerciseWorkedMusclesTextField;
    @FXML
    protected TextArea exerciseDescriptionTextArea;
    @FXML
    public CheckBox timerCheckbox;
    @FXML
    public Button exerciseModifyButton;
    @FXML
    protected Label exerciseMusclesSelectedLabel;
    @FXML
    public Label exerciseDetailsLabel;
    @FXML
    protected GridPane exerciseGrid;
    @FXML
    public HBox exerciseMenu;
    @FXML
    protected ComboBox<String> exerciseDifficultyComboBox;
    // VARIABLES
    private String imagePath;
    protected String autoCompleteVariable = "";
    protected String musclesUsed = "";
    protected List<String> muscles = new ArrayList<>();
    // CONTROLLERS
    private ExerciseViewListener listener;
    protected ProgramViewController programViewController;
    protected SessionViewController sessionViewController;
    protected StatisticsViewController statisticsViewController;
    protected MusicViewController musicViewController;

    // FXML DISPLAY PANE
    protected Parent exerciseRoot;
    private String IMAGE_PATH = "src/main/resources/images/default.png";

    /**
     * Set the program view controller
     * @param programViewController The program view controller to set
     */
    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }

    /**
     * Set the session view controller
     * @param sessionViewController The session view controller to set
     */
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }

    /**
     * Set the statistics view controller
     * @param statisticsViewController The statistics view controller to set
     */
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}

    /**
     * Set the music view controller
     * @param musicViewController The music view controller to set
     */
    public void setMusicViewController(MusicViewController musicViewController) {this.musicViewController = musicViewController;}

    /**
     * Set the listener for the controller
     * @param listener The listener to set
     */
    public void setListener(ExerciseViewListener listener) {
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
     * Initialize the controller after its root element has been completely processed
     */
    public void initialize(){
        details.visibleProperty().bind(exerciseDetailsLabel.textProperty().isNotEmpty());
    }

    /**
     *Initialize the controller after its root element has been completely processed
     */
    @FXML
    public void postInitialize() {
        ExerciseViewGridManager.setListener(listener);
        setupMusclesSuggestions();
        timerCheck();
        ExerciseViewGridManager.initializeExercisesFromDatabaseToGrid(listener, exerciseDetailsLabel, exerciseModifyButton, exerciseDeleteButton, exerciseGrid);
    }

    /**
     * Gather inputs and save exercise
     */
    @FXML
    protected void saveExercise() {
        if (!isAnyExerciseFieldEmpty()) {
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
            ExerciseDetails exerciseDetails = new ExerciseDetails(hasTimer, time, sets, reps);
            listener.saveExercise(exerciseName, description, difficulty, muscles, exerciseDetails, imagePath);
            this.exerciseResetDefaultMenu();
        }
    }

    /**
     * Set up the muscles suggestions
     */
    private void setupMusclesSuggestions() {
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
            exerciseMusclesSelectedLabel.setText(musclesUsed);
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
    private List<String> getSuggestions() {
        listener.addFirstExercise();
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
            filterMusclesSuggestions(autoCompleteVariable, suggestionListView);
        });
    }

    /**
     * Filter the list of suggestions muscles
     *
     * @param filter             The letter in the text field of muscle
     * @param suggestionListView List of the default muscles
     */
    private void filterMusclesSuggestions(String filter, @NotNull ListView<String> suggestionListView) {
        List<String> filteredSuggestions = getSuggestions().stream()
                .filter(suggestion -> suggestion.toLowerCase().startsWith(filter.toLowerCase()))
                .toList();
        suggestionListView.setItems(FXCollections.observableArrayList(filteredSuggestions));
    }

    /**
     * Listens for changes in the timer checkbox. If the timer checkbox is selected, it disables the sets and
     * reps text fields and enables the time text field. If the timer checkbox is deselected, it
     * disables the time text field and enables the sets and reps text fields.
     */
    private void timerCheck() {
        timerCheckbox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (Boolean.TRUE.equals(newValue)) {
                setsTextField.setDisable(true);
                repsTextField.setDisable(true);
                timeTextField.setDisable(false);
            } else {
                timeTextField.setDisable(true);
                setsTextField.setDisable(false);
                repsTextField.setDisable(false);
            }
        });
    }

    /**
     * Modify an already existing exercise by prefilling the exercise creation fields with the information of
     * the last selected exercise. The exercise will be modified when saving it again with the same name.
     */
    public void modifyExercise() {
        Exercise lastExerciseSelected = listener.getLastExerciseSelected();
        exerciseNameTextField.setText(lastExerciseSelected.getName());
        exerciseDescriptionTextArea.setText(lastExerciseSelected.getDescription());
        exerciseDifficultyComboBox.setValue(lastExerciseSelected.getDifficulty());
        timerCheckbox.setSelected(lastExerciseSelected.getExerciseTimer());
        setsTextField.setText(String.valueOf(lastExerciseSelected.getExerciseSets()));
        repsTextField.setText(String.valueOf(lastExerciseSelected.getExerciseReps()));
    }

    /**
     * Delete the selected exercise and reload display
     */
    public void deleteExercise() {
        Exercise lastExerciseSelected = listener.getLastExerciseSelected();
        listener.deleteExerciseInDatabase(lastExerciseSelected.getName());
        this.exerciseResetDefaultMenu();

    }

    /**
     * Checks if all fields for new exercise creation are filled
     * If not all fields are filled then a colored border is displayed to show which ones are necessary
     * @return true if all fields are filled
     */
    public boolean isAnyExerciseFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(exerciseNameTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(exerciseDescriptionTextArea);
        isAnyFieldEmpty |= ViewUtils.isComboEmpty(exerciseDifficultyComboBox);
        if (timerCheckbox.isSelected()) {
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(timeTextField);
        } else {
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(setsTextField);
            isAnyFieldEmpty |= ViewUtils.isFieldEmpty(repsTextField);
        }
        return isAnyFieldEmpty;
    }

    /**
     * Reset all previous inputs for a clean interface in the exercise menu
     */
    public void resetExerciseFields() {
        timerCheckbox.setSelected(false);
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        exerciseDifficultyComboBox.setStyle("");
        exerciseMusclesSelectedLabel.setText("");
        ViewUtils.resetField(exerciseNameTextField);
        ViewUtils.resetField(exerciseWorkedMusclesTextField);
        ViewUtils.resetField(exerciseDescriptionTextArea);
        ViewUtils.resetField(repsTextField);
        ViewUtils.resetField(setsTextField);
        ViewUtils.resetField(timeTextField);
        timeTextField.setDisable(true);
    }

    /**
     * Resets the menu to its default appearance and settings
     */
    @FXML
    public void exerciseResetDefaultMenu() {
        ExerciseViewGridManager.updateExerciseGrid(exerciseGrid, listener, exerciseDetailsLabel, exerciseModifyButton, exerciseDeleteButton);
        resetExerciseFields();
        imagePath = "";
        exerciseModifyButton.setVisible(false);
        exerciseDeleteButton.setVisible(false);
        exerciseDetailsLabel.setText("");
        this.musclesUsed = "";
        imagePath = IMAGE_PATH;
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
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
        musicViewController.musicMenu.setVisible(false);
        this.exerciseResetDefaultMenu();
    }

    /**
     * Opens a new file browser window to select an image.
     * This image is used for the exercise icon. If no image is selected then a default one is used.
     */
    public void loadImagePath() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose exercise image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg")
        );
        File chosenFile = fileChooser.showOpenDialog(new Stage());
        if (chosenFile == null){
            imagePath = IMAGE_PATH;
        } else {
            imagePath = chosenFile.getAbsolutePath();
        }
        imagePathLabel.setText(imagePath);
    }

    /**
     * Interface necessary to interact with view controller
     * Implemented by {@link controller.ExerciseController}
     */
    public interface ExerciseViewListener {
        void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails, String imagePath);
        void addFirstExercise();
        String[] getAllMuscles();
        void deleteExerciseInDatabase(String exerciseName);
        List<Exercise> getExercises();
        String[] getExerciseNames();
        Exercise getExerciseByName(String exerciseName);
        Exercise getLastExerciseSelected();
        void setLastExerciseSelected(Exercise lastExerciseSelected);


    }
}