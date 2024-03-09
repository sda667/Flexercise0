package controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import org.jetbrains.annotations.NotNull;
import javafx.collections.FXCollections.*;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class DisplayController {

    private int currentColumnIndex = 0;
    private int currentRowIndex = 0;

    @FXML
    private GridPane programGrid;
    @FXML
    private Label musclesSelected;

    @FXML
    private GridPane exerciseGrid;

    @FXML
    private VBox exerciseMenu;
    @FXML
    private VBox programMenu;

    @FXML
    private Label exerciseDetailsLabel;

    @FXML
    private VBox newExercisePane;
    @FXML
    private VBox newProgramPane;

    @FXML
    private TextField exerciseNameTextField;

    @FXML
    private TextField workedMusclesTextField;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private ComboBox<String> exerciseDifficultyComboBox;

    @FXML
    private TextField programNameTextField;

    @FXML
    private TextArea descriptionTextAreaPro;

    @FXML
    public ComboBox<String> programDifficultyComboBox;


    private final List<Exercise> exercises = new ArrayList<>();

    @FXML
    protected void showExercisePane() {
        newProgramPane.setVisible(false);
        this.resetExerciseFields();
        newExercisePane.setVisible(true);
    }

    private String autoCompleteVariable = "";


   private String musclesUsed;

    List<String> muscles = new ArrayList<>();




    @FXML
    public void initialize() {
        ExerciseDatabase database = new ExerciseDatabase();



        // Add a listener to the textProperty of workedMusclesTextField
        database.connect();


        //List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));
        List<String> suggestions = Arrays.asList(database.getAllMuscles());


        ListView<String> suggestionListView = new ListView<>(FXCollections.observableArrayList(suggestions));
        workedMusclesTextField.textProperty().addListener(new ChangeListener<>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                // Update the autoCompleteVariable whenever the text changes
                autoCompleteVariable = newValue;
                System.out.println(autoCompleteVariable);

                // Perform auto-completion logic
                List<String> filteredSuggestions = suggestions.stream()
                        .filter(suggestion -> suggestion.toLowerCase().startsWith(autoCompleteVariable.toLowerCase()))
                        .collect(Collectors.toList());

                // Update the suggestionListView with filtered suggestions
                suggestionListView.setItems(FXCollections.observableArrayList(filteredSuggestions));}
        });

        // Create a ListView to display suggestions
        suggestionListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Set up a popup to display the suggestions
        Popup suggestionPopup = new Popup();
        suggestionPopup.setAutoHide(true);
        suggestionPopup.getContent().add(suggestionListView);

        // Add a listener to the suggestionListView to handle selection
        suggestionListView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {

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
                musclesSelected.setText(musclesUsed);
                System.out.println(newValue);
                // Close the suggestionPopup
                suggestionPopup.hide();
            }

        })
        ;

        // Add a listener to the workedMusclesTextField to show the suggestionPopup
        workedMusclesTextField.setOnMouseClicked(event -> {
            suggestionPopup.show(workedMusclesTextField, event.getScreenX(), event.getScreenY());
        });

    }

    @FXML
    protected void hideExercisePane() {
        newExercisePane.setVisible(false);
        this.resetExerciseFields();
    }
    @FXML
    protected void showProgramPane() {
        newExercisePane.setVisible(false);
        this.resetProgramFields();
        newProgramPane.setVisible(true);
    }

    @FXML
    protected void hideProgramPane(){
        newProgramPane.setVisible(false);
        this.resetProgramFields();
    }

    @FXML
    protected void saveExercise() {
        String exerciseName = exerciseNameTextField.getText();
        String description = descriptionTextArea.getText();
        String difficulty = exerciseDifficultyComboBox.getValue();
        boolean isAnyFieldEmpty = false;

        if (exerciseNameTextField.getText().isEmpty()) {
            exerciseNameTextField.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            exerciseNameTextField.setStyle("-fx-border-color: lightgreen;");
        }

        //if (workedMusclesTextField.getText().isEmpty()) {
        //    workedMusclesTextField.setStyle("-fx-border-color: red;");
        //    isAnyFieldEmpty = true;
        //} else {
        //    workedMusclesTextField.setStyle("-fx-border-color: lightgreen;");
        //}

        if (descriptionTextArea.getText().isEmpty()) {
            descriptionTextArea.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            descriptionTextArea.setStyle("-fx-border-color: lightgreen;");
        }

        if (exerciseDifficultyComboBox.getValue() == null) {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            exerciseDifficultyComboBox.setStyle("-fx-border-color: lightgreen;");
        }

        if (!isAnyFieldEmpty) {
            Exercise exercise = new Exercise(exerciseName, description, difficulty);
            exercises.add(exercise);
            updateExerciseGrid(exercise);
            //updateExercises();
            Exercise currentExercise = new Exercise(exerciseName, description, difficulty,muscles);
            exercises.add(currentExercise);

            updateExercises();

            resetExerciseFields();

        }

    }

    @FXML
    protected void saveProgram(){
        String programName = programNameTextField.getText();
        String programDescription = descriptionTextAreaPro.getText();
        String difficultyValue = programDifficultyComboBox.getValue(); // obtenir la valeur de la ComboBox
        boolean isAnyFieldEmpty = false;

        if (programNameTextField.getText().isEmpty()) {
            programNameTextField.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            programNameTextField.setStyle("-fx-border-color: lightgreen;");
        }

        if (descriptionTextAreaPro.getText().isEmpty()) {
            descriptionTextAreaPro.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            descriptionTextAreaPro.setStyle("-fx-border-color: lightgreen;");
        }

        int programDifficulty = 0; // Initialiser avec une valeur par défaut ou appropriée
        if (difficultyValue == null || difficultyValue.isEmpty()) {
            programDifficultyComboBox.setStyle("-fx-border-color: red;"); // Mettre en évidence en rouge
            isAnyFieldEmpty = true;
        } else {
            try {
                programDifficulty = Integer.parseInt(difficultyValue);
                programDifficultyComboBox.setStyle("-fx-border-color: lightgreen;"); // Réinitialiser la couleur si valide
            } catch (NumberFormatException e) {
                programDifficultyComboBox.setStyle("-fx-border-color: red;"); // Mettre en évidence en rouge si ce n'est pas un nombre valide
                isAnyFieldEmpty = true;
                // Afficher un message d'erreur ou une alerte ici si nécessaire
            }
        }

        if (!isAnyFieldEmpty) {
            Program program = new Program(programName, programDescription, programDifficulty);
            System.out.print("program created");
            resetProgramFields();

        }
    }

    private void resetExerciseFields() {
        // Réinitialisation des champs d'exercice
        exerciseNameTextField.setText("");
        workedMusclesTextField.clear();
        muscles = new ArrayList<>();
        descriptionTextArea.setText("");
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        musclesSelected.setText("");
        musclesUsed = "";
    }

    private void resetProgramFields() {
        // Réinitialisation des champs de programme
        programNameTextField.setText("");
        descriptionTextAreaPro.setText("");
        programDifficultyComboBox.getSelectionModel().clearSelection();
    }

    private void updateExerciseGrid(Exercise newExercise){
        Button newExerciseButton = new Button(newExercise.getName());
        newExerciseButton.setPrefWidth(100);
        newExerciseButton.setPrefHeight(100);

        newExerciseButton.setOnAction(e -> showExerciseDetails(newExercise));

        // Add the new button to the GridPane at the current column and row indices
        GridPane.setColumnIndex(newExerciseButton, this.currentColumnIndex);
        GridPane.setRowIndex(newExerciseButton, this.currentRowIndex);
        exerciseGrid.getChildren().add(newExerciseButton);

        // Update the column and row indices for the next button
        currentColumnIndex++;
        if (currentColumnIndex >= 5) {
            currentColumnIndex = 0;
            currentRowIndex++;
        }

    }

    private void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty());
    }


    public void showProgramMenu() {
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
    }

    public void showExerciseMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(true);
    }
}
