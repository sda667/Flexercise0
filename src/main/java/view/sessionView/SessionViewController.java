package view.sessionView;

import controller.DatabaseException;
import controller.SessionController;
import javafx.animation.Animation;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.Exercise;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import org.jetbrains.annotations.NotNull;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.statisticsView.StatisticsViewController;


/**
 * Class used to manage the view for the session
 */
public class SessionViewController {
    @FXML
    public Label pretimer;
    @FXML
    public VBox principalDisplay;
    @FXML
    public Button exerciseFinishedButton;
    @FXML
    public Slider volumeSlider;

    @FXML
    protected Label timerLabel;
    @FXML
    public Label currentExerciseNameDescription;
    @FXML
    protected Label currentExerciseNameLabel;
    @FXML
    public Label timerPause;
    @FXML
    private Timeline timeline;
    @FXML
    private Timeline pauseTimeline;
    @FXML
    private Integer timeSeconds = 0;
    @FXML
    public Label sets;
    @FXML
    public Label reps;
    @FXML
    public Label sessionDetailsLabel;
    @FXML
    public ScrollPane sessionDetailsScrollPane;
    @FXML
    public VBox sessionMenu;
    @FXML
    public Button startSessionButton;
    @FXML
    public Button sessionNextButton;
    @FXML
    public Button sessionEndButton;
    @FXML
    public Button changeMusicButton;
    @FXML
    public Button playPauseButton;
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected StatisticsViewController statisticsViewController;
    protected Parent sessionRoot;
    protected SessionController listener;
    private ImageView imageViewExercise;
    private final SessionMusicView sessionViewMusic;
    int currentExerciseIndex = 0;
    private boolean programCompletionHandled = false;
    @FXML
    private Label volume;
    /**
     * Set the listener for the session view controller
     * @param programViewController ProgramViewController
     */
    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }

    /**
     * Set the listener for the session view controller
     * @param exerciseViewController ExerciseViewController
     */
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }

    /**
     * Set the listener for the session view controller
     * @param statisticsViewController StatisticsViewController
     */
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}

    /**
     * Set the parent for the session view controller
     * @param sessionRoot Parent
     */
    public void setParent(Parent sessionRoot) { this.sessionRoot = sessionRoot; }

    /**
     * Set the listener for the session view controller
     * @param listener SessionController
     */
    public void setListener(SessionController listener) { this.listener = listener; }

    public SessionViewController() {
        sessionViewMusic = new SessionMusicView();
    }

    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        principalDisplay.setVisible(false);
        sessionRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        sessionMenu.setVisible(true);
        sessionMenu.setVisible(true);
        programViewController.resetDetailsLabels();
    }

    /**
     * Handles the start of the exercises routine. It initializes the list of exercises
     * for the program selected, start the timer and show details for the ongoing exercise.
     * @throws DatabaseException if there is an issue with the exercise database
     */
    private void handleStart() throws DatabaseException {
        if (currentExerciseIndex==0){
            programCompletionHandled = false;
        }
        List<Exercise> exerciseList = createExerciseListFromSelectedProgram();
        stopTimelineIfRunning();
        stopAndHidePreTimer();
        displayTimerLabel();
        hideExerciseFinishedButton();


        if (programViewController.lastProgramSelected == null) {
            return;
        }


        if (currentExerciseIndex < exerciseList.size()) {
            Exercise currentExercise = exerciseList.get(currentExerciseIndex);
            displayCurrentExerciseInformation(currentExercise);
            displayExerciseImage(currentExercise);
            if (currentExercise.getExerciseTimer()) {
                handleRoutineExerciseWithTimer(currentExercise, exerciseList);
            } else {
                handleRoutineExerciseWithoutTimer(currentExercise);
            }
            listener.updateStatistics(currentExercise.getName(), currentExercise.getExerciseSets(), currentExercise.getExerciseReps(), currentExercise.getExerciseTime());
        }

    }

    /**
     * Stops the timeline if it is running.
     */
    private void stopTimelineIfRunning() {
        if (timeline != null) {
            timeline.stop();
        }
    }

    /**
     * Displays the timer label.
     */
    private void displayTimerLabel() {
        timerLabel.setVisible(true);
    }

    /**
     * Hides the exercise finished button.
     */
    private void hideExerciseFinishedButton() {
        exerciseFinishedButton.setVisible(false);
    }

    /**
     * Creates a list of exercises from the selected program.
     * @return List of exercises from the selected program
     * @throws DatabaseException if there is an issue with the exercise database
     */
    @NotNull
    private List<Exercise> createExerciseListFromSelectedProgram() throws DatabaseException {
        List<Exercise> exerciseList = new ArrayList<>();
        for (String exerciseName : programViewController.lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);
            exerciseList.add(exercise);
        }
        return exerciseList;
    }

    /**
     * Displays the information of the current exercise.
     * @param exercise Exercise
     */
    private void displayCurrentExerciseInformation(@NotNull Exercise exercise) {
        currentExerciseNameLabel.setText("Exercise : " + exercise.getName());
        currentExerciseNameDescription.setText("Description : " + exercise.getDescription());
        sets.setVisible(false);
        reps.setVisible(false);
    }


    /**
     * Displays the image of the given exercise.
     * @param currentExercise The exercise containing the image data to display.
     */
    private void displayExerciseImage(@NotNull Exercise currentExercise) {
        Image image = new Image(new ByteArrayInputStream(currentExercise.getImage()));
        imageViewExercise = new ImageView(image);
        imageViewExercise.setFitHeight(300);
        imageViewExercise.setFitWidth(300);
        principalDisplay.getChildren().addAll(imageViewExercise);
    }

    /**
     * Handles the routine exercise without a timer.
     * This method updates the UI to display exercise details such as name, description, sets, and reps.
     * @param currentExercise The current exercise without a timer
     */
    private void handleRoutineExerciseWithoutTimer(@NotNull Exercise currentExercise) {
        timerLabel.setVisible(false);
        sets.setVisible(true);
        reps.setVisible(true);
        currentExerciseNameLabel.setVisible(true);
        currentExerciseNameDescription.setVisible(true);
        currentExerciseNameLabel.setText("Exercise Name : " + currentExercise.getName());
        currentExerciseNameDescription.setText("Description: " +currentExercise.getDescription());
        sets.setText("sets : " +  currentExercise.getExerciseSets());
        reps.setText("reps : "+ currentExercise.getExerciseReps());
        exerciseFinishedButton.setVisible(true);
    }

    /**
     * Handles the routine exercise with a timer.
     * This method sets up a countdown timer for the current exercise.
     * It updates the timer label every second until the exercise time is completed.
     * Once the exercise time is over, it proceeds to the pause between exercises with timer.
     * @param currentExercise The current exercise with a timer
     * @param exerciseList The list of exercises in the routine
     */
    private void handleRoutineExerciseWithTimer(@NotNull Exercise currentExercise, List<Exercise> exerciseList) {
        timeSeconds = currentExercise.getExerciseTime();
        timeline = new Timeline();
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updateTimer(timerLabel,"");
                    if (timeSeconds <= 0) {
                        pauseTimerBetweenExercisesWithTimer(exerciseList);
                        timeline.stop();
                    }
                })
        );
        timeline.playFromStart();
    }

    /**
     * Handles the pre-timer countdown before starting the exercise session.
     * This method displays a countdown timer for 5 seconds, updating the pre-timer label accordingly.
     * Once the countdown finishes, it hides the pre-timer label and starts the exercise session.
     */
    public void handlePreTimer(){
        volumeSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (sessionViewMusic.mediaPlayer != null) {
                sessionViewMusic.mediaPlayer.setVolume(newValue.doubleValue());
            }
        });
        boolean visible = sessionViewMusic.showMusicConfirmationDialog();
        if(visible){
            changeMusicButton.setVisible(true);
            playPauseButton.setVisible(true);
            volumeSlider.setVisible(true);
            volume.setText("Volume :");
            volume.setVisible(true);
        }

        principalDisplay.setVisible(true);
        pretimer.setText("Pre-timer : 5");
        pretimer.setVisible(true);
        stopAndHideTimer();
        Timeline preTimer = getTimeline();
        preTimer.play();
    }

    /**
     * Gets a timeline for the pre-timer countdown.
     * @return a timeline for the pre-timer countdown
     */
    @NotNull
    private Timeline getTimeline() {
        Timeline preTimer = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    int remainingTime = Integer.parseInt(pretimer.getText().replaceAll("[^0-5]", ""));
                    remainingTime--;
                    pretimer.setText("Pre-timer : " + remainingTime);
                    if (remainingTime == 0) {
                        pretimer.setVisible(false);
                        timerLabel.setVisible(true);
                        try {
                            handleStart();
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
    private void stopAndHideTimer(){
        timerLabel.setVisible(false);
    }

    /**
     * Stops and hides the pretimer label.
     */
    private void stopAndHidePreTimer() {
        pretimer.setVisible(false);
    }

    /**
     * Handles the end of the current exercise in the exercise routine.
     * If there are more exercises remaining, it increments the current exercise
     * index, pauses the routine, hides the pause display, and starts the next exercise.
     * If there are no more exercises remaining, it stops the timeline.
     * @param exerciseList the list of exercises in the exercise routine
     * @throws DatabaseException if there is an issue with the exercise database
     */
    private void handleExerciseEnd(@NotNull List<Exercise> exerciseList) throws DatabaseException {
        if (currentExerciseIndex <  exerciseList.size()-1) {
            currentExerciseIndex++;
            principalDisplay.getChildren().remove(imageViewExercise);
            handleStart();
        } else {
            programCompletionHandled = true;
            timeline.stop();
            currentExerciseNameLabel.setVisible(false);
            currentExerciseNameDescription.setVisible(false);
            Platform.runLater(this::showProgramCompletionAlert);
            principalDisplay.getChildren().remove(imageViewExercise);
            sessionViewMusic.stopMusic();
            changeMusicButton.setVisible(false);
            playPauseButton.setVisible(false);
            volumeSlider.setVisible(false);
            volume.setVisible(false);
            currentExerciseIndex=0;

        }
    }

    /**
     * Updates the timer label with the current time.
     * @param timerLabel The label to display the timer
     */
    private void updateTimer(@NotNull Label timerLabel, String time) {
        int minutes = timeSeconds / 60;
        int seconds = timeSeconds % 60;
        timerLabel.setText(String.format(time+"%02d:%02d", minutes, seconds));
    }

    /**
     * Handles the stopping of the sport session.
     * This method stops the timeline if it is running, hides various UI elements related to exercise display,
     * and displays an information alert indicating that the session has been stopped.
     */
    public void handleStop() {
        if (timeline != null) {
            timeline.stop();
        }
        timerLabel.setVisible(false);
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        sets.setVisible(false);
        reps.setVisible(false);
        programCompletionHandled = true;
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Session Stopped");
        alert.setHeaderText(null);
        alert.setContentText("You have stopped the sport session.");
        alert.showAndWait();
        sessionViewMusic.stopMusic();
        changeMusicButton.setVisible(false);
        playPauseButton.setVisible(false);
        volumeSlider.setVisible(false);
        volume.setVisible(false);
    }

    /**
     * Handles the transition to the next exercise in the program.
     * This method increments the current exercise index and checks if there are more exercises remaining.
     * If there are more exercises, it removes the image of the current exercise and starts the next one.
     * If there are no more exercises, it displays an alert indicating that the program has been completed
     * and hides relevant UI elements.
     * @throws RuntimeException if there is an error accessing the database.
     */
    public void handleNextExercise() {
        try {
            currentExerciseIndex++;
            int exerciseListLength = programViewController.lastProgramSelected.getExerciseListNames().length;
            if (currentExerciseIndex < exerciseListLength) {
                principalDisplay.getChildren().remove(imageViewExercise);
                handleStart();
            } else {
                programCompletionHandled = true;
                showProgramCompletionAlert();
                exerciseFinishedButton.setVisible(false);
                currentExerciseNameLabel.setVisible(false);
                currentExerciseNameDescription.setVisible(false);
                sets.setVisible(false);
                reps.setVisible(false);
                principalDisplay.getChildren().remove(imageViewExercise);
            }
        } catch (DatabaseException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Displays an alert indicating that the program has been completed.
     * This method creates an alert with an information type, sets the title and content text,
     * and shows the alert with a wait for user input.
     */
    private void showProgramCompletionAlert() {
        programCompletionHandled = true;
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Program finished");
        alert.setHeaderText(null);
        alert.setContentText("You have completed the program");
        alert.show();

    }

    /**
     * Handles the pause between exercises without using a timer.
     * This method displays the pause timer, updates it every second, and when the pause time is over,
     * it stops the timeline, hides the pause timer, and either shows an alert indicating the pause time is over
     * or handles the completion of the program if the current exercise is the last one.
     */
    public void pauseTimerBetweenExercisesWithoutTimer() {
        int time = programViewController.lastProgramSelected.getPause();
        timerPause.setVisible(true);
        timeSeconds = time;
        timeline = new Timeline();
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updateTimer(timerPause, "Pause: ");
                    if (timeSeconds <= 0) {
                        if(currentExerciseIndex < programViewController.lastProgramSelected.getExerciseListNames().length - 1){
                        timeline.stop();
                        timerPause.setVisible(false);
                        showPauseTimeIsOverAlert();
                        }else{
                            if (programCompletionHandled){
                                return;
                            }
                            handleProgramCompletion();
                            if (programCompletionHandled){
                                currentExerciseIndex= 0;
                            }


                        }
                    }
                })
        );
        timeline.playFromStart();
    }

    /**
     * Handles the completion of the program.
     * This method stops the timeline, hides the pause timer, displays an alert indicating program completion,
     * hides UI elements related to the current exercise, and removes the exercise image from the display.
     */
    private void handleProgramCompletion() {
        programCompletionHandled = true;
        timeline.stop();
        timerPause.setVisible(false);
        Platform.runLater(this::showProgramCompletionAlert);
        exerciseFinishedButton.setVisible(false);
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        sets.setVisible(false);
        reps.setVisible(false);
        principalDisplay.getChildren().remove(imageViewExercise);


    }

    /**
     * Displays an alert to notify the user that the pause time is over.
     * This method shows an information alert indicating that the pause time has ended and prompts the user to proceed with the next exercise.
     */
    private void showPauseTimeIsOverAlert() {
        Platform.runLater(() -> {
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Pause Time Over");
            alert.setHeaderText(null);
            alert.setContentText("Pause time is over. Proceed with the next exercise.");
            alert.showAndWait();
        });
    }

    /**
     * Pauses the timer between exercises using a countdown timer.
     * This method displays the pause timer and updates it every second until the pause time is over.
     * @param exerciseList The list of exercises in the program
     */
    private void pauseTimerBetweenExercisesWithTimer(List<Exercise> exerciseList) {
        int time = programViewController.lastProgramSelected.getPause();
        timerLabel.setVisible(false);
        timerPause.setVisible(true);
        timeSeconds = time;
        pauseTimeline = new Timeline();
        pauseTimeline.setCycleCount(Animation.INDEFINITE);
        pauseTimeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updateTimer(timerPause, "Pause: ");
                    if (timeSeconds <= 0) {
                        pauseTimeline.stop();
                        timerPause.setVisible(false);
                        try {
                            if (programCompletionHandled){
                                return;
                            }
                            handleExerciseEnd(exerciseList);
                            if (programCompletionHandled){
                                currentExerciseIndex = 0;
                            }
                        } catch (DatabaseException ex) {
                            throw new RuntimeException(ex);
                        }
                    }
                })
        );
        pauseTimeline.playFromStart();
    }

    /**
     * Handles the completion of the current exercise in the exercise routine.
     */
    public void handleChangeMusic() {
        sessionViewMusic.handleChangeMusic();
    }

    /**
     * Handles the play/pause button for the music.
     */
    public void handlePlayPause() {
        boolean play = sessionViewMusic.handlePlayPause();
        if(play){
            playPauseButton.setText("Pause");
        }
        else{
            playPauseButton.setText("Play");
        }
    }

    /**
     * Resets the session view.
     */
    public void resetSession(){
        pretimer.setText("");
        timerLabel.setText("");
        currentExerciseNameLabel.setText("");
        currentExerciseNameDescription.setText("");
        sets.setText("");
        reps.setText("");
        timerPause.setText("");
    }
}