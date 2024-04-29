package view.exerciseView;

import controller.DatabaseException;
import controller.ExerciseController;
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
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
    public Exercise lastExerciseSelected;
    protected final List<Exercise> exercises = new ArrayList<>();
    protected String autoCompleteVariable = "";
    protected String musclesUsed = "";
    protected List<String> muscles = new ArrayList<>();
    // CONTROLLERS
    public ExerciseController listener;
    private final ExerciseViewGridManager exerciseViewGridManager = new ExerciseViewGridManager();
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
     * Initialize the controller after its root element has been completely processed
     */
    public void initialize(){
        details.visibleProperty().bind(exerciseDetailsLabel.textProperty().isNotEmpty());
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
    protected void saveExercise() {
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
            ExerciseDetails exerciseDetails = new ExerciseDetails(hasTimer, time, sets, reps);
            listener.saveExercise(exerciseName, description, difficulty, muscles, exerciseDetails,imagePath);
            exerciseResetDefaultMenu();
        }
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
    private List<String> getSuggestions() throws DatabaseException {

        String[] musclesList = {"Pectoralis major", "Latissimus dorsi", "Deltoids", "Biceps", "Triceps", "Rectus abdominis",
                "Obliques", "Quadriceps", "Hamstrings", "Gluteus maximus", "Gastrocnemius", "Soleus", "Trapezius",
                "Rhomboids", "Erector spinae", "Serratus anterior", "Transverse abdominis", "Adductors", "Abductor muscles",
                "Tibialis anterior"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        listener.addFirstExercise("FirstTest", musclesList, "Blank Exercise", "Easy", exerciseDetails);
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
                throw new IllegalArgumentException("Erreur lors du filtrage des muscles : " + e.getMessage(), e);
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
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    private void initializeExercisesFromDatabaseToGrid() throws DatabaseException {
        ExerciseViewGridManager.initializeExercisesFromDatabaseToGrid(listener, exerciseDetailsLabel, exerciseModifyButton, exerciseGrid);
    }

    /**
     * Modify an already existing exercise by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyExercise() throws DatabaseException {
        exerciseNameTextField.setText(lastExerciseSelected.getName());
        exerciseDescriptionTextArea.setText(lastExerciseSelected.getDescription());
        exerciseDifficultyComboBox.setValue(lastExerciseSelected.getDifficulty());
        timerCheckbox.setSelected(lastExerciseSelected.getExerciseTimer());
        setsTextField.setText(String.valueOf(lastExerciseSelected.getExerciseSets()));
        repsTextField.setText(String.valueOf(lastExerciseSelected.getExerciseReps()));
        exercises.remove(lastExerciseSelected);
        listener.deleteExerciseInDatabase(lastExerciseSelected.getName());
        exerciseDetailsLabel.setText("");
        ExerciseViewGridManager.updateExerciseGrid(exerciseGrid, listener, exerciseDetailsLabel, exerciseModifyButton);
        exerciseModifyButton.setVisible(false);
    }
    /**
     * Resets the menu to its default appearance and settings
     */
    @FXML
    public void exerciseResetDefaultMenu() {
        ExerciseViewGridManager.updateExerciseGrid(exerciseGrid, listener, exerciseDetailsLabel, exerciseModifyButton);
        ExerciseTextFields exerciseTextFields = new ExerciseTextFields(exerciseNameTextField, exerciseWorkedMusclesTextField, exerciseDescriptionTextArea, setsTextField, repsTextField, timeTextField );
        ExerciseViewFieldsUtils.resetExerciseFields(exerciseTextFields, muscles, exerciseDifficultyComboBox, exerciseMusclesSelectedLabel, timerCheckbox);
        imagePath = "";
        exerciseModifyButton.setVisible(false);
        exerciseDetailsLabel.setText("");
        this.musclesUsed = "";
        exerciseModifyButton.setVisible(false);
        imagePath = "src/main/resources/images/default.png";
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
        this.exerciseResetDefaultMenu();
    }

    public void loadImagePath() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose exercise image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg")
        );
        File chosenFile = fileChooser.showOpenDialog(new Stage());
        if (chosenFile == null){
            imagePath = "src/main/resources/images/default.png";
        } else {
            imagePath = chosenFile.getAbsolutePath();
        }
        imagePathLabel.setText(imagePath);
    }

    public void exerciseImageMissing() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Default image not found");
        alert.setContentText("Couldn't load exercise image path.");
        alert.showAndWait();
    }

    public void exerciseSaveError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText("Error while saving exercise");
        alert.setContentText("There was an error while trying to save the exercise in the database.");
        alert.showAndWait();
    }

    public void databaseAccessError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setContentText("There was an error while trying to access the database. " +
                "You may need to restart the program to ensure correct functionality. " +
                "If the problem persists, please contact the developers.");
        alert.showAndWait();
    }
}


