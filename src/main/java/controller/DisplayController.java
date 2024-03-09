package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.Program;

import java.util.ArrayList;
import java.util.List;


public class DisplayController {

    private int currentColumnIndex = 0;
    private int currentRowIndex = 0;

    @FXML
    private GridPane programGrid;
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
        String workedMuscles = workedMusclesTextField.getText();
        String description = descriptionTextArea.getText();
        String difficulty = exerciseDifficultyComboBox.getValue();
        boolean isAnyFieldEmpty = false;

        if (exerciseNameTextField.getText().isEmpty()) {
            exerciseNameTextField.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            exerciseNameTextField.setStyle("-fx-border-color: lightgreen;");
        }

        if (workedMusclesTextField.getText().isEmpty()) {
            workedMusclesTextField.setStyle("-fx-border-color: red;");
            isAnyFieldEmpty = true;
        } else {
            workedMusclesTextField.setStyle("-fx-border-color: lightgreen;");
        }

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
        workedMusclesTextField.setText("");
        descriptionTextArea.setText("");
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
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
