package view;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;

import java.util.*;

import javafx.animation.Timeline;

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
    public Button startSessionButton;

    public Button sessionNextButton;
    public Button sessionEndButton;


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
    protected Integer timeSeconds = 0; // Temps en secondes
    @FXML
    protected int currentExerciseIndex = 0; // Ajoutez cette ligne pour garder la trace de l'exercice actuel

    @FXML
    protected Label currentExerciseNameLabel; // Assurez-vous que l'ID correspond à fx:id dans le fichier FXML
    @FXML
    protected Label timerLabel;
    @FXML
    protected GridPane programGrid;
    @FXML
    protected Label exerciseMusclesSelected;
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
    protected VBox newExercisePane;
    @FXML
    protected TextField exerciseNameTextField;
    @FXML
    protected TextField exerciseWorkedMusclesTextField;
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
    protected ExerciseViewController exerciseViewController; //Controleur de la vue des exercices
    @FXML
    protected ProgramViewController programViewController; //Controleur de la vue des programmes


    protected Exercise lastExerciseSelected;
    protected Program lastProgramSelected;
    protected String autoCompleteVariable = "";
    protected String musclesUsed;
    protected List<String> muscles = new ArrayList<>();
    protected int exerciseCurrentColumnIndex = 0;
    protected int exerciseCurrentRowIndex = 0;
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    protected final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    protected final ProgramDatabase programDatabase = new ProgramDatabase();

    protected DisplayController.DisplayListener listener;

    public void setListener(DisplayController.DisplayListener listener) {
        this.listener = listener;
    }
}
