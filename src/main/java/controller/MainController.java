package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;
import view.MainDisplayController;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionMusicViewController;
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
    private static final String FXML_PATH_MUSIC_PLAYER = "/view/music-player-view.fxml";
    private static final int WINDOW_WIDTH = 1100;
    private static final int WINDOW_HEIGHT = 800;
    private static final String WINDOW_TITLE = "FleXercise";
    private static final String LIGHT_STYLE = "/view/style_light.css";
    private static final String DARK_STYLE = "/view/style_dark.css";
    // CONTROLLERS display
    private MainDisplayController mainDisplayController;
    private ExerciseViewController exerciseViewController;
    private MusicViewController musicViewController;
    private ProgramViewController programViewController;
    private SessionViewController sessionViewController;
    private StatisticsViewController statisticsViewController;
    private SessionMusicViewController sessionMusicViewController;
    // CONTROLLERS logic
    private ExerciseController exerciseController;
    private ProgramController programController;
    private SessionController sessionController;
    private StatisticsController statisticsController;
    private MusicController musicController;
    //FXMLLoader
    private FXMLLoader mainFxmlLoader;
    private FXMLLoader exerciseFxmlLoader;
    private FXMLLoader programFxmlLoader;
    private FXMLLoader sessionFxmlloader;
    private FXMLLoader statisticsFxmlloader;
    private FXMLLoader musicFxmlloader;
    private FXMLLoader musicPlayerFxmlloader;
    //FXML ROOTs
    private AnchorPane root;
    private Parent exerciseRoot;
    private Parent programRoot;
    private Parent sessionRoot;
    private Parent statisticsRoot;
    private Parent musicRoot;
    private Parent sessionMusicRoot;
    // VARIABLES
    private boolean isDarkMode = false;
    private Stage currentStage;

    /**
     * Loads application from FXML and setting all controllers dependencies
     * @param stage Container in which to display application
     * @throws IOException Throws the exception
     */
    @Override
    public  void start(Stage stage) throws IOException, DatabaseException {
        currentStage = stage;
        // CREATE THE CONTROLLERS
        setControllers();
        // LOAD THE FXML FILES
        loadFxml();
        // LOAD THE ROOTS FROM THE FXML FILES
        loadFxmlRoot();

        StackPane mainPane = new StackPane();
        mainPane.getChildren().addAll(programRoot, exerciseRoot, sessionRoot, statisticsRoot, musicRoot, sessionMusicRoot);
        setAnchorPane(mainPane);
        root.getChildren().add(mainPane);
        // GETTING THE CONTROLLERS
        setViewControllers();
        setListeners();
        initControllers();
        setDependencies();
        setScene(stage);

    }

    /**
     * Load the FXML roots
     * @throws IOException Throws the exception
     */
    private void loadFxmlRoot() throws IOException {
        root = mainFxmlLoader.load();
        exerciseRoot = exerciseFxmlLoader.load();
        programRoot = programFxmlLoader.load();
        sessionRoot = sessionFxmlloader.load();
        statisticsRoot = statisticsFxmlloader.load();
        musicRoot = musicFxmlloader.load();
        sessionMusicRoot = musicPlayerFxmlloader.load();
    }

    /**
     * Set the anchor pane for the main pane
     * @param mainPane StackPane
     */
    private static void setAnchorPane(StackPane mainPane) {
        AnchorPane.setLeftAnchor(mainPane, 5.0);
        AnchorPane.setTopAnchor(mainPane, 5.0);
        AnchorPane.setRightAnchor(mainPane, 170.0);
        AnchorPane.setBottomAnchor(mainPane, 5.0);
    }

    /**
     * Set the view controllers
     */
    private void setViewControllers() {
        mainDisplayController = mainFxmlLoader.getController();
        exerciseViewController = exerciseFxmlLoader.getController();
        programViewController = programFxmlLoader.getController();
        sessionViewController = sessionFxmlloader.getController();
        statisticsViewController = statisticsFxmlloader.getController();
        musicViewController = musicFxmlloader.getController();
        sessionMusicViewController = musicPlayerFxmlloader.getController();
    }

    /**
     * Load the FXML files
     */
    private void loadFxml() {
        mainFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MAIN));
        exerciseFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_EXERCISE));
        programFxmlLoader = new FXMLLoader(MainController.class.getResource(FXML_PATH_PROGRAM));
        sessionFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_SESSION));
        statisticsFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_STATISTICS));
        musicFxmlloader = new FXMLLoader(MainController.class.getResource(FXML_PATH_MUSIC));
        musicPlayerFxmlloader =  new FXMLLoader(MainController.class.getResource(FXML_PATH_MUSIC_PLAYER));
    }

    /**
     * Set the controllers
     */
    private void setControllers() {
        programController = new ProgramController();
        exerciseController = new ExerciseController();
        sessionController = new SessionController();
        statisticsController = new StatisticsController();
        musicController = new MusicController();
        sessionMusicViewController = new SessionMusicViewController();
        musicViewController = new MusicViewController();
    }

    /**
     * Set the dependencies for the controllers
     */
    private void setDependencies() {
        setMainDisplayControllerDependencies();
        programViewController.setSessionViewController(sessionViewController);
        sessionViewController.setProgramViewController(programViewController);
        setControllersParents();
    }
    /**
     * Set the dependencies for mainDisplayController
     */
    private void setMainDisplayControllerDependencies() {
        mainDisplayController.setExerciseViewController(exerciseViewController);
        mainDisplayController.setProgramViewController(programViewController);
        mainDisplayController.setSessionViewController(sessionViewController);
        mainDisplayController.setStatisticsViewController(statisticsViewController);
        mainDisplayController.setMusicViewController(musicViewController);
        mainDisplayController.setSessionMusicViewController(sessionMusicViewController);
    }

    /**
     * Set the parents for each controller
     */
    private void setControllersParents() {
        exerciseViewController.setParent(exerciseRoot);
        programViewController.setParent(programRoot);
        sessionViewController.setParent(sessionRoot);
        statisticsViewController.setParent(statisticsRoot);
        musicViewController.setParent(musicRoot);
        sessionMusicViewController.setParent(musicRoot);
    }

    /**
     * Set the listeners for the controllers
     */
    private void setListeners() {
        mainDisplayController.setListener(this);
        exerciseViewController.setListener(exerciseController);
        programViewController.setListener(programController);
        sessionViewController.setListener(sessionController);
        statisticsViewController.setListener(statisticsController);
        musicViewController.setListener(musicController);
        sessionMusicViewController.setListener(musicController);
    }


    /**
     * Initialize the controllers
     */
    private void initControllers() {
        programViewController.postInitialize();
        exerciseViewController.postInitialize();
        sessionViewController.postInitialize();
        musicViewController.postInitialize();
        sessionMusicViewController.postInitialize();
    }

    /**
     * Set the scene for the application
     * @param stage Container in which to display application
     */
    private void setScene(@NotNull Stage stage) {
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
            mainDisplayController.setTextToggleButton("Dark Mode");
            currentStage.getScene().getStylesheets().remove(Objects.requireNonNull(getClass().getResource(DARK_STYLE)).toExternalForm());
            currentStage.getScene().getStylesheets().add(Objects.requireNonNull(getClass().getResource(LIGHT_STYLE)).toExternalForm());
            isDarkMode = false;
        } else {
            mainDisplayController.setTextToggleButton("Light Mode");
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