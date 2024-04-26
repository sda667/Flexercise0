package view.statisticsView;

import controller.StatisticsController;

import controller.SessionController;
import javafx.scene.Parent;
import javafx.scene.layout.VBox;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;

public class StatisticsViewController {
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

    public void showStatisticsMenu() {
        statisticsRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsMenu.setVisible(true);
        exerciseViewController.newExercisePane.setVisible(false);
        programViewController.newProgramPane.setVisible(false);
        sessionViewController.newSessionPane.setVisible(false);
        statisticsMenu.setVisible(true);
        //programViewController.resetDetailsLabels();
    }

}
