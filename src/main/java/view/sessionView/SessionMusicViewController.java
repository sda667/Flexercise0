package view.sessionView;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import org.jetbrains.annotations.NotNull;
import view.musicView.MusicViewController;
import view.programView.ProgramViewController;

import java.io.File;
import java.util.Optional;
import java.util.Random;


/**
 * Class used to manage the view for the music elements during the session
 */
public class SessionMusicViewController {
    @FXML
    public Label volume;
    @FXML
    public Slider volumeSlider;
    @FXML
    public Button randomMusicButton;
    @FXML
    public Button playPauseButton;
    protected MusicViewController listener;

    MediaPlayer mediaPlayer;
    boolean isMusicPlaying = false;
    private final Random random = new Random();
    protected Parent programRoot;

    private SessionViewController sessionViewController;
    @FXML
    public Button previousMusicButton;
    @FXML
    public Button nextMusicButton;
    @FXML
    public Label selectPlaylist;
    @FXML
    public ComboBox<String> playlistChoice;
    @FXML
    public ProgressBar progressBar;

    private int currentMusic = 0;
    private String styleChangeMusic = "r";

    //Getters
    /**
     * Retrieves the play/pause button.
     * @return the play/pause button
     */
    public Button getChangeMusicButton() {return randomMusicButton;}

    public Button getPlayPauseButton() {return playPauseButton;}
    /**
     * Retrieves the volume label.
     * @return the volume label
     */
    public Button getPreviousMusicButton() {return previousMusicButton;}
    public Button getNextMusicButton() {return nextMusicButton;}
    public ProgressBar getProgressBar() {return progressBar;}
    public Label getSelectPlaylist() {return selectPlaylist;}
    public ComboBox getPlaylistChoice() {return playlistChoice;}
    public Label getVolume() {return volume;}
    /**
     * Retrieves the volume slider.
     * @return the volume slider
     */
    public Slider getVolumeSlider() {return volumeSlider;}

    // Setters
    public void setChangeMusicButtonVisible(boolean visible) {getChangeMusicButton().setVisible(visible);}

    public void setPlayPauseButtonVisible(boolean visible) {getPlayPauseButton().setVisible(visible);}
    public void setPreviousMusicButtonVisible(boolean visible) {getPreviousMusicButton().setVisible(visible);}
    public void setNextMusicButtonVisible(boolean visible) {getNextMusicButton().setVisible(visible);}
    public void setProgressBarVisible(boolean visible) {getProgressBar().setVisible(visible);}
    public void setSelectPlaylistVisible(boolean visible) {getSelectPlaylist().setVisible(visible);}
    public void setMusicChoiceVisible(boolean visible) {
        getPlaylistChoice().setVisible(visible);}

    public void setVolumeVisible(boolean visible) {getVolume().setVisible(visible);}

    public void setVolumeSliderVisible(boolean visible) {getVolumeSlider().setVisible(visible);}

    public void setVolumeLabel(String text){volume.setText(text);}

    public void setStyleChangeMusic(String text){styleChangeMusic = text;}



    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }

    public void setListener(MusicViewController.MusicViewListener listener) { this.listener = (MusicViewController) listener; }

    @FXML
    public void postInitialize() {
        initializeComboBox();
    }

    /**
     * Linked to the button to change the music
     */
    @FXML
    void handleChangeMusic() {
        stopMusic();
        playRandomMusic();
    }
    @FXML
    void handleChangeMusicNext() {
        stopMusic();
        playNextMusic();
    }
    @FXML
    void handleChangeMusicPrevious() {
        stopMusic();
        playPreviousMusic();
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
                File randomMusicFile = getMusicFile();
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
    private File getMusicFile() {
        String MUSIC_FOLDER_PATH = "src/main/resources/Music";
        File musicFolder = new File(MUSIC_FOLDER_PATH);
        File[] musicFiles = musicFolder.listFiles((dir, name) -> name.endsWith(".mp3"));

        if (this.styleChangeMusic.equals("r") && musicFiles != null && musicFiles.length > 0) {
            currentMusic = random.nextInt(musicFiles.length);
            return musicFiles[currentMusic];
        }
        else if (this.styleChangeMusic.equals("n") && musicFiles != null && musicFiles.length > 0){
            if(currentMusic + 1 < musicFiles.length){
                currentMusic++;
            }
            else {
                currentMusic = 0;
            }
            return musicFiles[currentMusic];
        }
        else if (this.styleChangeMusic.equals("p") && musicFiles != null && musicFiles.length > 0){
            if(currentMusic - 1 >= 0){
                currentMusic--;
            }
            else {
                currentMusic = musicFiles.length - 1;
            }
            return musicFiles[currentMusic];
        }
        return null;
    }

    /**
     * Play a random music from the list
     */
    private void playRandomMusic() {
        this.setStyleChangeMusic("r");
        File randomMusicFile = getMusicFile();
        if (randomMusicFile != null) {
            Media sound = new Media(randomMusicFile.toURI().toString());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.play();
            isMusicPlaying = true;
        }
    }

    private void playNextMusic() {
        this.setStyleChangeMusic("n");
        File nextMusicFile = getMusicFile();
        if (nextMusicFile != null) {
            Media sound = new Media(nextMusicFile.toURI().toString());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.play();
            isMusicPlaying = true;
        }
    }
    private void playPreviousMusic() {
        this.setStyleChangeMusic("p");
        File previousMusicFile = getMusicFile();
        if (previousMusicFile != null) {
            Media sound = new Media(previousMusicFile.toURI().toString());
            mediaPlayer = new MediaPlayer(sound);
            mediaPlayer.play();
            isMusicPlaying = true;
        }
    }

    /**
     * Set the parent of the program view
     * @param programRoot The parent of the program view
     */
    public void setParent(Parent programRoot) {
        this.programRoot = programRoot;
    }

    /**
     * initialize the add ExerciseListComboBox from the database
     */
    public void initializeComboBox() {
        playlistChoice.getItems().clear();
        String[] playListDB = listener.getPlayListsNames();
        playlistChoice.getItems().addAll(playListDB);
    }
    /**
     * Visually update which exercises have been selected for a program
    public void updateSelectedPlaylist() {
        playlistChoice.setOnAction(event -> {
            String selectedItem = playlistChoice.getSelectionModel().getSelectedItem();
            if (selectedItem != null && !selectedItem.equals("null")){
                playlistChoice.setText(playlistChoice.getText() + selectedItem + "\n");}
        });
    }
     */
}
