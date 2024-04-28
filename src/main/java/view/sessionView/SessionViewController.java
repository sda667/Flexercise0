package view.sessionView;

import controller.DatabaseException;

import controller.SessionController;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.Exercise;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

import java.util.*;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.statisticsView.StatisticsViewController;

public class SessionViewController {

    @FXML
    public Label pretimer;
    @FXML
    public Button ExerciseFinishedButton;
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

    public Label sets;
    public Label reps;
    public Label sessionDetailsLabel;
    public ScrollPane sessionDetailsScrollPane;
    public VBox sessionMenu;
    public Button startSessionButton;
    public Button sessionNextButton;
    public Button sessionEndButton;
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected StatisticsViewController statisticsViewController;
    protected Parent sessionRoot;
    protected SessionController listener;

    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {this.statisticsViewController = statisticsViewController;}
    public void setParent(Parent sessionRoot) { this.sessionRoot = sessionRoot; }
    public void setListener(SessionController listener) { this.listener = listener; }

    int currentExerciseIndex = 0;
    public SessionViewController() {}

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
        ExerciseFinishedButton.setVisible(false);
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
                                pauseTimerBetweenExercisesWithTimer(exerciseList);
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
                ExerciseFinishedButton.setVisible(true);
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
        if (currentExerciseIndex <  exerciseList.size()-1) {
            System.out.print(currentExerciseIndex);
            System.out.print(exerciseList.size());


            currentExerciseIndex++;
            //handlePause();
            //stopAndHidePause();
            handleStart();
        } else {
            timeline.stop();
            currentExerciseNameLabel.setVisible(false);
            currentExerciseNameDescription.setVisible(false);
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
    private void updatePauseTimer() {
        int seconds = timeSeconds % 60;
        timerPause.setText(String.format("Pause timer : %02d", seconds));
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
    }

    public void handleNextExercise(){
        try{
            currentExerciseIndex++;
            handleStart();
        } catch (DatabaseException e) {
            throw new RuntimeException(e);
        }
    }


    public void pauseTimerBetweenExercises() {
        int time = programViewController.lastProgramSelected.getPause();

        // Show the pause timer label
        timerPause.setVisible(true);

        timeSeconds = time;
        timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updatePauseTimer();
                    if (timeSeconds <= 0) {
                        timeline.stop(); // Stop the timeline when the pause time is over
                        timerPause.setVisible(false); // Hide the pause timer label

                        // Schedule the alert to be shown after the animation or layout processing has completed
                        Platform.runLater(() -> {
                            // Alert the user that the pause time is over
                            Alert alert = new Alert(AlertType.INFORMATION);
                            alert.setTitle("Pause Time Over");
                            alert.setHeaderText(null);
                            alert.setContentText("Pause time is over. Proceed with the next exercise.");
                            alert.showAndWait();

                            // Proceed with the next exercise or any other action
                        });
                    }
                })
        );
        timeline.playFromStart();
    }

    public void pauseTimerBetweenExercisesWithTimer(List<Exercise> exerciseList) {
        int time = programViewController.lastProgramSelected.getPause();

        // Show the pause timer label
        timerLabel.setVisible(false);
        timerPause.setVisible(true);

        timeSeconds = time;
        pauseTimeline = new Timeline();
        pauseTimeline.setCycleCount(Timeline.INDEFINITE);
        pauseTimeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updatePauseTimer();
                    if (timeSeconds <= 0) {
                        pauseTimeline.stop(); // Stop the timeline when the pause time is over
                        timerPause.setVisible(false); // Hide the pause timer label
                        try {
                            handleExerciseEnd(exerciseList);
                        } catch (DatabaseException ex) {
                            throw new RuntimeException(ex);
                        }

                    }
                })
        );
        pauseTimeline.playFromStart();
    }


}
