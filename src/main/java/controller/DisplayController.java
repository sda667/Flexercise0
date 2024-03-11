package controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
import org.jetbrains.annotations.NotNull;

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

    @FXML
    protected void showNewExercisePane() {
        newProgramPane.setVisible(false);
        this.resetExerciseFields();
        newExercisePane.setVisible(true);
    }

    private String autoCompleteVariable = "";


    private String musclesUsed;

    List<String> muscles = new ArrayList<>();




    @FXML
    public void initialize() {

        List<String> suggestions = getSuggestions();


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

    @NotNull
    private static List<String> getSuggestions() {
        ExerciseDatabase database = new ExerciseDatabase();

        // Add a listener to the textProperty of workedMusclesTextField
        database.connect();
        database.createExerciseTable();
        String[] muscles_list = {"Biceps", "Triceps", "Quadriceps"};
        database.addNewExercise("FirstTest", muscles_list, "Blank Exercise", "Easy");


        //List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));
        return Arrays.asList(database.getAllMuscles());
    }

    @FXML
    protected void hideNewExercisePane() {
        newExercisePane.setVisible(false);
        this.resetExerciseFields();
    }
    @FXML
    protected void showNewProgramPane() {
        newExercisePane.setVisible(false);
        this.resetProgramFields();
        newProgramPane.setVisible(true);
    }

    @FXML
    protected void hideNewProgramPane() {
        newProgramPane.setVisible(false);
        this.resetProgramFields();
    }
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

    @FXML
    protected boolean isExerciseMusclesEmpty() {
        if (exerciseWorkedMusclesTextField.getText().isEmpty()) {
            exerciseWorkedMusclesTextField.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseWorkedMusclesTextField.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    protected boolean isExerciseDescriptionEmpty() {
        if (exerciseDescriptionTextArea.getText().isEmpty()) {
            exerciseDescriptionTextArea.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseDescriptionTextArea.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    protected boolean isExerciseDifficultyEmpty() {
        if (exerciseDifficultyComboBox.getValue() == null) {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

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
    @FXML
    protected void saveExercise() {
        /*
        Check if any field is empty and if not, add the exercise to the list
         */
        String exerciseName = exerciseNameTextField.getText();
        String description = exerciseDescriptionTextArea.getText();
        String difficulty = exerciseDifficultyComboBox.getValue();
        boolean isAnyFieldEmpty;

        isAnyFieldEmpty = isAnyExerciseFieldEmpty();
        addExercise(isAnyFieldEmpty, exerciseName, description, difficulty, muscles);

    }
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

    @FXML
    protected boolean isDifficultyEmpty(String difficultyValue) {
        if (difficultyValue == null || difficultyValue.isEmpty()) {
            programDifficultyComboBox.setStyle("-fx-border-color: red;"); // Mettre en évidence en rouge
            return true;
        } else {
            try {
                programDifficultyComboBox.setStyle("-fx-border-color: lightgreen;"); // Réinitialiser la couleur si valide
            } catch (NumberFormatException e) {
                programDifficultyComboBox.setStyle("-fx-border-color: red;"); // Mettre en évidence en rouge si ce n'est pas un nombre valide
                return true;
                // Afficher un message d'erreur ou une alerte ici si nécessaire
            }
        }
        return false;
    }

    @FXML
    protected boolean isAnyProgramFieldEmpty() {
        boolean isProgramNameEmpty;
        boolean isProgramDescriptionEmpty;
        boolean isProgramListLabelEmpty;
        boolean isDifficultyEmpty;
        isProgramNameEmpty = isProgramNameEmpty();
        isProgramDescriptionEmpty = isProgramDescriptionEmpty();
        isProgramListLabelEmpty = isProgramListLabelEmpty();
        String difficultyValue = programDifficultyComboBox.getValue(); // obtenir la valeur de la ComboBox
        isDifficultyEmpty = isDifficultyEmpty(difficultyValue);
        return (isProgramNameEmpty || isProgramDescriptionEmpty || isProgramListLabelEmpty || isDifficultyEmpty);
    }

    @FXML
    private void addProgram(boolean isAnyFieldEmpty, String programName, String programDescription, int programDifficulty) {
        if (!isAnyFieldEmpty) {
            Program currentProgram = new Program(programName, programDescription, programDifficulty);
            currentProgram.setExerciseList(programExerciseListLabel.getText().split("\n"));
            this.programs.add(currentProgram);
            this.updateProgramsGrid(currentProgram);
            //TODO update database
            resetProgramFields();

        }
    }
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

    private void resetExerciseFields() {
        // Réinitialisation des champs d'exercice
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

    private void resetProgramFields() {
        // Réinitialisation des champs de programme
        programNameTextField.setText("");
        programDescriptionTextArea.setText("");
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programDescriptionTextArea.setStyle("");
        programNameTextField.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListLabel.setText("");
    }

    private void resetDetailsLabels(){
        programDetailsLabel.setText("");
        exerciseDetailsLabel.setText("");
    }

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

    private void updateExerciseGrid(){
        exerciceCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        for (Exercise exercise : exercises){
            addExerciseToGrid(exercise);
        }
    }


    private void updateProgramsGrid(Program newProgram) {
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

    private void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty());
        exerciseModifyButton.setVisible(true);
        lastExerciseSelected = selectedExercise;
    }

    private void showProgramDetails(Program selectedProgram) {
        programDetailsLabel.setText("Name : " + selectedProgram.getName() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + Arrays.toString(selectedProgram.getExerciseList()) + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty());
    }


    public void showProgramMenu() {
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        this.resetDetailsLabels();
    }

    public void showExerciseMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(true);
        exerciseModifyButton.setVisible(false);
        this.resetDetailsLabels();
    }

    private void updateExerciseListComboBox(Exercise newExercise){
        ObservableList<String> items = programExerciseListComboBox.getItems();
        items.add(newExercise.getName());
    }

    public void updateSelectedExercisesList() {
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }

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
