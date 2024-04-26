package view.statisticsView;

import controller.SessionController;
import controller.StatisticsController;


import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import model.Exercise;
import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Collectors;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;

public class StatisticsViewController {
    @FXML
    public VBox newStatisticsPane;

    public VBox statisticsMenu;

    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected SessionViewController sessionViewController;
    protected Parent statisticsRoot;
    protected StatisticsController listener;

    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }
    public void setParent(Parent statisticsRoot) { this.statisticsRoot = statisticsRoot; }
    public void setListener(StatisticsController listener) { this.listener = listener; }

    int currentExerciseIndex = 0;
    public StatisticsViewController() {}

    /**
     * Change view to session menu
     */
    public void showStatisticsMenu() {
        statisticsRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsMenu.setVisible(true);
        exerciseViewController.newExercisePane.setVisible(false);
        programViewController.newProgramPane.setVisible(false);
        sessionViewController.newSessionPane.setVisible(false);
        programViewController.resetDetailsLabels();
    }

}
