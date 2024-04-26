package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import model.Exercise;
import java.util.*;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;

public class MainDisplayController extends DisplayBase {
    public MainDisplayController() throws DatabaseException {
    }

    public interface DisplayListener {}
    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }
    public void setProgramViewController(ProgramViewController programViewController) {
        this.programViewController = programViewController;
    }
    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }

    /**
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    protected void showNewExercisePane() {
        exerciseViewController.showNewExercisePane();
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        programViewController.showNewProgramPane();
    }

    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        sessionViewController.showSessionMenu();
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        programViewController.showProgramMenu();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        exerciseViewController.showExerciseMenu();
    }

    /**
     * Change view to exercise menu
     */
    public void showStatisticsMenu() {
        //TODO
    }

    // -----S E S S I O N----- ( TO BE MOVED TO A SEPARATE CLASS )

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
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = exerciseDatabase.getExerciseByName(exerciseName);
            exerciseList.add(exercise);
        }
        if (lastProgramSelected.getExerciseListNames().length != 0 && currentExerciseIndex < lastProgramSelected.getExerciseListNames().length) {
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
                currentExerciseNameLabel.setText("Exercice : " + currentExercise.getName());
                currentExerciseNameDescription.setText("Description : " + currentExercise.getDescription());
                sets.setText("sets : " +  currentExercise.getSets());
                reps.setText("reps : "+currentExercise.getReps());
            }
        }
    }

    public void stopAndHidePretimer() {
        pretimer.setVisible(false);
    }

    public void stopAndHideTimer(){
        timerLabel.setVisible(false);
    }

    public void stopAndHidePause() {
        timerPause.setVisible(false);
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

    private void updateTimer() {
        int seconds = timeSeconds % 60;
        timerLabel.setText(String.format("Timer : %02d", seconds));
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
}