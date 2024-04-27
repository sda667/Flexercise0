package view;

import controller.DatabaseException;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;


public class MainDisplayController extends DisplayBase {
    public MainDisplayController() throws DatabaseException {
        // TODO document why this constructor is empty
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
     * Change view to session menu
     */
    public void showSessionMenu() {
        sessionViewController.showSessionMenu();
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() throws DatabaseException {
        programViewController.showProgramMenu();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() throws DatabaseException {
        exerciseViewController.showExerciseMenu();
    }

    /**
     * Change view to statistics menu
     */
    public void showStatisticsMenu() throws DatabaseException { statisticsViewController.showStatisticsMenu();}
}