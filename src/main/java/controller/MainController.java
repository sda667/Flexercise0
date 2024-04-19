package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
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
    private DisplayController displayController;
    private ExerciseViewController exerciseViewController;
    private ProgramViewController programViewController;

    /**
     * Loads application from FXML
     * @param stage container in which to display application
     * @throws IOException
     */
    @Override
    public void start(Stage stage) throws IOException {
        //Load FXML file 
        FXMLLoader mainFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/hello-view.fxml"));
        FXMLLoader exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/exercise-view.fxml"));
        FXMLLoader programFxmlLoader = new FXMLLoader(MainController.class.getResource("/view/program-view.fxml"));
        //Loading the user interface from the FXML files
        BorderPane root = mainFxmlLoader.load();
        Parent exerciseRoot = exerciseFxmlLoader.load();
        Parent programRoot = programFxmlLoader.load();

        StackPane leftPane = new StackPane();
        leftPane.getChildren().addAll(exerciseRoot, programRoot);


        root.setLeft(leftPane);
        //Getting the controllers from the FXML loaders
        displayController = mainFxmlLoader.getController();
        exerciseViewController = exerciseFxmlLoader.getController();
        programViewController = programFxmlLoader.getController();
        //Setting the listeners for the controllers
        displayController.setListener(this);
        exerciseViewController.setListener(this);
        programViewController.setListener(this);
        //Setting the controllers for the display controller
        displayController.setExerciseViewController(exerciseViewController);
        displayController.setProgramViewController(programViewController);
        //Setting the controllers for the exercise controller
        exerciseViewController.setProgramViewController(programViewController);
        //Setting the controllers for the program controller
        programViewController.setExerciseViewController(exerciseViewController);
        //Setting the parent in controllers
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);

        StackPane rootPane = new StackPane();
        rootPane.getChildren().addAll(root);
        Scene scene = new Scene(rootPane, 1000, 800);
        stage.setTitle("Hello!");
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
     * @param exerciseName name of exercise
     * @param description description of exercise
     * @param difficulty difficulty of exercise
     * @param muscles muscles used by exercise
     * @param hasTimer whether the exercise is a timed exercise
     * @param time timer needed to perform exercise if it is timed
     * @param sets sets needed to perform exercise if it isn't timed
     * @param reps repetitions needed to perform exercise if it isn't timed
     * @throws DatabaseException exception in case of incorrect database access
     */
    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException {
        System.out.println(hasTimer);
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
        ExerciseDatabase db = new ExerciseDatabase();
        db.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exercise.hasTimer(),exercise.getTime(), exercise.getSets(), exercise.getReps());
        exerciseViewController.addExercise();
    }

    /**
     * Function to save a program in database
     * @param programName name of program
     * @param description description of program
     * @param difficulty difficulty of program
     * @param pause pause time in between exercises in the program
     * @param programExerciseList list of exercises in the program
     * @throws DatabaseException exception in case of incorrect database access
     */
    public void saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) throws DatabaseException {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);

        ProgramDatabase db = new ProgramDatabase();
        db.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);

        program.setProgramExercises();
        programViewController.addProgram(program);
    }
}
