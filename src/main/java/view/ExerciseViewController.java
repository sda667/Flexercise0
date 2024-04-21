package view;
import controller.DatabaseException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Popup;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ExerciseViewController extends ExerciseViewBase {
    @FXML
    protected ProgramViewController programViewController;
    protected Parent exerciseRoot;

    public ExerciseViewController() throws DatabaseException {
    }

    public void setProgramViewController(ProgramViewController programViewController) {
        this.programViewController = programViewController;
    }
    public void setParent(Parent exerciseRoot) {
        this.exerciseRoot = exerciseRoot;
    }
    @FXML
    public void initialize() throws DatabaseException {
        setupMusclesSuggestions();
        timerCheck();
        initializeExercisesFromDatabaseToGrid();
    }

    /**
     * Check if the combo box is empty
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
        if (timerCheckbox.isSelected()) {
            isAnyFieldEmpty |= isFieldEmpty(timeTextField);
        } else {
            isAnyFieldEmpty |= isFieldEmpty(setsTextField);
            isAnyFieldEmpty |= isFieldEmpty(repsTextField);
        }

        return isAnyFieldEmpty;
    }
    /**
     * Gather inputs and save exercise
     */
    @FXML
    protected void saveExercise() throws DatabaseException {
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
            listener.saveExercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
        }
    }
    /**
     * Closes side pane on the left of the window to add new exercises
     */
    @FXML
    protected void hideNewExercisePane() {
        newExercisePane.setVisible(false);
        resetExerciseFields();
    }
    /**
     * Reset all previous inputs for a clean interface in the exercise menu
     */
    public void resetExerciseFields() {
        exerciseNameTextField.setText("");
        exerciseWorkedMusclesTextField.clear();
        muscles = new ArrayList<>();
        exerciseDescriptionTextArea.setText("");
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        exerciseMusclesSelected.setText("");
        musclesUsed = "";
        exerciseDifficultyComboBox.setStyle("");
        exerciseDescriptionTextArea.setStyle("");
        exerciseNameTextField.setStyle("");
        exerciseWorkedMusclesTextField.setStyle("");
        setsTextField.setText("");
        repsTextField.setText("");
        timerCheckbox.setSelected(false);
        timeTextField.setText("");
        setsTextField.setDisable(false);
        repsTextField.setDisable(false);
        timeTextField.setDisable(false);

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
        exerciseDatabase.addFirstExercise("FirstTest", muscles_list, "Blank Exercise", "Easy", true, 10, 0, 0);

        //List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));
        return Arrays.asList(exerciseDatabase.getAllMuscles());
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

    private void initializeComboBox() throws DatabaseException {
        programExerciseListComboBox.getItems().clear();
        String[] exerciseListDB = exerciseDatabase.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(exerciseListDB);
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
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    protected void showNewExercisePane() {
        resetExerciseFields();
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
        exerciseDatabase.deleteExercise(lastExerciseSelected.getName());
        resetDetailsLabels();
        updateExerciseGrid();
    }
    /**
     * Adds a new exercise to the list of exercises, updates the exercise list combo box,
     * updates the exercise grid, and resets the exercise fields.
     *
     */
    @FXML
    public void addExercise() throws DatabaseException {
        programViewController.initializeComboBox();
        this.updateExerciseGrid();
        resetExerciseFields();
    }
    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList(){
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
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
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        exerciseRoot.toFront();
        exerciseMenu.setVisible(true);
        programViewController.sessionMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        exerciseModifyButton.setVisible(false);
//        programViewController.sessionDetailsScrollPane.setVisible(false);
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


