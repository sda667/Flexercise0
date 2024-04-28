package view.exerciseView;

import com.almasb.fxgl.physics.SAT;
import controller.DatabaseException;
import controller.ExerciseController;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Objects;

public class ExerciseViewGridManager {
    // STATIC VARIABLES TO KEEP TRACK OF THE CURRENT COLUMN AND ROW INDICES
    protected static int exerciseCurrentColumnIndex = 0;
    protected static int exerciseCurrentRowIndex = 0;
    public static ExerciseViewController exerciseViewListener;

    public void setListener(ExerciseViewController listener) { ExerciseViewGridManager.exerciseViewListener = listener; }

    protected static int MAX_INDEX = 4;

    /**
     * Creates a new Button with the specified exercise name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the exercise when clicked.
     * @param exercise the name of the exercise associated with the button
     * @return the newly created Button
     * @throws RuntimeException if there is an issue accessing the exercise database
     */
    @NotNull
    public static Button createNewExerciseButton(String exercise, ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        Label titre = new Label(exercise);
        Button newExerciseButton = new Button();
        newExerciseButton.setPrefWidth(100);
        newExerciseButton.setPrefHeight(100);
        Exercise selectedExercise;
        try {
            selectedExercise = listener.getExerciseByName(exercise);
        } catch (DatabaseException exc) {
            throw new RuntimeException(exc);
        }
        Image image = new Image(new ByteArrayInputStream(selectedExercise.getImage()));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(70);
        imageView.setFitHeight(70);
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(imageView, titre);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(0);
        newExerciseButton.setGraphic(vbox);

        // Set the action for the button to show exercise details
        newExerciseButton.setOnAction(e -> {
            showExerciseDetails(selectedExercise, exerciseDetailsLabel, exerciseModifyButton);
        });
        return newExerciseButton;
    }

    /**
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    public static void showExerciseDetails(Exercise selectedExercise, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + selectedExercise.getMuscles() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty()+ "\n" +
                "Timer : " + selectedExercise.hasTimer()+ "\n" +
                "Time : " + selectedExercise.getTime()+ "\n" +
                "Sets : " + selectedExercise.getSets()+ "\n" +
                "Reps : " + selectedExercise.getReps())
        ;
        exerciseModifyButton.setVisible(true);
        exerciseViewListener.lastExerciseSelected = selectedExercise;
    }

    /**
     * Add an exercise to the grid in the exercise menu
     *
     * @param newExercise Exercise being added
     */
    protected static void addExerciseToGrid(ExerciseController listener,Exercise newExercise, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = createNewExerciseButton(newExercise.getName(),listener, exerciseDetailsLabel, exerciseModifyButton);

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            updateGridIndex(MAX_INDEX);
        }
    }

    /**
     * Reload exercise grid with all existing exercises
     */
    protected void updateExerciseGrid(GridPane exerciseGrid, ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton) throws DatabaseException {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        List<Exercise> allExercises = listener.getExercises();

        for (Exercise exercise : allExercises) {
            addExerciseToGrid(listener, exercise, exerciseDetailsLabel, exerciseModifyButton, exerciseGrid);
        }
    }

    /**
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    public static void initializeExercisesFromDatabaseToGrid(ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) throws DatabaseException {
        try {
            String[] ExerciseNames = listener.getExerciseNames();
            for (String exercise : ExerciseNames) {
                if (!Objects.equals(exercise, "FirstTest")) {
                    Button newExerciseButton = createNewExerciseButton(exercise, listener, exerciseDetailsLabel, exerciseModifyButton);
                    GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
                    GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
                    exerciseGrid.getChildren().add(newExerciseButton);
                    updateGridIndex(MAX_INDEX);
                }
            }
        } catch (DatabaseException e) {
            throw new DatabaseException("An error occurred when retrieving the exercises in the DB. Please reload the program", e);
        }
    }
    private static void updateGridIndex(int max_index) {
        exerciseCurrentColumnIndex++;
        if (exerciseCurrentColumnIndex >= max_index) {
            exerciseCurrentColumnIndex = 0;
            exerciseCurrentRowIndex++;
        }
    }
}
