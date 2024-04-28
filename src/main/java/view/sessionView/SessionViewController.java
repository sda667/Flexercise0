package view.sessionView;

import controller.DatabaseException;

import controller.SessionController;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import model.Exercise;
import model.Program;
import model.database.StatisticDatabase;
import org.jetbrains.annotations.NotNull;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import java.util.*;
import java.util.stream.Collectors;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.statisticsView.StatisticsViewController;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.Alert.AlertType;
public class SessionViewController {

    @FXML
    public Label pretimer;
    @FXML
    public Slider volumeSlider;
    public Label volume;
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
    private Integer timeSeconds = 0;

    public Label sets;
    public Label reps;
    public Label sessionDetailsLabel;
    public ScrollPane sessionDetailsScrollPane;
    public VBox sessionMenu;
    public Button startSessionButton;
    public Button sessionNextButton;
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
    private final SessionViewMusic sessionViewMusic;

    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}
    public void setParent(Parent sessionRoot) { this.sessionRoot = sessionRoot; }
    public void setListener(SessionController listener) { this.listener = listener; }

    int currentExerciseIndex = 0;
    public SessionViewController() {
        sessionViewMusic = new SessionViewMusic();
    }

    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        sessionRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        sessionMenu.setVisible(true);
//        exerciseViewController.newExercisePane.setVisible(false);
//        programViewController.newProgramPane.setVisible(false);
        sessionMenu.setVisible(true);
        programViewController.resetDetailsLabels();

    }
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
        startPreTimer();
    }

    private void startPreTimer() {
        pretimer.setText("Pre-timer : 5");
        pretimer.setVisible(true);
        stopAndHideTimer();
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
        preTimer.play();
    }


    public void stopAndHideTimer(){
        timerLabel.setVisible(false);
    }
    /**
     * Handles the start of the exercises routine. It initializes the list of exercises
     * for the program selected, start the timer and show details for the ongoing exercise.
     * @throws DatabaseException if there is an issue with the exercise database
     */
    public void handleStart() throws DatabaseException {
        if (timeline != null) {
            timeline.stop();
        }
        stopAndHidePretimer();
        timerLabel.setVisible(true);
        List<Exercise> exerciseList = new ArrayList<>();
        if (programViewController.lastProgramSelected == null) {
            return;
        }
        for (String exerciseName : programViewController.lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);
            exerciseList.add(exercise);
        }
        if (programViewController.lastProgramSelected.getExerciseListNames().length != 0 && currentExerciseIndex < programViewController.lastProgramSelected.getExerciseListNames().length) {
            Exercise currentExercise = exerciseList.get(currentExerciseIndex);
            currentExerciseNameLabel.setText("Exercise : " + currentExercise.getName());
            currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
            sets.setVisible(false);
            reps.setVisible(false);
            if(currentExercise.hasTimer()) {
                timeSeconds = currentExercise.getTime();
                timeline = new Timeline();
                timeline.setCycleCount(Timeline.INDEFINITE);
                timeline.getKeyFrames().add(
                        new KeyFrame(Duration.seconds(1), e -> {
                            timeSeconds--;
                            updateTimer();
                            if (timeSeconds <= 0) {
                                try {
                                    handleExerciseEnd(exerciseList);
                                } catch (DatabaseException ex) {
                                    throw new RuntimeException(ex);
                                }
                            }
                        })
                );
                timeline.playFromStart();
            }else{
                timerLabel.setVisible(false);
                sets.setVisible(true);
                reps.setVisible(true);
                currentExerciseNameLabel.setVisible(true);
                currentExerciseNameDescription.setVisible(true);
                currentExerciseNameLabel.setText("Exercise : " + currentExercise.getName());
                currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
                sets.setText("sets : " +  currentExercise.getSets());
                reps.setText("reps : "+currentExercise.getReps());
            }
            listener.updateStatistics(currentExercise.getName(),currentExercise.getSets(), currentExercise.getReps(), currentExercise.getTime());

        }
    }
    public void stopAndHidePretimer() {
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
    private void handleExerciseEnd(List<Exercise> exerciseList) throws DatabaseException {
        if (currentExerciseIndex <  exerciseList.size()) {
            currentExerciseIndex++;
            handlePause();
            stopAndHidePause();
            handleStart();
        } else {
            timeline.stop();
        }
    }
    /**
     * Handles the pre-timer countdown before starting the exercise routine.Once the pre-timer
     * reaches zero, it hides the pre-timer, makes the main timer visible,
     * and starts the exercise routine by calling handleStart().
     */
    public void handlePause(){
        timerPause.setText("Pause : 10");
        timerPause.setVisible(true);
        stopAndHideTimer();
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        Timeline pauseTimeLine = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    int remainingTime = Integer.parseInt(timerPause.getText().replaceAll("[^0-9]", ""));
                    remainingTime--;
                    timerPause.setText("Pause : " + remainingTime);
                    if (remainingTime == 0) {
                        timerPause.setVisible(false);
                        timerLabel.setVisible(true);
                        try {
                            handleStart();
                        } catch (DatabaseException ex) {
                            ex.printStackTrace();
                        }
                    }
                })
        );
        pauseTimeLine.play();
    }
    public void stopAndHidePause() {
        timerPause.setVisible(false);
    }
    private void updateTimer() {
        int seconds = timeSeconds % 60;
        timerLabel.setText(String.format("Timer : %02d", seconds));
    }

    public void handleStop() {
        if (timeline != null) {
            timeline.stop();
        }
        timerLabel.setVisible(false);
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        sets.setVisible(false);
        reps.setVisible(false);

        // Create and configure the alert
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Session Stopped");
        alert.setHeaderText(null);
        alert.setContentText("You have stopped the sport session.");
        alert.showAndWait();
        sessionViewMusic.stopMusic();
        changeMusicButton.setVisible(false);
        playPauseButton.setVisible(false);
        volumeSlider.setVisible(false);
    }

    public void handleNextExercise(){
        try{
            currentExerciseIndex++;
            handleStart();
        } catch (DatabaseException e) {
            throw new RuntimeException(e);
        }
    }

    public void handleChangeMusic() {
        sessionViewMusic.handleChangeMusic();
    }

    public void handlePlayPause() {
        boolean play = sessionViewMusic.handlePlayPause();
        if(play){
            playPauseButton.setText("Pause");
        }
        else{
            playPauseButton.setText("Play");
        }
    }
}
