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
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.io.IOException;


/**
 * Controller class as part of MVC architecture. This class launches the application.
 */
public class MainController extends Application implements MainDisplayController.DisplayListener {
    // CONSTANTS
    private static final String FXML_PATH_MAIN = "/view/hello-view.fxml";
    private static final String FXML_PATH_EXERCISE = "/view/exercise-view.fxml";
    private static final String FXML_PATH_PROGRAM = "/view/program-view.fxml";
    private static final String FXML_PATH_SESSION = "/view/session-view.fxml";
    private static final String FXML_PATH_STATISTICS = "/view/statistics-view.fxml";
    private static final int WINDOW_WIDTH = 1000;
    private static final int WINDOW_HEIGHT = 700;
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
        SessionController sessionController = new SessionController();
        StatisticsController statisticsController = new StatisticsController();
        // LOAD THE FXML FILES
        FXMLLoader mainFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MAIN));
        FXMLLoader exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_EXERCISE));
        FXMLLoader programFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_PROGRAM));
        FXMLLoader sessionFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_SESSION));
        FXMLLoader statisticsFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_STATISTICS));
        // LOAD THE ROOTS FROM THE FXML FILES
        BorderPane root = mainFxmlLoader.load();
        Parent exerciseRoot = exerciseFxmlLoader.load();
        Parent programRoot = programFxmlLoader.load();
        Parent sessionRoot = sessionFxmlloader.load();
        Parent statisticsRoot = statisticsFxmlloader.load();

        StackPane leftPane = new StackPane();
        leftPane.getChildren().addAll(programRoot, exerciseRoot, sessionRoot, statisticsRoot);
        root.setLeft(leftPane);
        // GETTING THE CONTROLLERS
        MainDisplayController mainDisplayController = mainFxmlLoader.getController();
        exerciseViewController = exerciseFxmlLoader.getController();
        ProgramViewController programViewController = programFxmlLoader.getController();
        SessionViewController sessionViewController = sessionFxmlloader.getController();
        StatisticsViewController statisticsViewController = statisticsFxmlloader.getController();

        exerciseController.setExerciseViewController(exerciseViewController);
        // SETTING THE LISTENERS
        mainDisplayController.setListener(this);
        exerciseViewController.setListener(exerciseController);
        programViewController.setListener(programController);
        sessionViewController.setListener(sessionController);
        statisticsViewController.setListener(statisticsController);
        // INITIALIZING THE CONTROLLERS
        programViewController.postInitialize();
        exerciseViewController.postInitialize();
        // SETTING THE DEPENDENCIES
        mainDisplayController.setExerciseViewController(exerciseViewController);
        mainDisplayController.setProgramViewController(programViewController);
        mainDisplayController.setSessionViewController(sessionViewController);
        mainDisplayController.setStatisticsViewController(statisticsViewController);
        exerciseViewController.setProgramViewController(programViewController);
        exerciseViewController.setSessionViewController(sessionViewController);
        exerciseViewController.setStatisticsViewController(statisticsViewController);
        programViewController.setExerciseViewController(exerciseViewController);
        programViewController.setSessionViewController(sessionViewController);
        programViewController.setStatisticsViewController(statisticsViewController);
        sessionViewController.setProgramViewController(programViewController);
        sessionViewController.setExerciseViewController(exerciseViewController);
        sessionViewController.setStatisticsViewController(statisticsViewController);
        statisticsViewController.setProgramViewController(programViewController);
        statisticsViewController.setExerciseViewController(exerciseViewController);
        statisticsViewController.setSessionViewController(sessionViewController);
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);
        sessionViewController.setParent(sessionRoot);
        statisticsViewController.setParent(statisticsRoot);

        // SETTING THE SCENE
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/view/styles.css").toExternalForm());
        stage.setTitle(WINDOW_TITLE);
        stage.setScene(scene);
        stage.show();
        exerciseViewController.showExerciseMenu();
    }
    /**
     * main function to launch JavaFX application
     * @param args arguments from terminal
     */
    public static void main(String[] args) {
        launch();
    }
}