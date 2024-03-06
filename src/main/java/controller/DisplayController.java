package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class DisplayController {
    @FXML
    private VBox sidePane;

    @FXML
    private TextField exerciseNameTextField;

    @FXML
    private TextField workedMusclesTextField;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private ComboBox<String> difficultyComboBox;

    @FXML
    private Button saveButton;

    @FXML
    protected void showSidePane() {
        sidePane.setVisible(true);
    }

    @FXML
    protected void save() {
        String exerciseName = exerciseNameTextField.getText();
        String workedMuscles = workedMusclesTextField.getText();
        String description = descriptionTextArea.getText();
        String difficulty = difficultyComboBox.getValue();

        System.out.println("Exercise Name: " + exerciseName);
        System.out.println("Worked Muscles: " + workedMuscles);
        System.out.println("Description: " + description);
        System.out.println("Difficulty: " + difficulty);



        reintiliaseField();
    }

    @FXML
    private void close(){
        sidePane.setVisible(false);
    }

    private void reintiliaseField() {
        // Réinitialisation des champs
        exerciseNameTextField.setText("");
        workedMusclesTextField.setText("");
        descriptionTextArea.setText("");
        difficultyComboBox.getSelectionModel().clearSelection();
    }
}
