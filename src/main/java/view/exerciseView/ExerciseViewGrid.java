package view.exerciseView;

import controller.DatabaseException;
import controller.ExerciseController;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class ExerciseViewGrid {
    // STATIC VARIABLES TO KEEP TRACK OF THE CURRENT COLUMN AND ROW INDICES
    protected static int exerciseCurrentColumnIndex = 0;
    protected static int exerciseCurrentRowIndex = 0;
    public static ExerciseViewController listener;

    public void setListener(ExerciseViewController listener) { ExerciseViewGrid.listener = listener; }

    /**
     * Creates a new Button with the specified exercise name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the exercise when clicked.
     * @param exercise the name of the exercise associated with the button
     * @return the newly created Button
     * @throws RuntimeException if there is an issue accessing the exercise database
     */
    @NotNull
    public static Button createNewExerciseButton(String exercise, ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton, Exercise lastExerciseSelected) {
        Button newExerciseButton = new Button(exercise);
        newExerciseButton.setPrefWidth(100);
        newExerciseButton.setPrefHeight(100);

        // Set the action for the button to show exercise details
        newExerciseButton.setOnAction(e -> {

            Exercise selectedExercise;
            try {
                selectedExercise = listener.getExerciseByName(exercise);
            } catch (DatabaseException exc) {
                throw new RuntimeException(exc);
            }
            showExerciseDetails(selectedExercise, exerciseDetailsLabel, exerciseModifyButton, lastExerciseSelected);
        });
        return newExerciseButton;
    }

    /**
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    public static void showExerciseDetails(Exercise selectedExercise, Label exerciseDetailsLabel, Button exerciseModifyButton, Exercise lastExerciseSelected) {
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
        listener.lastExerciseSelected = selectedExercise;


    }

    /**
     * Add an exercise to the grid in the exercise menu
     *
     * @param newExercise Exercise being added
     */
    protected static void addExerciseToGrid(Exercise newExercise, Label exerciseDetailsLabel, Button exerciseModifyButton, Exercise lastExerciseSelected, GridPane exerciseGrid) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = new Button(newExercise.getName());
            newExerciseButton.setPrefWidth(100);
            newExerciseButton.setPrefHeight(100);

            newExerciseButton.setOnAction(e -> showExerciseDetails(newExercise, exerciseDetailsLabel, exerciseModifyButton, lastExerciseSelected));

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            exerciseCurrentColumnIndex++;
            if (exerciseCurrentColumnIndex >= 5) {
                exerciseCurrentColumnIndex = 0;
                exerciseCurrentRowIndex++;
            }
        }
    }

    /**
     * Reload exercise grid with all existing exercises
     */
    protected void updateExerciseGrid(GridPane exerciseGrid, ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton, Exercise lastExerciseSelected) throws DatabaseException {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        List<Exercise> allExercises = listener.getExercises();

        for (Exercise exercise : allExercises) {
            addExerciseToGrid(exercise, exerciseDetailsLabel, exerciseModifyButton, lastExerciseSelected, exerciseGrid);
        }
    }

    /**
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    public static void initializeExercisesFromDatabaseToGrid(ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton, Exercise lastExerciseSelected, GridPane exerciseGrid) throws DatabaseException {
        try {
            String[] ExerciseNames = listener.getExerciseNames();
            for (String exercise : ExerciseNames) {
                if (!Objects.equals(exercise, "FirstTest")) {
//                    Button newExerciseButton = createNewExerciseButton(exercise);
                    Button newExerciseButton = createNewExerciseButton(exercise, listener, exerciseDetailsLabel, exerciseModifyButton, lastExerciseSelected);
                    // Add the new button to the GridPane at the current column and row indices
                    GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
                    GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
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
}
