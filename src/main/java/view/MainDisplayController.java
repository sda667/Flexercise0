package view;

import controller.MainController;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;
import view.musicView.MusicViewController;

public class MainDisplayController {

    @FXML
    protected Button styleButton;

    protected ExerciseViewController exerciseViewController;
    protected ProgramViewController programViewController;
    protected SessionViewController sessionViewController;
    protected StatisticsViewController statisticsViewController;
    protected MusicViewController musicViewController;

    protected DisplayListener listener;

    public void setTextToggleButton(String text) {
        styleButton.setText(text);
    }

    public interface DisplayListener {
        void toggleStyle();
    }

    /**
     * Set the listener for the display
     * @param listener MainDisplayController.DisplayListener
     */
    public void setListener(MainDisplayController.DisplayListener listener) {
        this.listener = listener;
    }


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
     * Set the music view controller
     * @param musicViewController MusicViewController
     */
    public void setMusicViewController(MusicViewController musicViewController) {
        this.musicViewController = musicViewController;
    }

    public void noMenus(){
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        musicViewController.musicMenu.setVisible(false);
    }

    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        this.noMenus();
        sessionViewController.showSessionMenu();
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        this.noMenus();
        programViewController.showProgramMenu();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        this.noMenus();
        exerciseViewController.showExerciseMenu();
    }

    /**
     * Change view to statistics menu
     */
    public void showStatisticsMenu() {
        this.noMenus();
        statisticsViewController.showStatisticsMenu();}

    /**
     * Change view to statistics menu
     */
    public void showMusicMenu() {
        this.noMenus();
        musicViewController.showMusicMenu();}

    public void toggleStyle(){
        listener.toggleStyle();
    }
}