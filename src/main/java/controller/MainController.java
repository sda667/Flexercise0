package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import view.MainDisplayController;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import java.io.IOException;


/**
 * Controller class as part of MVC architecture. This class launches the application.
 */
public class MainController extends Application implements MainDisplayController.DisplayListener {
    // CONSTANTS
    private static final String FXML_PATH_MAIN = "/view/hello-view.fxml";
    private static final String FXML_PATH_EXERCISE = "/view/exercise-view.fxml";
    private static final String FXML_PATH_PROGRAM = "/view/program-view.fxml";
    private static final int WINDOW_WIDTH = 1920;
    private static final int WINDOW_HEIGHT = 1080;
    private static final String WINDOW_TITLE = "FleXercise!";
    private ExerciseViewController exerciseViewController;
    /**
     * Loads application from FXML and setting all controllers dependencies
     * @param stage Container in which to display application
     * @throws IOException Throws the exception
     */
    @Override
    public void start(Stage stage) throws IOException, DatabaseException {
        // CREATE THE CONTROLLERS
        ProgramController programController = new ProgramController();
        ExerciseController exerciseController = new ExerciseController();
        // LOAD THE FXML FILES
        FXMLLoader mainFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MAIN));
        FXMLLoader exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_EXERCISE));
        FXMLLoader programFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_PROGRAM));
        // LOAD THE ROOTS FROM THE FXML FILES
        BorderPane root = mainFxmlLoader.load();
        Parent exerciseRoot = exerciseFxmlLoader.load();
        Parent programRoot = programFxmlLoader.load();
        StackPane leftPane = new StackPane();
        leftPane.getChildren().addAll(programRoot, exerciseRoot);
        root.setLeft(leftPane);
        // GETTING THE CONTROLLERS
        MainDisplayController mainDisplayController = mainFxmlLoader.getController();
        exerciseViewController = exerciseFxmlLoader.getController();
        ProgramViewController programViewController = programFxmlLoader.getController();
        // SETTING THE LISTENERS
        mainDisplayController.setListener(this);
        exerciseViewController.setListener(exerciseController);
        programViewController.setListener(programController);
        // INITIALIZING THE CONTROLLERS
        programViewController.postInitialize();
        exerciseViewController.postInitialize();
        // SETTING THE DEPENDENCIES
        mainDisplayController.setExerciseViewController(exerciseViewController);
        mainDisplayController.setProgramViewController(programViewController);
        exerciseViewController.setProgramViewController(programViewController);
        programViewController.setExerciseViewController(exerciseViewController);
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);
        // SETTING THE SCENE
        StackPane rootPane = new StackPane();
        rootPane.getChildren().addAll(root);
        Scene scene = new Scene(rootPane, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        stage.setTitle(WINDOW_TITLE);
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
}