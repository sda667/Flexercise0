package view.sessionView;

import controller.DatabaseException;

import controller.SessionController;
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
    public VBox principalDisplay;
    @FXML
    public Button exerciseFinishedButton;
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
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected StatisticsViewController statisticsViewController;
    protected Parent sessionRoot;
    protected SessionController listener;
    private ImageView imageViewExercice;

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
        exerciseFinishedButton.setVisible(false);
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
            Image image = new Image(new ByteArrayInputStream(currentExercise.getImage()));
            imageViewExercice = new ImageView(image);
            imageViewExercice.setFitHeight(300);
            imageViewExercice.setFitWidth(300);
            principalDisplay.getChildren().addAll(imageViewExercice);
            sets.setVisible(false);
            reps.setVisible(false);
            if(currentExercise.getExerciseTimer()) {
                timeSeconds = currentExercise.getExerciseTime();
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
                currentExerciseNameLabel.setText("Exercise Name : " + currentExercise.getName());
                currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
                sets.setText("sets : " +  currentExercise.getExerciseSets());
                reps.setText("reps : "+currentExercise.getExerciseReps());
                exerciseFinishedButton.setVisible(true);
            }
            listener.updateStatistics(currentExercise.getName(),currentExercise.getExerciseSets(), currentExercise.getExerciseReps(), currentExercise.getExerciseTime());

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
            currentExerciseIndex++;
            principalDisplay.getChildren().remove(imageViewExercice);
            handleStart();
        } else {
            timeline.stop();
            currentExerciseNameLabel.setVisible(false);
            currentExerciseNameDescription.setVisible(false);
            Platform.runLater(() -> {
                Alert alert = new Alert(AlertType.INFORMATION);
                alert.setTitle("Program finished");
                alert.setHeaderText(null);
                alert.setContentText("You have completed the program");
                alert.showAndWait();
            });
        }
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

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Session Stopped");
        alert.setHeaderText(null);
        alert.setContentText("You have stopped the sport session.");
        alert.showAndWait();
    }


    public void handleNextExercise() {
        try {
            currentExerciseIndex++;
            int exerciseListLength = programViewController.lastProgramSelected.getExerciseListNames().length;
            if (currentExerciseIndex < exerciseListLength) {
                principalDisplay.getChildren().remove(imageViewExercice);
                handleStart();
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Program finished");
                alert.setHeaderText(null);
                alert.setContentText("You have completed the program");
                alert.showAndWait();

                exerciseFinishedButton.setVisible(false);
                currentExerciseNameLabel.setVisible(false);
                currentExerciseNameDescription.setVisible(false);
                sets.setVisible(false);
                reps.setVisible(false);
                principalDisplay.getChildren().remove(imageViewExercice);
            }
        } catch (DatabaseException e) {
            throw new RuntimeException(e);
        }
    }


    public void pauseTimerBetweenExercises() {
        int time = programViewController.lastProgramSelected.getPause();
        timerPause.setVisible(true);

        timeSeconds = time;
        timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeSeconds--;
                    updatePauseTimer();
                    if (timeSeconds <= 0) {
                        if(currentExerciseIndex < programViewController.lastProgramSelected.getExerciseListNames().length - 1){
                            System.out.println(currentExerciseIndex);
                            System.out.println(programViewController.lastProgramSelected.getExerciseListNames().length);
                        timeline.stop();
                        timerPause.setVisible(false);

                        Platform.runLater(() -> {
                            Alert alert = new Alert(AlertType.INFORMATION);
                            alert.setTitle("Pause Time Over");
                            alert.setHeaderText(null);
                            alert.setContentText("Pause time is over. Proceed with the next exercise.");
                            alert.showAndWait();
                        });
                    }else{
                            timeline.stop();
                            timerPause.setVisible(false);
                            Platform.runLater(() -> {
                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
                            alert.setTitle("Program finished");
                            alert.setHeaderText(null);
                            alert.setContentText("You have completed the program");
                            alert.showAndWait();
                            });
                            exerciseFinishedButton.setVisible(false);
                            currentExerciseNameLabel.setVisible(false);
                            currentExerciseNameDescription.setVisible(false);
                            sets.setVisible(false);
                            reps.setVisible(false);
                            principalDisplay.getChildren().remove(imageViewExercice);
                        }
                    }
                })
        );
        timeline.playFromStart();
    }

    public void pauseTimerBetweenExercisesWithTimer(List<Exercise> exerciseList) {
        int time = programViewController.lastProgramSelected.getPause();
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
                        pauseTimeline.stop();
                        timerPause.setVisible(false);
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
