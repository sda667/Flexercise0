package view;

import controller.DatabaseException;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;


public class MainDisplayController extends DisplayBase {

    public interface DisplayListener {}

    /**
     * @param exerciseViewController ExerciseViewController
     */
    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }

    /**
     * Set the program view controller
     * @param programViewController ProgramViewController
     */
    public void setProgramViewController(ProgramViewController programViewController) {
        this.programViewController = programViewController;
    }

    /**
     * Set the session view controller
     * @param sessionViewController SessionViewController
     */
    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }

    /**
     * Set the statistics view controller
     * @param statisticsViewController StatisticsViewController
     */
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
     * Change view to statistics menu
     */
    public void showStatisticsMenu() throws DatabaseException { statisticsViewController.showStatisticsMenu();}
}