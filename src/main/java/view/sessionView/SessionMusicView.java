package view.sessionView;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.util.Optional;
import java.util.Random;


/**
 * Class used to manage the view for the music elements during the session
 */
public class SessionMusicView {
    @FXML
    public Label volume;
    @FXML
    public Slider volumeSlider;
    @FXML
    public Button randomMusicButton;
    @FXML
    public Button playPauseButton;
    @FXML
    public Button previousMusicButton;
    @FXML
    public Button nextMusicButton;
    @FXML
    public ComboBox musicChoice;
    @FXML
    public ProgressBar progressBar;

    //Getters
    public Button getChangeMusicButton() {return randomMusicButton;}

    public Button getPlayPauseButton() {return playPauseButton;}
    public Button getPreviousMusicButton() {return previousMusicButton;}
    public Button getNextMusicButton() {return nextMusicButton;}
    public ProgressBar getProgressBar() {return progressBar;}
    public ComboBox getMusicChoice() {return musicChoice;}

    public Label getVolume() {return volume;}

    public Slider getVolumeSlider() {return volumeSlider;}

    // Setters
    public void setChangeMusicButtonVisible(boolean visible) {getChangeMusicButton().setVisible(visible);}

    public void setPlayPauseButtonVisible(boolean visible) {getPlayPauseButton().setVisible(visible);}
    public void setPreviousMusicButtonVisible(boolean visible) {getPreviousMusicButton().setVisible(visible);}
    public void setNextMusicButtonVisible(boolean visible) {getNextMusicButton().setVisible(visible);}
    public void setProgressBarVisible(boolean visible) {getProgressBar().setVisible(visible);}
    public void setMusicChoiceVisible(boolean visible) {getMusicChoice().setVisible(visible);}

    public void setVolumeVisible(boolean visible) {getVolume().setVisible(visible);}

    public void setVolumeSliderVisible(boolean visible) {getVolumeSlider().setVisible(visible);}

    public void setVolumeLabel(String text){volume.setText(text);}


    private SessionViewController sessionViewController;

    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }

    MediaPlayer mediaPlayer;
    boolean isMusicPlaying = false;
    private final Random random = new Random();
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
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Music Confirmation");
        alert.setHeaderText("Do you want to train with music?");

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
