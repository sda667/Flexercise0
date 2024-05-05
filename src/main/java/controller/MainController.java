package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;
import view.MainDisplayController;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.io.IOException;
import java.util.Objects;


/**
 * Controller class as part of MVC architecture. This class launches the application.
 */
public class MainController extends Application implements MainDisplayController.DisplayListener {
    // CONSTANTS
    private static final String FXML_PATH_MAIN = "/view/main-view.fxml";
    private static final String FXML_PATH_EXERCISE = "/view/exercise-view.fxml";
    private static final String FXML_PATH_PROGRAM = "/view/program-view.fxml";
    private static final String FXML_PATH_SESSION = "/view/session-view.fxml";
    private static final String FXML_PATH_STATISTICS = "/view/statistics-view.fxml";
    private static final int WINDOW_WIDTH = 1100;
    private static final int WINDOW_HEIGHT = 800;
    private static final String WINDOW_TITLE = "FleXercise";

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
        ExerciseViewController exerciseViewController = exerciseFxmlLoader.getController();
        ProgramViewController programViewController = programFxmlLoader.getController();
        SessionViewController sessionViewController = sessionFxmlloader.getController();
        StatisticsViewController statisticsViewController = statisticsFxmlloader.getController();

        setListeners(mainDisplayController, exerciseViewController, exerciseController, programViewController, programController, sessionViewController, sessionController, statisticsViewController, statisticsController);

        initControllers(programViewController, exerciseViewController, sessionViewController);

        setDependencies(mainDisplayController, exerciseViewController, programViewController, sessionViewController, statisticsViewController, exerciseRoot, programRoot, sessionRoot, statisticsRoot);

        setScene(stage, root, exerciseViewController);
    }

    /**
     * Set the dependencies for the controllers
     * @param mainDisplayController MainDisplayController
     * @param exerciseViewController ExerciseViewController
     * @param programViewController  ProgramViewController
     * @param sessionViewController SessionViewController
     * @param statisticsViewController StatisticsViewController
     * @param exerciseRoot Parent
     * @param programRoot Parent
     * @param sessionRoot Parent
     * @param statisticsRoot Parent
     */
    private static void setDependencies(MainDisplayController mainDisplayController, ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, Parent exerciseRoot, Parent programRoot, Parent sessionRoot, Parent statisticsRoot) {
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
    }

    /**
     * Set the listeners for the controllers
     * @param mainDisplayController MainDisplayController
     * @param exerciseViewController ExerciseViewController
     * @param exerciseController ExerciseController
     * @param programViewController ProgramViewController
     * @param programController ProgramController
     * @param sessionViewController SessionViewController
     * @param sessionController SessionController
     * @param statisticsViewController StatisticsViewController
     * @param statisticsController StatisticsController
     */
    private void setListeners(MainDisplayController mainDisplayController, ExerciseViewController exerciseViewController, ExerciseController exerciseController, ProgramViewController programViewController, ProgramController programController, SessionViewController sessionViewController, SessionController sessionController, StatisticsViewController statisticsViewController, StatisticsController statisticsController) {
        mainDisplayController.setListener(this);
        exerciseViewController.setListener(exerciseController);
        programViewController.setListener(programController);
        sessionViewController.setListener(sessionController);
        statisticsViewController.setListener(statisticsController);
    }

    /**
     * Initialize the controllers
     * @param programViewController ProgramViewController
     * @param exerciseViewController ExerciseViewController
     */
    private static void initControllers(ProgramViewController programViewController, ExerciseViewController exerciseViewController, SessionViewController sessionViewController) {
        programViewController.postInitialize();
        exerciseViewController.postInitialize();
        sessionViewController.postInitialize();
    }

    /**
     * Set the scene for the application
     * @param stage Container in which to display application
     * @param root BorderPane root
     * @param exerciseViewController ExerciseViewController
     */
    private void setScene(@NotNull Stage stage, BorderPane root, @NotNull ExerciseViewController exerciseViewController) {
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/view/styles.css")).toExternalForm());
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