package view.exerciseView;

import controller.ExerciseController;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import org.jetbrains.annotations.NotNull;
import view.exerciseView.ExerciseViewController.ExerciseViewListener;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Objects;

/**
 * Class used to manage the grid of exercises in the exercise view
 */
public class ExerciseViewGridManager {
    private ExerciseViewGridManager(){
        //Non public constructor
    }
    // STATIC VARIABLES TO KEEP TRACK OF THE CURRENT COLUMN AND ROW INDICES
    protected static int exerciseCurrentColumnIndex = 0;
    protected static int exerciseCurrentRowIndex = 0;
    protected static ExerciseViewListener listener;
    protected static final int MAX_INDEX = 4;

    /**
     * Set the listener for the exercise view controller
     * @param listener ExerciseViewListener
     */
    public static void  setListener(ExerciseViewListener listener) { ExerciseViewGridManager.listener = listener; }


    /**
     * Create a button for an exercise
     * @param exerciseName Name of the exercise
     * @param listener ExerciseViewListener
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     * @return Button
     */
    @NotNull
    private static Button createExerciseButton(String exerciseName, ExerciseViewListener listener, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        Exercise selectedExercise = getSelectedExercise(exerciseName, listener);
        Button newExerciseButton = setupButton(selectedExercise.getName(), selectedExercise.getImage());
        setButtonAction(newExerciseButton, selectedExercise, exerciseDetailsLabel, exerciseModifyButton);
        newExerciseButton.getStyleClass().add("colored-button");

        return newExerciseButton;
    }

    /**
     * Get the exercise with the name
     * @param exerciseName Name of the exercise
     * @param listener ExerciseViewListener
     * @return Exercise with the name
     */
    private static Exercise getSelectedExercise(String exerciseName, @NotNull ExerciseViewListener listener) {
        return listener.getExerciseByName(exerciseName);
    }

    /**
     * Set up a button with the exercise image and name
     * @param exerciseName Name of the exercise
     * @param imageData Image data of the exercise
     * @return Button with the exercise image and name
     */
    @NotNull
    private static Button setupButton(String exerciseName, byte[] imageData) {
        Label titre = new Label(exerciseName);
        titre.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold");
        Button newExerciseButton = new Button();
        newExerciseButton.setPrefSize(100, 100);
        newExerciseButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        newExerciseButton.setOnMouseEntered(e -> {
            newExerciseButton.setStyle("-fx-background-color: #504099");
        });
        newExerciseButton.setOnMouseExited(e -> {
            newExerciseButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        });
        ImageView imageView = createImageView(imageData);
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(imageView, titre);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(0);
        newExerciseButton.setGraphic(vbox);
        return newExerciseButton;
    }

    /**
     * Create an ImageView from image data
     * @param imageData Image data to create the ImageView
     * @return ImageView created from the image data
     */
    @NotNull
    private static ImageView createImageView(byte[] imageData) {
        Image image = new Image(new ByteArrayInputStream(imageData));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(70);
        imageView.setFitHeight(70);
        return imageView;
    }

    /**
     * Set the action of a button to show the details of an exercise
     * @param button Button to set the action on
     * @param selectedExercise Exercise to show the details of
     * @param exerciseDetailsLabel Label to display the details of the exercise
     * @param exerciseModifyButton Button to modify the exercise
     */
    private static void setButtonAction(@NotNull Button button, Exercise selectedExercise, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        button.setOnAction(e -> showExerciseDetails(selectedExercise, exerciseDetailsLabel, exerciseModifyButton));
    }

    /**
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    public static void showExerciseDetails(@NotNull Exercise selectedExercise, @NotNull Label exerciseDetailsLabel, @NotNull Button exerciseModifyButton) {
        if (selectedExercise.getExerciseTime() == 0) {
            setExerciseNoTimerDetails(selectedExercise, exerciseDetailsLabel);
        } else {
            setExerciseTimerDetails(selectedExercise, exerciseDetailsLabel);
        }
        exerciseModifyButton.setVisible(true);
        listener.setLastExerciseSelected(selectedExercise);
    }

    /**
     * Set the details of an exercise with a timer
     * @param selectedExercise Exercise with the details to be shown
     * @param exerciseDetailsLabel Label to display the details of the exercise
     */
    private static void setExerciseTimerDetails(@NotNull Exercise selectedExercise, @NotNull Label exerciseDetailsLabel) {
        String muscles = String.join(", ", selectedExercise.getMuscles()).replace("[", "").replace("]", "");
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + muscles + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty()+ "\n" +
                "Time : " + selectedExercise.getExerciseTime() + " seconds");
    }

    /**
     * Set the details of an exercise without a timer
     * @param selectedExercise Exercise with the details to be shown
     * @param exerciseDetailsLabel Label to display the details of the exercise
     */
    private static void setExerciseNoTimerDetails(@NotNull Exercise selectedExercise, @NotNull Label exerciseDetailsLabel) {
        String muscles = String.join(", ", selectedExercise.getMuscles()).replace("[", "").replace("]", "");
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + muscles + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty()+ "\n" +
                "Sets : " + selectedExercise.getExerciseSets()+ "\n" +
                "Reps : " + selectedExercise.getExerciseReps());
    }

    /**
     * Add an exercise to the grid in the exercise menu
     * @param newExercise Exercise being added
     */
    protected static synchronized void addExerciseToGrid(ExerciseViewListener listener, @NotNull Exercise newExercise, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = createExerciseButton(newExercise.getName(),listener, exerciseDetailsLabel, exerciseModifyButton);

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            updateGridIndex();
        }
    }

    /**
     * Update the exercise grid with the exercises from the database
     * @param exerciseGrid GridPane
     * @param listener ExerciseViewListener
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     */
    protected static synchronized void updateExerciseGrid(@NotNull GridPane exerciseGrid, @NotNull ExerciseViewListener listener, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        List<Exercise> allExercises = listener.getExercises();

        for (Exercise exercise : allExercises) {
            addExerciseToGrid(listener, exercise, exerciseDetailsLabel, exerciseModifyButton, exerciseGrid);
        }
    }

    /**
     * Initialize the exercises from the database to the grid
     * @param listener ExerciseViewListener
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     * @param exerciseGrid GridPane
     */
    public static void initializeExercisesFromDatabaseToGrid(@NotNull ExerciseViewListener listener, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) {
        String[] exerciseNames = listener.getExerciseNames();
        for (String exercise : exerciseNames) {
            if (!Objects.equals(exercise, "FirstTest")) {
                Button newExerciseButton = createExerciseButton(exercise, listener, exerciseDetailsLabel, exerciseModifyButton);
                GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
                GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
                exerciseGrid.getChildren().add(newExerciseButton);
                updateGridIndex();
            }
        }
    }

    /**
     * Update the current column and row indices for the grid
     */
    private static void updateGridIndex() {
        exerciseCurrentColumnIndex++;
        if (exerciseCurrentColumnIndex >= MAX_INDEX) {
            exerciseCurrentColumnIndex = 0;
            exerciseCurrentRowIndex++;
        }
    }
}
