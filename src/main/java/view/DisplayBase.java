package view;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.animation.Timeline;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;
import java.util.*;


public class DisplayBase {
    public TextField programPauseTextField;
    public TextField exerciseSetsTextField;
    public TextField exerciseTimerTextField;
    public TextField exerciseRepsTextField;
    public CheckBox exerciseTimerCheckbox;
    public Button exerciseModifyButton;
    public Button programModifyButton;
    public VBox sessionMenu;
    public Button programStartButton;
    public MenuBar menuBar;
    public VBox statisticsMenu;
    public GridPane statisticGrid;
    public Label statisticDetailsLabel;
    public Label sessionDetailsLabel;
    public ScrollPane sessionDetailsScrollPane;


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
    protected GridPane programGrid;
    @FXML
    protected GridPane exerciseGrid;
    @FXML
    protected VBox exerciseMenu;
    @FXML
    protected VBox programMenu;
    @FXML
    protected Label exerciseDetailsLabel;
    @FXML
    protected Label programDetailsLabel;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextArea exerciseDescriptionTextArea;
    @FXML
    protected ComboBox<String> exerciseDifficultyComboBox;
    @FXML
    protected TextField programNameTextField;
    @FXML
    protected TextArea programDescriptionTextArea;
    @FXML
    protected ComboBox<String> programExerciseListComboBox;
    @FXML
    protected Label programExerciseListLabel;
    @FXML
    protected ComboBox<String> programDifficultyComboBox;
    @FXML
    protected VBox newProgramPane;
    @FXML
    protected ExerciseViewController exerciseViewController;
    @FXML
    protected ProgramViewController programViewController;


    protected Exercise lastExerciseSelected;
    protected Program lastProgramSelected;

    protected List<String> muscles = new ArrayList<>();
    protected int exerciseCurrentColumnIndex = 0;
    protected int exerciseCurrentRowIndex = 0;
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    protected final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected final ProgramDatabase programDatabase = new ProgramDatabase();
    protected DisplayController.DisplayListener listener;

    public DisplayBase() throws DatabaseException {
    }


    public void setListener(DisplayController.DisplayListener listener) {
        this.listener = listener;
    }
}