package view;

import controller.DatabaseException;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;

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
     * Change view to exercise menu
     */
    public void showStatisticsMenu() {
        //TODO
    }
}