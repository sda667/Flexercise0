package view.sessionView;

import javafx.animation.KeyFrame;
import javafx.application.Platform;
import javafx.beans.property.DoubleProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.media.MediaPlayer;
import model.Exercise;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.animation.Timeline;
import org.jetbrains.annotations.NotNull;
import view.errorMessages.DatabaseAlertsBoxes;
import view.musicView.MusicViewController;
import view.programView.ProgramViewController;


/**
 * Class used to manage the view for the session
 */
public class SessionViewController {
    @FXML
    public Label preTimer;
    @FXML
    public VBox principalDisplay;
    @FXML
    public Button exerciseFinishedButton;
    @FXML
    protected Label timerLabel;
    @FXML
    public Label currentExerciseNameDescription;
    @FXML
    protected Label currentExerciseNameLabel;
    @FXML
    public Label timerPause;
    @FXML
    Timeline timeline;
    @FXML
    Timeline pauseTimeline;
    @FXML
    public Label sets;
    @FXML
    public Label reps;
    @FXML
    public Label sessionDetailsLabel;
    @FXML
    public ScrollPane sessionDetailsScrollPane;
    @FXML
    public BorderPane sessionMenu;
    @FXML
    public Button startSessionButton;
    @FXML
    public Button sessionNextButton;
    @FXML
    public Button sessionEndButton;
    @FXML
    private VBox musicControlsContainer;
    protected ProgramViewController programViewController;
    protected Parent sessionRoot;
    protected SessionViewListener listener;
    ImageView imageViewExercise;
    final SessionTimerView sessionTimerView;
    final SessionExerciseView sessionExerciseView;
    int currentExerciseIndex = 0;
    boolean programCompletionHandled = false;
    SessionMusicView musicControlsController;


    //Getters
    public Label getCurrentExerciseNameLabel() {return currentExerciseNameLabel;}
    public Label getCurrentExerciseNameDescription() {return currentExerciseNameDescription;}
    public Label getSets(){return this.sets;}
    public Label getReps(){return this.reps;}
    public ImageView getImageViewExercise() {return imageViewExercise;}
    public VBox getPrincipalDisplay() {return principalDisplay;}
    public List<Node> getPrincipalDisplayChildren(){return getPrincipalDisplay().getChildren();}
    public SessionMusicView getMusicControlsController() {return musicControlsController;}
    public MediaPlayer getMusicControllerMediaPlayer(){return getMusicControlsController().mediaPlayer;}
    public DoubleProperty getVolumeSliderValue(){return getMusicControlsController().volumeSlider.valueProperty();}
    public Label getTimerLabel() {return timerLabel;}
    public Timeline getTimeline() {return timeline;}
    public boolean musicConformationDialog(){return musicControlsController.showMusicConfirmationDialog();}
    public String getPreTimerText(){return preTimer.getText();}
    public int getLastProgramSelectedPause(){return programViewController.getLastProgramSelectedPause();}
    public String[] getViewControllerLastProgramExerciseList(){return programViewController.getLastProgramExerciseList();}
    public boolean isProgramCompletionHandled() {return programCompletionHandled;}
    public int getCurrentExerciseIndex() {return currentExerciseIndex;}
    public List<KeyFrame> getPauseTimeLineKeyFrames(){return pauseTimeline.getKeyFrames();}
    public List<KeyFrame> getTimeLineKeyFrames(){return timeline.getKeyFrames();}
    public Label getTimerPause() {return timerPause;}

    //Setters
    /**
     * Set the listener for the session view controller
     * @param programViewController ProgramViewController
     */
    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setCurrentExerciseNameLabel(String text) {getCurrentExerciseNameLabel().setText(text);}
    public void setProgramCompletionHandled(boolean programCompletionHandled) {this.programCompletionHandled = programCompletionHandled;}
    public void setCurrentExerciseNameDescription(String text) {getCurrentExerciseNameDescription().setText(text);}
    public void setSessionDetailsLabel(String text) {sessionDetailsLabel.setText(text);}
    public void setSetsLabel(String text) {sets.setText(text);}
    public void setRepsLabel(String text) {reps.setText(text);}
    public void setImageViewExercise(Image imageViewExercise) {this.imageViewExercise = new ImageView(imageViewExercise);}
    public void setImageHeight(int imageHeight) {getImageViewExercise().setFitHeight(imageHeight);}
    public void setImageWidth(int imageWidth) {getImageViewExercise().setFitWidth(imageWidth);}
    public void setMusicControlsController(SessionMusicView musicControlsController) {this.musicControlsController = musicControlsController;}
    public void setMediaVolume(double volume) {getMusicControllerMediaPlayer().setVolume(volume);}
    public void stopTimeLine() {timeline.stop();}
    public void stopPauseTimeLine() {pauseTimeline.stop();}
    public void setTimeLine(Timeline timeLine){timeline=timeLine;}
    public void setPauseTimeLine(Timeline timeLine){pauseTimeline=timeLine;}
    public void setMusicControllerVolume(String volume) {musicControlsController.setVolumeLabel(volume);}
    public void setPreTimerLabel(String text) {preTimer.setText(text);}
    public void setCurrentExerciseIndex(int index) {currentExerciseIndex = index;}
    public void setTimeLineCycleCount(int animation){timeline.setCycleCount(animation);}
    public void setPauseTimeLineCycleCount(int animation){pauseTimeline.setCycleCount(animation);}
    public void updateSessionTimer(Label timerPause){sessionTimerView.updateTimer(timerPause,"Pause: ");}
    public void playTimeLineFromStart(){timeline.playFromStart();}
    public void playPauseTimeLineFromStart(){pauseTimeline.playFromStart();}

    // Setter for the visibility
    public void setSetsVisible(boolean visible) {getSets().setVisible(visible);}
    public void setRepsVisible(boolean visible) {getReps().setVisible(visible);}
    public void setCurrentExerciseNameDescriptionVisible(boolean visible) {getCurrentExerciseNameDescription().setVisible(visible);}
    public void setCurrentExerciseNameNameLabelVisible(boolean visible) {getCurrentExerciseNameLabel().setVisible(visible);}
    public void sessionMenuVisibility(boolean show){sessionMenu.setVisible(show);}
    public void setSessionDetailsScrollPaneVisibility(boolean show){sessionDetailsScrollPane.setVisible(show);}
    public void setTimerLabelVisibility(boolean show){timerLabel.setVisible(show);}
    public void setExerciseFinishedButtonVisibility(boolean show){exerciseFinishedButton.setVisible(show);}
    public void setPrincipalDisplayVisibility(boolean show){principalDisplay.setVisible(show);}
    public void setPreTimerVisibility(boolean show){preTimer.setVisible(show);}
    public void setTimerPauseVisibility(boolean show){timerPause.setVisible(show);}

    /**
     * Set the parent for the session view controller
     * @param sessionRoot Parent
     */
    public void setParent(Parent sessionRoot) { this.sessionRoot = sessionRoot; }

    /**
     * Set the listener for the session view controller
     * @param listener SessionController
     */
    public void setListener(SessionViewListener listener) { this.listener = listener; }
    /**
     * Adds an ImageView to the principal display.
     * @param image the ImageView to add to the principal display
     */
    public void addToPrincipalDisplay(ImageView image) {getPrincipalDisplayChildren().add(image);}
    /**
     * Removes an ImageView from the principal display.
     * @param image the ImageView to remove from the principal display
     */
    public void principalDisplayChildrenRemove(ImageView image) {getPrincipalDisplayChildren().remove(image);}

    public SessionViewController() {
        sessionTimerView = new SessionTimerView(this);
        sessionExerciseView = new SessionExerciseView(this);
    }

    /**
     * Initializes the music player view.
     */
    @FXML
    private void initialize() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/music-player-view.fxml"));
            VBox musicControls = loader.load();
            setMusicControlsController(loader.getController());
            musicControlsController.setSessionViewController(this);
            musicControlsContainer.getChildren().add(musicControls);
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while loading FXML for music player", true);
        }
    }
    /**
     * Shows or hides the music controls.
     * @param show a boolean indicating whether to show or hide the music controls components
     */
    public void showMusicControls(boolean show) {
        musicControlsController.setChangeMusicButtonVisible(show);
        musicControlsController.setPlayPauseButtonVisible(show);
        musicControlsController.setPreviousMusicButtonVisible(show);
        musicControlsController.setNextMusicButtonVisible(show);
        musicControlsController.setProgressBarVisible(show);
        musicControlsController.setSelectPlaylistVisible(show);
        musicControlsController.setMusicChoiceVisible(show);
        musicControlsController.setVolumeVisible(show);
        musicControlsController.setVolumeSliderVisible(show);
    }
    public void postInitialize(){}

    /**
     * Change view to session menu
     */
    public void showSessionMenu() {
        sessionRoot.toFront();
        sessionMenuVisibility(true);
        principalDisplay.setVisible(false);
    }

    /**
     * Receives a list of exercises and sets up the session menu so that a session can be started
     * @param exerciseListInfo String with the list of exercise to be performed during the session
     */
    public void applySession(String exerciseListInfo) {
        this.resetSession();
        this.setSessionDetailsLabel(exerciseListInfo);
        this.setSessionDetailsScrollPaneVisibility(true);
        this.showSessionMenu();
    }

    /**
     * Handles the start of the exercises routine. It initializes the list of exercises
     * for the program selected, start the timer and show details for the ongoing exercise.
     */
    void handleStart() {
        if (programViewController.lastProgramSelected == null) {
            return;
        }
        if (currentExerciseIndex==0){
            setProgramCompletionHandled(false);
        }
        List<Exercise> exerciseList = createExerciseListFromSelectedProgram();
        sessionTimerView.stopTimelineIfRunning();
        sessionTimerView.stopAndHidePreTimer();
        sessionTimerView.displayTimerLabel();
        hideExerciseFinishedButton();
        currentExerciseNameLabel.setVisible(true);
        currentExerciseNameDescription.setVisible(true);
        if (currentExerciseIndex < exerciseList.size()) {
            Exercise currentExercise = exerciseList.get(currentExerciseIndex);
            sessionExerciseView.displayCurrentExerciseInformation(currentExercise);
            sessionExerciseView.displayExerciseImage(currentExercise);
            if (currentExercise.getExerciseTimer()) {
                sessionTimerView.handleRoutineExerciseWithTimer(currentExercise, exerciseList);
            } else {
                sessionTimerView.handleRoutineExerciseWithoutTimer(currentExercise);
            }
            listener.updateStatistics(currentExercise.getName(), currentExercise.getExerciseSets(), currentExercise.getExerciseReps(), currentExercise.getExerciseTime());
        }
    }

    /**
     * Hides the exercise finished button.
     */
    private void hideExerciseFinishedButton() {
        exerciseFinishedButton.setVisible(false);
    }

    /**
     * Creates a list of exercises from the selected program.
     * @return List of exercises from the selected program
     */
    @NotNull
    private List<Exercise> createExerciseListFromSelectedProgram() {
        List<Exercise> exerciseList = new ArrayList<>();
        for (String exerciseName : programViewController.getLastProgramExerciseList()) {
            Exercise exercise = listener.getExerciseByName(exerciseName);
            exerciseList.add(exercise);
        }
        return exerciseList;
    }

    /**
     * Handles the pre-timer countdown before starting the exercise session.
     * This method displays a countdown timer for 5 seconds, updating the pre-timer label accordingly.
     * Once the countdown finishes, it hides the pre-timer label and starts the exercise session.
     */
    public void startSession(){
        sessionTimerView.handlePreTimer();
    }

    /**
     * Handles the end of the current exercise in the exercise routine.
     * If there are more exercises remaining, it increments the current exercise
     * index, pauses the routine, hides the pause display, and starts the next exercise.
     * If there are no more exercises remaining, it stops the timeline.
     * @param exerciseList the list of exercises in the exercise routine
     */
    void handleExerciseEnd(@NotNull List<Exercise> exerciseList) {
        if (currentExerciseIndex <  exerciseList.size()-1) {
            currentExerciseIndex++;
            principalDisplayChildrenRemove(imageViewExercise);
            handleStart();
        } else {
            setProgramCompletionHandled(true);
            timeline.stop();
            currentExerciseNameLabel.setVisible(false);
            currentExerciseNameDescription.setVisible(false);
            Platform.runLater(this::showProgramCompletionAlert);
            principalDisplayChildrenRemove(imageViewExercise);
            musicControlsController.stopMusic();
            showMusicControls(false);
            currentExerciseIndex=0;
        }
    }

    /**
     * Handles the stopping of the sport session.
     * This method stops the timeline if it is running, hides various UI elements related to exercise display,
     * and displays an information alert indicating that the session has been stopped.
     */
    public void handleStop() {
        if (timeline != null) {
            timeline.stop();
        }
        timerLabel.setVisible(false);
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        setSetsVisible(false);
        setRepsVisible(false);
        setProgramCompletionHandled(true);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Session Stopped");
        alert.setHeaderText(null);
        alert.setContentText("You have stopped the sport session.");
        alert.showAndWait();
        musicControlsController.stopMusic();
        showMusicControls(false);
    }

    /**
     * Handles the transition to the next exercise in the program.
     * This method increments the current exercise index and checks if there are more exercises remaining.
     * If there are more exercises, it removes the image of the current exercise and starts the next one.
     * If there are no more exercises, it displays an alert indicating that the program has been completed
     * and hides relevant UI elements.
     */
    public void handleNextExercise() {
        currentExerciseIndex++;
        int exerciseListLength = programViewController.getLastProgramExerciseList().length;
        if (currentExerciseIndex < exerciseListLength) {
            principalDisplayChildrenRemove(imageViewExercise);
            handleStart();
        } else {
            setProgramCompletionHandled(true);
            showProgramCompletionAlert();
            exerciseFinishedButton.setVisible(false);
            currentExerciseNameLabel.setVisible(false);
            currentExerciseNameDescription.setVisible(false);
            setSetsVisible(false);
            setRepsVisible(false);
            principalDisplayChildrenRemove(imageViewExercise);
        }
    }

    /**
     * Displays an alert indicating that the program has been completed.
     * This method creates an alert with an information type, sets the title and content text,
     * and shows the alert with a wait for user input.
     */
    private void showProgramCompletionAlert() {
        setProgramCompletionHandled(true);
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Program finished");
        alert.setHeaderText(null);
        alert.setContentText("You have completed the program");
        alert.show();
    }

    /**
     * Handles the completion of the program.
     * This method stops the timeline, hides the pause timer, displays an alert indicating program completion,
     * hides UI elements related to the current exercise, and removes the exercise image from the display.
     */
    void handleProgramCompletion() {
        setProgramCompletionHandled(true);
        timeline.stop();
        timerPause.setVisible(false);
        Platform.runLater(this::showProgramCompletionAlert);
        exerciseFinishedButton.setVisible(false);
        currentExerciseNameLabel.setVisible(false);
        currentExerciseNameDescription.setVisible(false);
        setSetsVisible(false);
        setRepsVisible(false);
        principalDisplayChildrenRemove(imageViewExercise);
    }
    public void finishExercise() { sessionTimerView.pauseTimerBetweenExercisesWithoutTimer(); }

    /**
     * Resets the session view.
     */
    public void resetSession(){
        preTimer.setText("");
        timerLabel.setText("");
        setCurrentExerciseNameLabel("");
        setCurrentExerciseNameDescription("");
        sets.setText("");
        reps.setText("");
        timerPause.setText("");
    }
    /**
     * initialize the add ExerciseListComboBox from the database

    public void initializeComboBox() {
        musicControlsController.playlistChoice.getItems().clear();
        String[] playlistDB = listener.
        musicControlsController.playlistChoice.getItems().addAll(playlistDB);
    }
     */

    public interface SessionViewListener {
        Exercise getExerciseByName(String exerciseName);
        void updateStatistics(String name, int sets, int reps, int time);
    }
}