package controller;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Popup;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class DisplayController {
    @FXML
    private BorderPane mainPane;

    @FXML
    private VBox sidePane;
    @FXML
    private VBox sidePanePro;

    @FXML
    private TextField exerciseNameTextField;

    @FXML
    private TextField workedMusclesTextField;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private ComboBox<String> difficultyComboBox;

    @FXML
    private TextField programNameTextField;

    @FXML
    private TextArea descriptionTextAreaPro;


    private final List<Exercise> exercises = new ArrayList<>();
    @FXML
    protected void showSidePaneEx() {
        sidePanePro.setVisible(false);
        this.resetExerciseFields();
        sidePane.setVisible(true);
    }
    @FXML
    protected void showSidePanePro() {
        sidePane.setVisible(false);
        this.resetProgramFields();
        sidePanePro.setVisible(true);
    }

    @FXML
    protected void closePro(){
        sidePanePro.setVisible(false);
        this.resetProgramFields();
    }

    @FXML
    protected void savePro(){
        String programName = programNameTextField.getText();
        String programDescription = descriptionTextAreaPro.getText();
    }

    @FXML
    protected void save() {
        String exerciseName = exerciseNameTextField.getText();
        String workedMuscles = workedMusclesTextField.getText();
        String description = descriptionTextArea.getText();
        String difficulty = difficultyComboBox.getValue();
        Exercise exercise = new Exercise(exerciseName, description, difficulty);
        exercises.add(exercise);
        updateExercises();
        resetExerciseFields();
    }

    @FXML
    private void close(){
        sidePane.setVisible(false);
    }

    private void resetExerciseFields() {
        // Réinitialisation des champs d'exercice
        exerciseNameTextField.setText("");
        workedMusclesTextField.setText("");
        descriptionTextArea.setText("");
        difficultyComboBox.getSelectionModel().clearSelection();
    }

    private void resetProgramFields() {
        // Réinitialisation des champs de programme
        programNameTextField.setText("");
        descriptionTextAreaPro.setText("");
    }

    private void updateExercises() {
        HBox hBox = new HBox(10);
        hBox.setPadding(new Insets(10));
        hBox.setAlignment(Pos.TOP_LEFT);
        for (Exercise exercise : exercises) {
            Rectangle rectangle = new Rectangle(100, 50);
            rectangle.setStyle("-fx-fill: lightgreen; -fx-stroke: black; -fx-stroke-width: 2px;");
            Text text = new Text(exercise.getName());
            StackPane stackPane = new StackPane(rectangle, text);
            stackPane.setOnMouseClicked(this::showExerciseDetails);
            hBox.getChildren().add(stackPane);
        }
        mainPane.setCenter(hBox);
    }
    private void showExerciseDetails(@NotNull MouseEvent mouseEvent) {
        StackPane stackPane = (StackPane) mouseEvent.getSource();
        Exercise exercise = exercises.get(stackPane.getChildren().indexOf(mouseEvent.getTarget()));
        Popup popup = new Popup();
        popup.setAutoHide(true);
        TextArea popupTextArea = new TextArea();
        popupTextArea.setEditable(false);
        popupTextArea.setPrefWidth(200);
        popupTextArea.setWrapText(true);
        popupTextArea.setText("Name : " + exercise.getName() + "\n"
                + "Description : " + exercise.getDescription() + "\n"
                + "Difficulty : " + exercise.getDifficulty());

        popup.getContent().add(popupTextArea);
        popup.show(mainPane.getScene().getWindow(), mouseEvent.getSceneX(), mouseEvent.getSceneY());

    }
}
