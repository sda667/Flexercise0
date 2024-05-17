package view;

import javafx.fxml.FXML;
import view.exerciseView.ExerciseViewController;
import view.musicView.MusicViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.util.*;


/**
 * Base class for the display
 */
public class DisplayBase {
    @FXML
    protected ExerciseViewController exerciseViewController;
    @FXML
    protected ProgramViewController programViewController;
    @FXML
    protected SessionViewController sessionViewController;
    @FXML
    protected StatisticsViewController statisticsViewController;
    @FXML
    protected MusicViewController musicViewController;

    protected List<String> muscles = new ArrayList<>();
    protected MainDisplayController.DisplayListener listener;

    /**
     * Set the listener for the display
     * @param listener MainDisplayController.DisplayListener
     */
    public void setListener(MainDisplayController.DisplayListener listener) {
        this.listener = listener;
    }
}