package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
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
        AnchorPane.setLeftAnchor(mainPane, 10.0);
        AnchorPane.setTopAnchor(mainPane, 10.0);
        AnchorPane.setRightAnchor(mainPane, 210.0);
        AnchorPane.setBottomAnchor(mainPane, 10.0);
        root.getChildren().add(mainPane);
        // GETTING THE CONTROLLERS
        MainDisplayController mainDisplayController = mainFxmlLoader.getController();
        ExerciseViewController exerciseViewController = exerciseFxmlLoader.getController();
        ProgramViewController programViewController = programFxmlLoader.getController();
        SessionViewController sessionViewController = sessionFxmlloader.getController();
        StatisticsViewController statisticsViewController = statisticsFxmlloader.getController();
        MusicViewController musicViewController = musicFxmlloader.getController();

        setListeners(mainDisplayController, exerciseViewController, exerciseController, programViewController, programController, sessionViewController, sessionController, statisticsViewController, statisticsController, musicViewController, musicController);
        initControllers(programViewController, exerciseViewController, sessionViewController);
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
        setExerciseViewControllerDependencies(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
        setProgramViewControllerDependencies(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
        setSessionViewControllerDependencies(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
        setStatisticsViewControllerDependencies(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
        setMusicViewControllerDependencies(exerciseViewController, programViewController, sessionViewController, statisticsViewController, musicViewController);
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
     * Set the dependencies for exerciseViewController
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setExerciseViewControllerDependencies(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        exerciseViewController.setProgramViewController(programViewController);
        exerciseViewController.setSessionViewController(sessionViewController);
        exerciseViewController.setStatisticsViewController(statisticsViewController);
        exerciseViewController.setMusicViewController(musicViewController);
    }

    /**
     * Set the dependencies for programViewController
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setProgramViewControllerDependencies(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        programViewController.setExerciseViewController(exerciseViewController);
        programViewController.setSessionViewController(sessionViewController);
        programViewController.setStatisticsViewController(statisticsViewController);
        programViewController.setMusicViewController(musicViewController);
    }

    /**
     * Set the dependencies for sessionViewController
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setSessionViewControllerDependencies(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        sessionViewController.setProgramViewController(programViewController);
        sessionViewController.setExerciseViewController(exerciseViewController);
        sessionViewController.setStatisticsViewController(statisticsViewController);
        sessionViewController.setMusicViewController(musicViewController);
    }

    /**
     * Set the dependencies for statisticsViewController
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setStatisticsViewControllerDependencies(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        statisticsViewController.setProgramViewController(programViewController);
        statisticsViewController.setExerciseViewController(exerciseViewController);
        statisticsViewController.setSessionViewController(sessionViewController);
        statisticsViewController.setMusicViewController(musicViewController);
    }

    /**
     * Set the dependencies for musicViewController
     * @param exerciseViewController Controller for the view part of exercises
     * @param programViewController  Controller for the view part of programs
     * @param sessionViewController Controller for the view part of the session
     * @param statisticsViewController Controller for the view part of statistics
     */
    private static void setMusicViewControllerDependencies(ExerciseViewController exerciseViewController, ProgramViewController programViewController, SessionViewController sessionViewController, StatisticsViewController statisticsViewController, MusicViewController musicViewController) {
        musicViewController.setProgramViewController(programViewController);
        musicViewController.setExerciseViewController(exerciseViewController);
        musicViewController.setSessionViewController(sessionViewController);
        musicViewController.setStatisticsViewController(statisticsViewController);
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
     * @param programViewController  ProgramViewController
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
    private void setScene(@NotNull Stage stage, Pane root, @NotNull ExerciseViewController exerciseViewController) {
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/view/styles_2.css")).toExternalForm());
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