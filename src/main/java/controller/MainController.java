package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;
import view.MainDisplayController;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;
import view.musicView.MusicViewController;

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
    private static final String FXML_PATH_MUSIC = "/view/music-view.fxml";
    private static final int WINDOW_WIDTH = 1100;
    private static final int WINDOW_HEIGHT = 800;
    private static final String WINDOW_TITLE = "FleXercise";
    private static final String LIGHT_STYLE = "/view/style_light.css";
    private static final String DARK_STYLE = "/view/style_dark.css";
    private boolean isDarkMode = false;
    private Stage currentStage;

    /**
     * Loads application from FXML and setting all controllers dependencies
     * @param stage Container in which to display application
     * @throws IOException Throws the exception
     */
    @Override
    public void start(Stage stage) throws IOException, DatabaseException {
        this.currentStage = stage;
        // CREATE THE CONTROLLERS
        ProgramController programController = new ProgramController();
        ExerciseController exerciseController = new ExerciseController();
        SessionController sessionController = new SessionController();
        StatisticsController statisticsController = new StatisticsController();
        MusicController musicController = new MusicController();
        // LOAD THE FXML FILES
        FXMLLoader mainFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MAIN));
        FXMLLoader exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_EXERCISE));
        FXMLLoader programFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_PROGRAM));
        FXMLLoader sessionFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_SESSION));
        FXMLLoader statisticsFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_STATISTICS));
        FXMLLoader musicFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MUSIC));
        // LOAD THE ROOTS FROM THE FXML FILES
        AnchorPane root = mainFxmlLoader.load();
        Parent exerciseRoot = exerciseFxmlLoader.load();
        Parent programRoot = programFxmlLoader.load();
        Parent sessionRoot = sessionFxmlloader.load();
        Parent statisticsRoot = statisticsFxmlloader.load();
        Parent musicRoot = musicFxmlloader.load();
        StackPane mainPane = new StackPane();
        mainPane.getChildren().addAll(programRoot, exerciseRoot, sessionRoot, statisticsRoot, musicRoot);
        AnchorPane.setLeftAnchor(mainPane, 5.0);
        AnchorPane.setTopAnchor(mainPane, 5.0);
        AnchorPane.setRightAnchor(mainPane, 170.0);
        AnchorPane.setBottomAnchor(mainPane, 5.0);
        root.getChildren().add(mainPane);
        // GETTING THE CONTROLLERS
        MainDisplayController mainDisplayController = mainFxmlLoader.getController();
        ExerciseViewController exerciseViewController = exerciseFxmlLoader.getController();
        ProgramViewController programViewController = programFxmlLoader.getController();
        SessionViewController sessionViewController = sessionFxmlloader.getController();
        StatisticsViewController statisticsViewController = statisticsFxmlloader.getController();
        MusicViewController musicViewController = musicFxmlloader.getController();

        setListeners(mainDisplayController, exerciseViewController, exerciseController, programViewController, programController, sessionViewController, sessionController, statisticsViewController, statisticsController, musicViewController, musicController);
        initControllers(programViewController, exerciseViewController, sessionViewController, musicViewController);
        setDependencies(mainDisplayController, exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController, exerciseRoot, programRoot, sessionRoot, statisticsRoot, musicRoot);
        setScene(stage, root, exerciseViewController);
    }

    /**
     * Set the dependencies for the controllers
     * @param mainDisplayController Controller for the main display
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     * @param exerciseRoot Parent for the exercise
     * @param programRoot Parent for the program
     * @param sessionRoot Parent for the session
     * @param statisticsRoot Parent for the statistics
     */
    private static void setDependencies(MainDisplayController mainDisplayController, ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController, Parent exerciseRoot, Parent programRoot, Parent sessionRoot, Parent statisticsRoot, Parent musicRoot) {
        setMainDisplayControllerDependencies(mainDisplayController, exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
        programViewController.setSessionViewController(sessionViewController);
        sessionViewController.setProgramViewController(programViewController);
        setControllersParents(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController, exerciseRoot, programRoot, sessionRoot, statisticsRoot, musicRoot);
    }
    /**
     * Set the dependencies for mainDisplayController
     * @param mainDisplayController Controller for the main display
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setMainDisplayControllerDependencies(MainDisplayController mainDisplayController, ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        mainDisplayController.setExerciseViewController(exerciseViewController);
        mainDisplayController.setProgramViewController(programViewController);
        mainDisplayController.setSessionViewController(sessionViewController);
        mainDisplayController.setStatisticsViewController(statisticsViewController);
        mainDisplayController.setMusicViewController(musicViewController);
    }

    /**
     * Set the parents for each controller
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     * @param exerciseRoot Parent for the exercise
     * @param programRoot Parent for the program
     * @param sessionRoot Parent for the session
     * @param statisticsRoot Parent for the statistics
     */
    private static void setControllersParents(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController, Parent exerciseRoot, Parent programRoot, Parent sessionRoot, Parent statisticsRoot, Parent musicRoot) {
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);
        sessionViewController.setParent(sessionRoot);
        statisticsViewController.setParent(statisticsRoot);
        musicViewController.setParent(musicRoot);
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
     * @param musicViewController StatisticsViewController
     * @param musicController StatisticsController
     */
    private void setListeners(MainDisplayController mainDisplayController, ExerciseViewController exerciseViewController, ExerciseController exerciseController, ProgramViewController programViewController, ProgramController programController, SessionViewController sessionViewController, SessionController sessionController, StatisticsViewController statisticsViewController, StatisticsController statisticsController, MusicViewController musicViewController, MusicController musicController) {
        mainDisplayController.setListener(this);
        exerciseViewController.setListener(exerciseController);
        programViewController.setListener(programController);
        sessionViewController.setListener(sessionController);
        statisticsViewController.setListener(statisticsController);
        musicViewController.setListener(musicController);
    }

    /**
     * Initialize the controllers
     *
     * @param programViewController  ProgramViewController
     * @param exerciseViewController ExerciseViewController
     * @param musicViewController
     */
    private static void initControllers(ProgramViewController programViewController, ExerciseViewController exerciseViewController, SessionViewController sessionViewController, MusicViewController musicViewController) {
        programViewController.postInitialize();
        exerciseViewController.postInitialize();
        sessionViewController.postInitialize();
        musicViewController.postInitialize();
    }

    /**
     * Set the scene for the application
     * @param stage Container in which to display application
     * @param root BorderPane root
     * @param exerciseViewController ExerciseViewController
     */
    private void setScene(@NotNull Stage stage, Pane root, @NotNull ExerciseViewController exerciseViewController) {
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource(LIGHT_STYLE)).toExternalForm());
        stage.setTitle(WINDOW_TITLE);
        stage.setScene(scene);
        stage.show();
        exerciseViewController.showExerciseMenu();
    }

    /**
     * Toggles the style of the application
     */
    @Override
    public void toggleStyle() {
        if (isDarkMode) {
            // Basculer vers le mode clair
            currentStage.getScene().getStylesheets().remove(Objects.requireNonNull(getClass().getResource(DARK_STYLE)).toExternalForm());
            currentStage.getScene().getStylesheets().add(Objects.requireNonNull(getClass().getResource(LIGHT_STYLE)).toExternalForm());
            isDarkMode = false;
        } else {
            // Basculer vers le mode sombre
            currentStage.getScene().getStylesheets().remove(Objects.requireNonNull(getClass().getResource(LIGHT_STYLE)).toExternalForm());
            currentStage.getScene().getStylesheets().add(Objects.requireNonNull(getClass().getResource(DARK_STYLE)).toExternalForm());
            isDarkMode = true;
        }

    }

    /**
     * main function to launch JavaFX application
     * @param args arguments from terminal
     */
    public static void main(String[] args) {
        launch();
    }
}