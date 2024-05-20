package view.sessionView;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.Optional;
import java.util.Random;


/**
 * Class used to manage the view for the music elements during the session
 */
public class SessionMusicView {
    // JAVAFX ELEMENTS
    @FXML
    public Label volume;
    @FXML
    public Slider volumeSlider;
    @FXML
    public Button changeMusicButton;
    @FXML
    public Button playPauseButton;

    MediaPlayer mediaPlayer;
    boolean isMusicPlaying = false;
    private final Random random = new Random();

    private SessionViewController sessionViewController;
    //Getters
    /**
     * Retrieves the change music button.
     * @return the change music button
     */
    public Button getChangeMusicButton() {return changeMusicButton;}
    /**
     * Retrieves the play/pause button.
     * @return the play/pause button
     */
    public Button getPlayPauseButton() {return playPauseButton;}
    /**
     * Retrieves the volume label.
     * @return the volume label
     */
    public Label getVolume() {return volume;}
    /**
     * Retrieves the volume slider.
     * @return the volume slider
     */
    public Slider getVolumeSlider() {return volumeSlider;}

    // Setters
    /**
     * Sets the visibility of the change music button.
     * @param visible a boolean indicating whether to show or hide the change music button
     */
    public void setChangeMusicButtonVisible(boolean visible) {getChangeMusicButton().setVisible(visible);}
    /**
     * Sets the visibility of the play/pause button.
     * @param visible a boolean indicating whether to show or hide the play/pause button
     */
    public void setPlayPauseButtonVisible(boolean visible) {getPlayPauseButton().setVisible(visible);}
    /**
     * Sets the visibility of the volume label.
     * @param visible a boolean indicating whether to show or hide the volume label
     */
    public void setVolumeVisible(boolean visible) {getVolume().setVisible(visible);}
    /**
     * Sets the visibility of the volume slider.
     * @param visible a boolean indicating whether to show or hide the volume slider
     */
    public void setVolumeSliderVisible(boolean visible) {getVolumeSlider().setVisible(visible);}
    /**
     * Sets the text of the volume label.
     * @param text the text to set in the volume label
     */
    public void setVolumeLabel(String text){volume.setText(text);}
    /**
     * Sets the SessionViewController instance.
     * @param sessionViewController the SessionViewController instance to set
     */
    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }
    /**
     * Linked to the button to change the music
     */
    @FXML
    void handleChangeMusic() {
        stopMusic();
        playRandomMusic();
    }
    /**
     * Handles the play/pause button for the music.
     */
    public void handlePlayPause() {
        boolean play = handlePlayPausee();
        if(play){
            playPauseButton.setText("Pause");
        }
        else{
            playPauseButton.setText("Play");
        }
    }

    /**
     * Linked to the button to pause the music
     * @return A boolean for the state of the music
     */
    @FXML
    boolean handlePlayPausee() {
        if (isMusicPlaying) {
            mediaPlayer.pause();
            isMusicPlaying = false;
        } else {
            mediaPlayer.play();
            isMusicPlaying = true;
        }
        return isMusicPlaying;
    }

    /**
     * Stop the music playing
     */
    void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
    }

    /**
     * Show a pop-up window to activate or not the music during the session
     * @return A boolean meaning if music is asked or not
     */
    boolean showMusicConfirmationDialog() {
        Alert alert = setUpAlertMusic();
        ButtonType buttonTypeYes = new ButtonType("Yes", ButtonBar.ButtonData.YES);
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.NO);
        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonTypeYes) {
            try {
                File randomMusicFile = getRandomMusicFile();
                if (randomMusicFile != null) {
                    Media sound = new Media(randomMusicFile.toURI().toString());
                    mediaPlayer = new MediaPlayer(sound);
                    mediaPlayer.play();
                    isMusicPlaying = true;
                    return true;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            alert.close();
        }
        return false;
    }

    /**
     * Sets up the confirmation alert for music.
     * @return the configured Alert object for music confirmation
     */
    private static @NotNull Alert setUpAlertMusic() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Music Confirmation");
        alert.setHeaderText("Do you want to train with music?");
        return alert;
    }

    /**
     * Choose a random music in the files
     * @return The new music file
     */
    private File getRandomMusicFile() {
        String MUSIC_FOLDER_PATH = "src/main/resources/Music";
        File musicFolder = new File(MUSIC_FOLDER_PATH);
        File[] musicFiles = musicFolder.listFiles((dir, name) -> name.endsWith(".mp3"));
        if (musicFiles != null && musicFiles.length > 0) {
            return musicFiles[random.nextInt(musicFiles.length)];
        }
        return null;
    }

    /**
     * Play a random music from the list
     */
    private void playRandomMusic() {
        File randomMusicFile = getRandomMusicFile();
        if (randomMusicFile != null) {
            Media sound = new Media(randomMusicFile.toURI().toString());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.play();
            isMusicPlaying = true;
        }
    }
}
