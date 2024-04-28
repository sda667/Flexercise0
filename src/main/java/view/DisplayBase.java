package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.animation.Timeline;
import model.database.ExerciseDatabase;
import model.Program;
import view.exerciseview.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.util.*;


public class DisplayBase {
    public MenuBar menuBar;
    public VBox statisticsMenu;
    public GridPane statisticGrid;
    public Label statisticDetailsLabel;
    @FXML
    public Label pretimer;
    @FXML
    public Label currentExerciseNameDescription;
    @FXML
    public Label timerPause;
    public Label sets;
    public Label reps;
    @FXML
    protected Timeline timeline;
    @FXML
    protected Integer timeSeconds = 0;
    @FXML
    protected int currentExerciseIndex = 0;
    @FXML
    protected Label currentExerciseNameLabel;
    @FXML
    protected Label timerLabel;
    @FXML
    protected ExerciseViewController exerciseViewController;
    @FXML
    protected ProgramViewController programViewController;
    @FXML
    protected SessionViewController sessionViewController;
    @FXML
    protected StatisticsViewController statisticsViewController;

    protected Program lastProgramSelected;

    protected List<String> muscles = new ArrayList<>();
    protected final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected MainDisplayController.DisplayListener listener;

    public DisplayBase() throws DatabaseException {
    }


    public void setListener(MainDisplayController.DisplayListener listener) {
        this.listener = listener;
    }
}