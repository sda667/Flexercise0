package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.util.*;


public class DisplayBase {
    public Label sets;
    public Label reps;
    @FXML
    protected ExerciseViewController exerciseViewController;
    @FXML
    protected ProgramViewController programViewController;
    @FXML
    protected SessionViewController sessionViewController;
    @FXML
    protected StatisticsViewController statisticsViewController;

    protected List<String> muscles = new ArrayList<>();
    protected MainDisplayController.DisplayListener listener;

    public void setListener(MainDisplayController.DisplayListener listener) {
        this.listener = listener;
    }
}