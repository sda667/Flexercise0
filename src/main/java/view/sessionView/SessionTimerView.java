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
    protected static SessionViewController sessionViewController;
    @FXML
    Integer timeSeconds = 0;

    /**
     * Constructor for the SessionTimerView class.
     * @param sessionViewController The SessionViewController instance
     */
    public SessionTimerView(SessionViewController sessionViewController) {
        setController(sessionViewController);

    }

    /**
     * Sets the session view controller for the session timer view.
     * @param sessionViewController SessionViewController
     */
    public static void setController(SessionViewController sessionViewController) { SessionTimerView.sessionViewController = sessionViewController; }

    /**
     * Displays the timer label.
     */
    public void displayTimerLabel() { sessionViewController.timerLabel.setVisible(true); }

    /**
     * Stops the listener.timeline if it is running.
     */
     void stopTimelineIfRunning() {
        if (sessionViewController.timeline != null) {
            sessionViewController.timeline.stop();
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
        sessionViewController.timeline = new Timeline();
        sessionViewController.timeline.setCycleCount(Animation.INDEFINITE);
        sessionViewController.timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updateTimer(sessionViewController.timerLabel,"");
                    if (timeSeconds <= 0) {
                        pauseTimerBetweenExercisesWithTimer(exerciseList);
                        sessionViewController.timeline.stop();
                    }
                })
        );
        sessionViewController.timeline.playFromStart();
    }
    /**
     * Handles the routine exercise without a timer.
     * This method updates the UI to display exercise details such as name, description, sets, and reps.
     * @param currentExercise The current exercise without a timer
     */
    void handleRoutineExerciseWithoutTimer(@NotNull Exercise currentExercise) {
        sessionViewController.timerLabel.setVisible(false);
        sessionViewController.sets.setVisible(true);
        sessionViewController.reps.setVisible(true);
        sessionViewController.currentExerciseNameLabel.setVisible(true);
        sessionViewController.currentExerciseNameDescription.setVisible(true);
        sessionViewController.currentExerciseNameLabel.setText("Exercise Name : " + currentExercise.getName());
        sessionViewController.currentExerciseNameDescription.setText("Description: " +currentExercise.getDescription());
        sessionViewController.sets.setText("sets : " +  currentExercise.getExerciseSets());
        sessionViewController.reps.setText("reps : "+ currentExercise.getExerciseReps());
        sessionViewController.exerciseFinishedButton.setVisible(true);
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

    /**
     * Adjusts the music volume based on the volume slider's value. This method adds a listener to the volume slider
     * which updates the media player's volume whenever the slider value changes.
     */
    private void adjustMusicVolume() {
        sessionViewController.musicControlsController.volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (sessionViewController.musicControlsController.mediaPlayer != null) {
                sessionViewController.musicControlsController.mediaPlayer.setVolume(newValue.doubleValue());
            }
        });
    }

    /**
     * Displays the music control elements based on user confirmation. This method shows a confirmation dialog,
     * and if the user confirms, it makes the music controls visible and sets the volume label text.
     */
    private void displayMusicElements() {
        boolean visible = sessionViewController.musicControlsController.showMusicConfirmationDialog();
        if(visible){
            sessionViewController.showMusicControls(true);
            sessionViewController.musicControlsController.volume.setText("Volume :");
        }
    }

    /**
     * Starts the pre-timer for the exercise session.
     */
    private void startPreTimer() {
        sessionViewController.principalDisplay.setVisible(true);
        sessionViewController.pretimer.setText("Pre-timer : 5");
        sessionViewController.pretimer.setVisible(true);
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
                    int remainingTime = Integer.parseInt(sessionViewController.pretimer.getText().replaceAll("[^0-5]", ""));
                    remainingTime--;
                    sessionViewController.pretimer.setText("Pre-timer : " + remainingTime);
                    if (remainingTime == 0) {
                        sessionViewController.pretimer.setVisible(false);
                        sessionViewController.timerLabel.setVisible(true);
                            sessionViewController.handleStart();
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
        sessionViewController.timerLabel.setVisible(false);
    }

    /**
     * Stops and hides the pretimer label.
     */
    void stopAndHidePreTimer() {
        sessionViewController.pretimer.setVisible(false);
    }

    /**
     * Handles the end of the pause timer during an exercise session. This method determines the next action
     * based on the current state of the session, either continuing to the next exercise or handling program completion.
     */
    private void handePauseTimerEnd() {
        if (timeSeconds <= 0) {
            if(sessionViewController.currentExerciseIndex < sessionViewController.programViewController.lastProgramSelected.getExerciseListNames().length - 1){
                sessionViewController.timeline.stop();
                sessionViewController.timerPause.setVisible(false);
                showPauseTimeIsOverAlert();
            }
            else{
                if (sessionViewController.programCompletionHandled){
                    return;
                }
                sessionViewController.handleProgramCompletion();
                if (sessionViewController.programCompletionHandled){
                    sessionViewController.currentExerciseIndex= 0;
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
        int time = sessionViewController.programViewController.lastProgramSelected.getPause();
        sessionViewController.timerPause.setVisible(true);
        timeSeconds = time;
        sessionViewController.timeline = new Timeline();
        sessionViewController.timeline.setCycleCount(Animation.INDEFINITE);
        sessionViewController.timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    sessionViewController.sessionTimerView.updateTimer(sessionViewController.timerPause, "Pause: ");
                    handePauseTimerEnd();
                })
        );
        sessionViewController.timeline.playFromStart();
    }

    /**
     * Pauses the timer between exercises using a countdown timer.
     * This method displays the pause timer and updates it every second until the pause time is over.
     * @param exerciseList The list of exercises in the program
     */
    void pauseTimerBetweenExercisesWithTimer(List<Exercise> exerciseList) {
        int time = sessionViewController.programViewController.lastProgramSelected.getPause();
        sessionViewController.timerLabel.setVisible(false);
        sessionViewController.timerPause.setVisible(true);
        timeSeconds = time;
        sessionViewController.pauseTimeline = new Timeline();
        sessionViewController.pauseTimeline.setCycleCount(Animation.INDEFINITE);
        sessionViewController.pauseTimeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    sessionViewController.sessionTimerView.updateTimer(sessionViewController.timerPause, "Pause: ");
                    handleExerciseEnd(exerciseList);
                })
        );
        sessionViewController.pauseTimeline.playFromStart();
    }

    /**
     * Handles the end of an exercise session. This method stops the timer, updates the view.
     * @param exerciseList the list of exercises in the current session.
     */
    private void handleExerciseEnd(List<Exercise> exerciseList) {
        if (timeSeconds <= 0) {
            sessionViewController.pauseTimeline.stop();
            sessionViewController.timerPause.setVisible(false);
            if (sessionViewController.programCompletionHandled){
                return;
            }
            sessionViewController.handleExerciseEnd(exerciseList);
            if (sessionViewController.programCompletionHandled){
                sessionViewController.currentExerciseIndex = 0;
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
