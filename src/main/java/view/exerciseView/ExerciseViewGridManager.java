package view.exerciseView;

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
    protected static int MAX_INDEX = 4;

    /**
     * Set the listener for the exercise view controller
     * @param listener ExerciseViewController
     */
    public void setListener(ExerciseViewController listener) { ExerciseViewGridManager.exerciseViewListener = listener; }


    /**
     * Create a button for an exercise
     * @param exerciseName Name of the exercise
     * @param listener ExerciseController
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     * @return Button
     */
    @NotNull
    private static Button createExerciseButton(String exerciseName, ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton) {
        Exercise selectedExercise = getSelectedExercise(exerciseName, listener);
        Button newExerciseButton = setupButton(selectedExercise.getName(), selectedExercise.getImage());
        setButtonAction(newExerciseButton, selectedExercise, exerciseDetailsLabel, exerciseModifyButton);
        return newExerciseButton;
    }

    /**
     * Get the exercise with the name
     * @param exerciseName Name of the exercise
     * @param listener ExerciseController
     * @return Exercise with the name
     */
    private static Exercise getSelectedExercise(String exerciseName, @NotNull ExerciseController listener) {
        try {
            return listener.getExerciseByName(exerciseName);
        } catch (DatabaseException exc) {
            throw new RuntimeException(exc);
        }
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
        Button newExerciseButton = new Button();
        newExerciseButton.setPrefSize(100, 100);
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
        if (selectedExercise.getTime() == 0) {
            setExerciseNoTimerDetails(selectedExercise, exerciseDetailsLabel);
        } else {
            setExerciseTimerDetails(selectedExercise, exerciseDetailsLabel);
        }
        exerciseModifyButton.setVisible(true);
        exerciseViewListener.lastExerciseSelected = selectedExercise;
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
                "Time : " + selectedExercise.getTime() + " seconds")
        ;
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
    protected static synchronized void addExerciseToGrid(ExerciseController listener, @NotNull Exercise newExercise, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = createExerciseButton(newExercise.getName(),listener, exerciseDetailsLabel, exerciseModifyButton);

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            updateGridIndex(maxIndex);
        }
    }

    /**
     * Update the exercise grid with the exercises from the database
     * @param exerciseGrid GridPane
     * @param listener ExerciseController
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     * @throws DatabaseException Exception in case of incorrect database access
     */
    protected static synchronized void updateExerciseGrid(@NotNull GridPane exerciseGrid, @NotNull ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton) throws DatabaseException {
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
     * @param listener ExerciseController
     * @param exerciseDetailsLabel Label
     * @param exerciseModifyButton Button
     * @param exerciseGrid GridPane
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public static void initializeExercisesFromDatabaseToGrid(@NotNull ExerciseController listener, Label exerciseDetailsLabel, Button exerciseModifyButton, GridPane exerciseGrid) throws DatabaseException {
        try {
            String[] exerciseNames = listener.getExerciseNames();
            for (String exercise : exerciseNames) {
                if (!Objects.equals(exercise, "FirstTest")) {
                    Button newExerciseButton = createExerciseButton(exercise, listener, exerciseDetailsLabel, exerciseModifyButton);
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

    /**
     * Update the current column and row indices for the grid
     * @param maxIndex Maximum index
     */
    private static void updateGridIndex(int maxIndex) {
        exerciseCurrentColumnIndex++;
        if (exerciseCurrentColumnIndex >= maxIndex) {
            exerciseCurrentColumnIndex = 0;
            exerciseCurrentRowIndex++;
        }
    }
}
