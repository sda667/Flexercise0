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
import view.statisticsView.StatisticsViewController;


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
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) {
        this.statisticsViewController = statisticsViewController;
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
    public void showStatisticsMenu() { statisticsViewController.showStatisticsMenu();}
}