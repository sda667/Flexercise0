package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Exercise;
import model.Program;
import model.ExerciseDatabase;
import model.ProgramDatabase;
import view.DisplayController;
import view.ExerciseViewController;
import view.ProgramViewController;
import java.io.IOException;
import java.util.List;


/**
 * Controller class as part of MVC architecture. This class launches the application.
 */
public class MainController extends Application implements DisplayController.DisplayListener {
    private ExerciseViewController exerciseViewController;
    private ProgramViewController programViewController;


    /**
     * Loads application from FXML and setting all controllers dependencies
     * @param stage Container in which to display application
     * @throws IOException Throws the exception
     */
    @Override
    public void start(Stage stage) throws IOException, DatabaseException {
        System.out.println("ici");
        // CREATE THE CONTROLLERS
        ProgramController programController = new ProgramController();
        System.out.println("ici");
        // LOAD THE FXML FILES
        FXMLLoader mainFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/hello-view.fxml"));
        FXMLLoader exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/exercise-view.fxml"));
        FXMLLoader programFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/program-view.fxml"));
        // LOAD THE ROOTS FROM THE FXML FILES
        BorderPane root = mainFxmlLoader.load();
        Parent exerciseRoot = exerciseFxmlLoader.load();
        Parent programRoot = programFxmlLoader.load();
        StackPane leftPane = new StackPane();
        leftPane.getChildren().addAll(programRoot, exerciseRoot);
        root.setLeft(leftPane);
        System.out.println("ici");
        // GETTING THE CONTROLLERS
        DisplayController displayController = mainFxmlLoader.getController();
        exerciseViewController = exerciseFxmlLoader.getController();
        programViewController = programFxmlLoader.getController();
        // SETTING THE LISTENERS
        displayController.setListener(this);
        exerciseViewController.setListener(this);
        programViewController.setListener(programController);
        // INITIALIZING THE CONTROLLERS
        programViewController.postInitialize();
        // SETTING THE DEPENDENCIES
        displayController.setExerciseViewController(exerciseViewController);
        displayController.setProgramViewController(programViewController);
        exerciseViewController.setProgramViewController(programViewController);
        programViewController.setExerciseViewController(exerciseViewController);
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);
        // SETTING THE SCENE
        StackPane rootPane = new StackPane();
        rootPane.getChildren().addAll(root);
        Scene scene = new Scene(rootPane, 1050, 800);
        stage.setTitle("FleXercise!");
        stage.setScene(scene);
        stage.show();
    }


    /**
     * main function to launch JavaFX application
     * @param args arguments from terminal
     */
    public static void main(String[] args) {
        launch();
    }


    /**
     * Function to save an exercise in database
     * @param exerciseName Name of the exercise
     * @param description Description of the exercise
     * @param difficulty Difficulty of the exercise
     * @param muscles Muscles used by the exercise
     * @param hasTimer Whether the exercise is a timed exercise or not
     * @param time Timer needed to perform exercise if it is timed
     * @param sets Sets needed to perform exercise if it isn't timed
     * @param reps Repetitions needed to perform exercise if it isn't timed
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException {
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
        ExerciseDatabase exerciseDB = new ExerciseDatabase();
        exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exercise.hasTimer(),exercise.getTime(), exercise.getSets(), exercise.getReps());
        exerciseViewController.addExercise();
    }


    /**
     * Function to save a program in database
     * @param programName Name of program
     * @param description Description of program
     * @param difficulty Difficulty of program
     * @param pause Pause time between 2 exercises in the program
     * @param programExerciseList List of exercises in the program
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) throws DatabaseException {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);
        ProgramDatabase db = new ProgramDatabase();
        db.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);
        programViewController.addProgram(program);
    }
}