package controller;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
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
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DisplayController {
    @FXML
    private Label musclesSelected;

    @FXML
    private BorderPane mainPane;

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


    private final List<Exercise> exercises = new ArrayList<>();

    @FXML
    protected void showSidePane() {
        sidePane.setVisible(true);
    }

    private String autoCompleteVariable = "";


   private String musclesUsed;


    @FXML
    public void initialize() {

        // Add a listener to the textProperty of workedMusclesTextField

        List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));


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
                if (musclesUsed == null && newValue != null){
                    musclesUsed = newValue + '\n';
                }
                else if(newValue != null){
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
    protected void save() {
        String exerciseName = exerciseNameTextField.getText();
        String workedMuscles = workedMusclesTextField.getText();
        String description = descriptionTextArea.getText();
        String difficulty = difficultyComboBox.getValue();
        Exercise exercise = new Exercise(exerciseName, description, difficulty);
        exercises.add(exercise);
        updateExercises();
        reinitialiseField();
    }

    @FXML
    private void close(){
        sidePane.setVisible(false);
    }

    private void reinitialiseField() {
        // Réinitialisation des champs
        exerciseNameTextField.setText("");
        workedMusclesTextField.clear();
        descriptionTextArea.setText("");
        difficultyComboBox.getSelectionModel().clearSelection();
        musclesSelected.setText("");
        musclesUsed = "";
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
