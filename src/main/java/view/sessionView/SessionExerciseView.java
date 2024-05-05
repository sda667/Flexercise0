package view.sessionView;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayInputStream;

/**
 * This class represents the view for the exercise session in the application.
 * It contains methods to handle the display of exercise information and images during a session.
 */
public class SessionExerciseView {
    protected static SessionViewController listener;

    /**
     * Constructor for the SessionExerciseView class.
     * @param listener The SessionViewController instance
     */
    public SessionExerciseView(SessionViewController listener) {
        setListener(listener);
    }

    /**
     * Sets the SessionViewController instance.
     * @param listener The SessionViewController instance
     */
    private void setListener(SessionViewController listener) { SessionExerciseView.listener = listener; }

    /**
     * Displays the information of the current exercise.
     * @param exercise Exercise
     */
    void displayCurrentExerciseInformation(@NotNull Exercise exercise) {
        listener.currentExerciseNameLabel.setText("Exercise : " + exercise.getName());
        listener.currentExerciseNameDescription.setText("Description : " + exercise.getDescription());
        listener.sets.setVisible(false);
        listener.reps.setVisible(false);
    }


    /**
     * Displays the image of the given exercise.
     * @param currentExercise The exercise containing the image data to display.
     */
    void displayExerciseImage(@NotNull Exercise currentExercise) {
        Image image = new Image(new ByteArrayInputStream(currentExercise.getImage()));
        listener.imageViewExercise = new ImageView(image);
        listener.imageViewExercise.setFitHeight(300);
        listener.imageViewExercise.setFitWidth(300);
        listener.principalDisplay.getChildren().addAll(listener.imageViewExercise);
    }
}
