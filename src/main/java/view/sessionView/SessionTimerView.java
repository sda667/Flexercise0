package view.sessionView;

import controller.DatabaseException;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.util.Duration;
import model.Exercise;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * This class represents the view for the session timer in the application.
 * It contains methods to handle the timers functionalities during a session.
 */
public class SessionTimerView {
    @FXML
    Integer timeSeconds = 0;


    /**
     * Constructor for the SessionTimerView class.
     * @param listener The SessionViewController instance
     */
    public SessionTimerView(SessionViewController listener) {
        setListener(listener);

    }
    protected static SessionViewController listener;

    /**
     * @param listener SessionViewController
     */
    public static void setListener(SessionViewController listener) { SessionTimerView.listener = listener; }
    /**
     * Displays the timer label.
     */
    public void displayTimerLabel() { listener.timerLabel.setVisible(true); }
    /**
     * Stops the listener.timeline if it is running.
     */
     void stopTimelineIfRunning() {
        if (listener.timeline != null) {
            listener.timeline.stop();
        }
    }
    /**
     * Handles the routine exercise with a timer.
     * This method sets up a countdown timer for the current exercise.
     * It updates the timer label every second until the exercise time is completed.
     * Once the exercise time is over, it proceeds to the pause between exercises with timer.
     * @param currentExercise The current exercise with a timer
     * @param exerciseList The list of exercises in the routine
     */
    void handleRoutineExerciseWithTimer(@NotNull Exercise currentExercise, List<Exercise> exerciseList) {
        timeSeconds = currentExercise.getExerciseTime();
        listener.timeline = new Timeline();
        listener.timeline.setCycleCount(Animation.INDEFINITE);
        listener.timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updateTimer(listener.timerLabel,"");
                    if (timeSeconds <= 0) {
                        pauseTimerBetweenExercisesWithTimer(exerciseList);
                        listener.timeline.stop();
                    }
                })
        );
        listener.timeline.playFromStart();
    }
    /**
     * Handles the routine exercise without a timer.
     * This method updates the UI to display exercise details such as name, description, sets, and reps.
     * @param currentExercise The current exercise without a timer
     */
    void handleRoutineExerciseWithoutTimer(@NotNull Exercise currentExercise) {
        listener.timerLabel.setVisible(false);
        listener.sets.setVisible(true);
        listener.reps.setVisible(true);
        listener.currentExerciseNameLabel.setVisible(true);
        listener.currentExerciseNameDescription.setVisible(true);
        listener.currentExerciseNameLabel.setText("Exercise Name : " + currentExercise.getName());
        listener.currentExerciseNameDescription.setText("Description: " +currentExercise.getDescription());
        listener.sets.setText("sets : " +  currentExercise.getExerciseSets());
        listener.reps.setText("reps : "+ currentExercise.getExerciseReps());
        listener.exerciseFinishedButton.setVisible(true);
    }
    /**
     * Updates the timer label with the current time.
     * @param timerLabel The label to display the timer
     */
    void updateTimer(@NotNull Label timerLabel, String time) {
        int minutes = timeSeconds / 60;
        int seconds = timeSeconds % 60;
        timerLabel.setText(String.format(time+"%02d:%02d", minutes, seconds));
    }
    /**
     * Handles the pre-timer countdown before starting the exercise session.
     * This method displays a countdown timer for 5 seconds, updating the pre-timer label accordingly.
     * Once the countdown finishes, it hides the pre-timer label and starts the exercise session.
     */
    public void handlePreTimer(){
        adjustMusicVolume();
        displayMusicElements();
        startPreTimer();
    }

    private void adjustMusicVolume() {
        listener.volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (listener.sessionViewMusic.mediaPlayer != null) {
                listener.sessionViewMusic.mediaPlayer.setVolume(newValue.doubleValue());
            }
        });
    }

    private void displayMusicElements() {
        boolean visible = listener.sessionViewMusic.showMusicConfirmationDialog();
        if(visible){
            listener.changeMusicButton.setVisible(true);
            listener.playPauseButton.setVisible(true);
            listener.volumeSlider.setVisible(true);
            listener.volume.setText("Volume :");
            listener.volume.setVisible(true);
        }
    }

    private void startPreTimer() {
        listener.principalDisplay.setVisible(true);
        listener.pretimer.setText("Pre-timer : 5");
        listener.pretimer.setVisible(true);
        stopAndHideTimer();
        Timeline preTimer = getTimeline();
        preTimer.play();
    }
    /**
     * Gets a listener.timeline for the pre-timer countdown.
     * @return a listener.timeline for the pre-timer countdown
     */
    @NotNull
    Timeline getTimeline() {
        Timeline preTimer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    int remainingTime = Integer.parseInt(listener.pretimer.getText().replaceAll("[^0-5]", ""));
                    remainingTime--;
                    listener.pretimer.setText("Pre-timer : " + remainingTime);
                    if (remainingTime == 0) {
                        listener.pretimer.setVisible(false);
                        listener.timerLabel.setVisible(true);
                        try {
                            listener.handleStart();
                        } catch (DatabaseException ex) {
                            ex.printStackTrace();
                        }
                    }
                })
        );
        preTimer.setCycleCount(5);
        return preTimer;
    }

    /**
     * Stops and hides the timer label.
     */
    void stopAndHideTimer(){
        listener.timerLabel.setVisible(false);
    }

    /**
     * Stops and hides the pretimer label.
     */
    void stopAndHidePreTimer() {
        listener.pretimer.setVisible(false);
    }

    private void handePauseTimerEnd() {
        if (timeSeconds <= 0) {
            if(listener.currentExerciseIndex < listener.programViewController.lastProgramSelected.getExerciseListNames().length - 1){
                listener.timeline.stop();
                listener.timerPause.setVisible(false);
                showPauseTimeIsOverAlert();
            }
            else{
                if (listener.programCompletionHandled){
                    return;
                }
                listener.handleProgramCompletion();
                if (listener.programCompletionHandled){
                    listener.currentExerciseIndex= 0;
                }
            }
        }
    }
    /**
     * Handles the pause between exercises without using a timer.
     * This method displays the pause timer, updates it every second, and when the pause time is over,
     * it stops the listener.timeline, hides the pause timer, and either shows an alert indicating the pause time is over
     * or handles the completion of the program if the current exercise is the last one.
     */
    public void pauseTimerBetweenExercisesWithoutTimer() {
        int time = listener.programViewController.lastProgramSelected.getPause();
        listener.timerPause.setVisible(true);
        timeSeconds = time;
        listener.timeline = new Timeline();
        listener.timeline.setCycleCount(Animation.INDEFINITE);
        listener.timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    listener.sessionTimerView.updateTimer(listener.timerPause, "Pause: ");
                    handePauseTimerEnd();
                })
        );
        listener.timeline.playFromStart();
    }

    /**
     * Pauses the timer between exercises using a countdown timer.
     * This method displays the pause timer and updates it every second until the pause time is over.
     * @param exerciseList The list of exercises in the program
     */
    void pauseTimerBetweenExercisesWithTimer(List<Exercise> exerciseList) {
        int time = listener.programViewController.lastProgramSelected.getPause();
        listener.timerLabel.setVisible(false);
        listener.timerPause.setVisible(true);
        timeSeconds = time;
        listener.pauseTimeline = new Timeline();
        listener.pauseTimeline.setCycleCount(Animation.INDEFINITE);
        listener.pauseTimeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    listener.sessionTimerView.updateTimer(listener.timerPause, "Pause: ");
                    handleExerciseEnd(exerciseList);
                })
        );
        listener.pauseTimeline.playFromStart();
    }

    private void handleExerciseEnd(List<Exercise> exerciseList) {
        if (timeSeconds <= 0) {
            listener.pauseTimeline.stop();
            listener.timerPause.setVisible(false);
            try {
                if (listener.programCompletionHandled){
                    return;
                }
                listener.handleExerciseEnd(exerciseList);
                if (listener.programCompletionHandled){
                    listener.currentExerciseIndex = 0;
                }
            } catch (DatabaseException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    /**
     * Displays an alert to notify the user that the pause time is over.
     * This method shows an information alert indicating that the pause time has ended and prompts the user to proceed with the next exercise.
     */
    void showPauseTimeIsOverAlert() {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pause Time Over");
            alert.setHeaderText(null);
            alert.setContentText("Pause time is over. Proceed with the next exercise.");
            alert.showAndWait();
        });
    }
}
