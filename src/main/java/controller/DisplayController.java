package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class DisplayController {

    private int exerciceCurrentColumnIndex = 0;
    private int exerciseCurrentRowIndex = 0;

    private int programCurrentColumnIndex = 0;
    private int programCurrentRowIndex = 0;

    @FXML
    private GridPane programGrid;
    @FXML
    private Label exerciseMusclesSelected;

    @FXML
    private GridPane exerciseGrid;

    @FXML
    private VBox exerciseMenu;
    @FXML
    private VBox programMenu;

    @FXML
    private Label exerciseDetailsLabel;
    @FXML
    private Label programDetailsLabel;

    @FXML
    private VBox newExercisePane;
    @FXML
    private VBox newProgramPane;

    @FXML
    private TextField exerciseNameTextField;

    @FXML
    private TextField exerciseWorkedMusclesTextField;

    @FXML
    private TextArea exerciseDescriptionTextArea;

    @FXML
    private ComboBox<String> exerciseDifficultyComboBox;

    @FXML
    private TextField programNameTextField;

    @FXML
    private TextArea programDescriptionTextArea;

    @FXML
    private ComboBox<String> programExerciseListComboBox;
    @FXML
    private Label programExerciseListLabel;


    @FXML
    private ComboBox<String> programDifficultyComboBox;

    @FXML
    private Button exerciseModifyButton;

    private Exercise lastExerciseSelected;


    private final List<Exercise> exercises = new ArrayList<>();
    private final List<Program> programs = new ArrayList<>();


    private String autoCompleteVariable = "";


    private String musclesUsed;

    List<String> muscles = new ArrayList<>();


    /**
     * Connects to database and performs all initializing functions
     */
    @FXML
    public void initialize() {

        ExerciseDatabase database = new ExerciseDatabase();

        // Add a listener to the textProperty of workedMusclesTextField
        database.connect();
        database.createExerciseTable();
        String[] muscles_list = {
                "Pectoralis major",
                "Latissimus dorsi",
                "Deltoids",
                "Biceps",
                "Triceps",
                "Rectus abdominis",
                "Obliques",
                "Quadriceps",
                "Hamstrings",
                "Gluteus maximus",
                "Gastrocnemius",
                "Soleus",
                "Trapezius",
                "Rhomboids",
                "Erector spinae",
                "Serratus anterior",
                "Transverse abdominis",
                "Adductors",
                "Abductor muscles",
                "Tibialis anterior"};
        database.addNewExercise("FirstTest", muscles_list, "Blank Exercise", "Easy");


        //List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));
        List<String> suggestions = Arrays.asList(database.getAllMuscles());


        ListView<String> suggestionListView = new ListView<>(FXCollections.observableArrayList(suggestions));
        exerciseWorkedMusclesTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            // Update the autoCompleteVariable whenever the text changes
            autoCompleteVariable = newValue;
            System.out.println(autoCompleteVariable);

            // Perform auto-completion logic
            List<String> filteredSuggestions = suggestions.stream()
                    .filter(suggestion -> suggestion.toLowerCase().startsWith(autoCompleteVariable.toLowerCase()))
                    .collect(Collectors.toList());

            // Update the suggestionListView with filtered suggestions
            suggestionListView.setItems(FXCollections.observableArrayList(filteredSuggestions));});

        // Create a ListView to display suggestions
        suggestionListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Set up a popup to display the suggestions
        Popup suggestionPopup = new Popup();
        suggestionPopup.setAutoHide(true);
        suggestionPopup.getContent().add(suggestionListView);

        // Add a listener to the suggestionListView to handle selection
        suggestionListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {

            // Set the selected suggestion in the workedMusclesTextField
            TextField workedMusclesTextField = new TextField();
            workedMusclesTextField.setText(newValue);
            if (musclesUsed == null && newValue != null && !muscles.contains(newValue)){
                muscles.add(newValue);
                musclesUsed += newValue + '\n';
            }
            else if(newValue != null && !muscles.contains(newValue)){
                muscles.add(newValue);
                musclesUsed += newValue + '\n';}
            exerciseMusclesSelected.setText(musclesUsed);
            // Close the suggestionPopup
            suggestionPopup.hide();
        })
        ;

        // Add a listener to the workedMusclesTextField to show the suggestionPopup
        exerciseWorkedMusclesTextField.setOnMouseClicked(event -> suggestionPopup.show(exerciseWorkedMusclesTextField, event.getScreenX(), event.getScreenY()));

    }

    /**
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    protected void showNewExercisePane() {
        newProgramPane.setVisible(false);
        this.resetExerciseFields();
        newExercisePane.setVisible(true);
    }

    /**
     * Closes side pane on the left of the window to add new exercises
     */
    @FXML
    protected void hideNewExercisePane() {
        newExercisePane.setVisible(false);
        this.resetExerciseFields();
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        newExercisePane.setVisible(false);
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
     * Checks if name field for new exercise is empty and changes border color to green or red accordingly
     * @return true if name field for new exercise is empty, else false
     */
    @FXML
    protected boolean isExerciseNameEmpty() {
        if (exerciseNameTextField.getText().isEmpty()) {
            exerciseNameTextField.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseNameTextField.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if muscle worked field for new exercise is empty and changes border color to green or red accordingly
     * @return true if muscle worked field for new exercise is empty, else false
     */
    @FXML
    protected boolean isExerciseMusclesEmpty() {
        return false;
        //if (exerciseMusclesSelected.getText().isEmpty()) {
        //    exerciseWorkedMusclesTextField.setStyle("-fx-border-color: red;");
        //    return true;
        //} else {
        //    exerciseWorkedMusclesTextField.setStyle("-fx-border-color: lightgreen;");
        //}
        //return false;
    }

    /**
     * Checks if exercise description field for new exercise is empty and changes border color to green or red accordingly
     * @return true if exercise description field for new exercise is empty, else false
     */
    protected boolean isExerciseDescriptionEmpty() {
        if (exerciseDescriptionTextArea.getText().isEmpty()) {
            exerciseDescriptionTextArea.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseDescriptionTextArea.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if exercise difficulty field for new exercise is empty and changes border color to green or red accordingly
     * @return true if exercise difficulty field for new exercise is empty, else false
     */
    protected boolean isExerciseDifficultyEmpty() {
        if (exerciseDifficultyComboBox.getValue() == null) {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if all fields for new exercise creation are filled
     * @return true if any field is empty, false otherwise
     */
    @FXML
    protected boolean isAnyExerciseFieldEmpty() {
        boolean isExerciseNameEmpty;
        boolean isExerciseMusclesEmpty;
        boolean isExerciseDescriptionEmpty;
        boolean isExerciseDifficultyEmpty;
        isExerciseNameEmpty = isExerciseNameEmpty();
        isExerciseMusclesEmpty = isExerciseMusclesEmpty();
        isExerciseDescriptionEmpty = isExerciseDescriptionEmpty();
        isExerciseDifficultyEmpty = isExerciseDifficultyEmpty();
        return (isExerciseNameEmpty || isExerciseMusclesEmpty || isExerciseDescriptionEmpty || isExerciseDifficultyEmpty);
    }

    /**
     * Add a new exercise according to parameter checks
     * @param isAnyFieldEmpty Check that all fields are filled
     * @param exerciseName Name of exercise
     * @param description Description of exercise
     * @param difficulty Difficulty of exercise
     * @param muscles Muscles worked by exercise
     */
    @FXML
    protected void addExercise(boolean isAnyFieldEmpty, String exerciseName, String description, String difficulty, List<String> muscles) {
        if (!isAnyFieldEmpty) {
            Exercise currentExercise = new Exercise(exerciseName, description, difficulty, muscles);
            this.exercises.add(currentExercise);
            this.updateExerciseListComboBox(currentExercise);
            this.updateExerciseGrid();
            //TODO update database
            resetExerciseFields();
        }
    }


    /**
     * Gather inputs and save exercise
     */
    @FXML
    protected void saveExercise() {
        String exerciseName = exerciseNameTextField.getText();
        String description = exerciseDescriptionTextArea.getText();
        String difficulty = exerciseDifficultyComboBox.getValue();
        boolean isAnyFieldEmpty;

        isAnyFieldEmpty = isAnyExerciseFieldEmpty();
        addExercise(isAnyFieldEmpty, exerciseName, description, difficulty, muscles);

    }

    /**
     * Checks if name field for new program is empty and changes border color to green or red accordingly
     * @return true if name field for new program is empty, else false
     */
    @FXML
    protected boolean isProgramNameEmpty(){
        if (programNameTextField.getText().isEmpty()) {
            programNameTextField.setStyle("-fx-border-color: red;");
            return true;
        } else {
            programNameTextField.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if description field for new program is empty and changes border color to green or red accordingly
     * @return true if description field for new program is empty, else false
     */
    @FXML
    protected boolean isProgramDescriptionEmpty(){
        if (programDescriptionTextArea.getText().isEmpty()) {
            programDescriptionTextArea.setStyle("-fx-border-color: red;");
            return true;
        } else {
            programDescriptionTextArea.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if exercise list for new program is empty and changes border color to green or red accordingly
     * @return true if exercise list for new program is empty, else false
     */
    @FXML
    protected boolean isProgramListLabelEmpty(){
        if (programExerciseListLabel.getText().isEmpty()) {
            programExerciseListComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            programExerciseListComboBox.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if difficulty field for new program is empty and changes border color to green or red accordingly
     * @return true if difficulty field for new program is empty, else false
     */
    @FXML
    protected boolean isDifficultyEmpty(String difficultyValue) {
        if (difficultyValue == null || difficultyValue.isEmpty()) {
            programDifficultyComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            try {
                programDifficultyComboBox.setStyle("-fx-border-color: lightgreen;");
            } catch (NumberFormatException e) {
                programDifficultyComboBox.setStyle("-fx-border-color: red;");
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if all fields for new program creation are filled
     * @return true if any fields is empty, false otherwise
     */
    @FXML
    protected boolean isAnyProgramFieldEmpty() {
        boolean isProgramNameEmpty;
        boolean isProgramDescriptionEmpty;
        boolean isProgramListLabelEmpty;
        boolean isDifficultyEmpty;
        isProgramNameEmpty = isProgramNameEmpty();
        isProgramDescriptionEmpty = isProgramDescriptionEmpty();
        isProgramListLabelEmpty = isProgramListLabelEmpty();
        String difficultyValue = programDifficultyComboBox.getValue();
        isDifficultyEmpty = isDifficultyEmpty(difficultyValue);
        return (isProgramNameEmpty || isProgramDescriptionEmpty || isProgramListLabelEmpty || isDifficultyEmpty);
    }

    /**
     * Add a new program according to parameter checks
     * @param isAnyFieldEmpty Check that all fields are filled
     * @param programName Program name
     * @param programDescription Program description
     * @param programDifficulty Program difficulty
     */
    @FXML
    private void addProgram(boolean isAnyFieldEmpty, String programName, String programDescription, int programDifficulty) {
        if (!isAnyFieldEmpty) {
            Program currentProgram = new Program(programName, programDescription, programDifficulty);
            currentProgram.setExerciseList(programExerciseListLabel.getText().split("\n"));
            this.programs.add(currentProgram);
            this.addProgramToGrid(currentProgram);
            //TODO update database
            resetProgramFields();

        }
    }


    /**
     * Gather inputs and save program
     */
    @FXML
    protected void saveProgram(){
        /*
        Check if any field is empty and if not, add the program to the list
         */
        String programName = programNameTextField.getText();
        String programDescription = programDescriptionTextArea.getText();
        boolean isAnyFieldEmpty;
        int programDifficulty = 0;


        isAnyFieldEmpty = isAnyProgramFieldEmpty();
        addProgram(isAnyFieldEmpty, programName, programDescription, programDifficulty);
    }

    /**
     * Reset all previous inputs for a clean interface in the exercise menu
     */
    private void resetExerciseFields() {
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
    }

    /**
     * Remove exercise and program details from interface
     */
    private void resetDetailsLabels(){
        programDetailsLabel.setText("");
        exerciseDetailsLabel.setText("");
    }

    /**
     * Add an exercise to the grid in the exercise menu
     * @param newExercise Exercise being added
     */
    private void addExerciseToGrid(Exercise newExercise){
        Button newExerciseButton = new Button(newExercise.getName());
        newExerciseButton.setPrefWidth(100);
        newExerciseButton.setPrefHeight(100);

        newExerciseButton.setOnAction(e -> showExerciseDetails(newExercise));

        // Add the new button to the GridPane at the current column and row indices
        GridPane.setColumnIndex(newExerciseButton, this.exerciceCurrentColumnIndex);
        GridPane.setRowIndex(newExerciseButton, this.exerciseCurrentRowIndex);
        exerciseGrid.getChildren().add(newExerciseButton);

        // Update the column and row indices for the next button
        exerciceCurrentColumnIndex++;
        if (exerciceCurrentColumnIndex >= 5) {
            exerciceCurrentColumnIndex = 0;
            exerciseCurrentRowIndex++;
        }
    }

    /**
     * Reload exercise grid with all existing exercises
     */
    private void updateExerciseGrid(){
        exerciceCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        for (Exercise exercise : exercises){
            addExerciseToGrid(exercise);
        }
    }


    /**
     * Add a program to the grid in the program menu
     * @param newProgram Program being added
     */
    private void addProgramToGrid(Program newProgram) {
        Button newProgramButton = new Button(newProgram.getName());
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
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    private void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + selectedExercise.getMuscles() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty());
        exerciseModifyButton.setVisible(true);
        lastExerciseSelected = selectedExercise;
    }

    /**
     * Show details of a program on the app
     * @param selectedProgram Program with the details to be shown
     */
    private void showProgramDetails(Program selectedProgram) {
        programDetailsLabel.setText("Name : " + selectedProgram.getName() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + Arrays.toString(selectedProgram.getExerciseList()) + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty());
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        this.resetDetailsLabels();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(true);
        exerciseModifyButton.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Add new exercise to list of known exercises that can be selected when creating a program
     * @param newExercise Exercise to be added
     */
    private void updateExerciseListComboBox(Exercise newExercise){
        ObservableList<String> items = programExerciseListComboBox.getItems();
        items.add(newExercise.getName());
    }

    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList() {
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }

    /**
     * Modify an already existing exercise by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyExercise() {
        showNewExercisePane();
        exerciseNameTextField.setText(lastExerciseSelected.getName());
        exerciseDescriptionTextArea.setText(lastExerciseSelected.getDescription());
        exerciseDifficultyComboBox.setValue(lastExerciseSelected.getDifficulty());
        exercises.remove(lastExerciseSelected);
        resetDetailsLabels();
        updateExerciseGrid();
        //TODO remove from database
    }
}
