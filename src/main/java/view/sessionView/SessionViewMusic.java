package view.sessionView;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.util.Optional;
import java.util.Random;

public class SessionViewMusic {
    @FXML
    void handleChangeMusic() {
        stopMusic();
        playRandomMusic();
    }
    @FXML
    boolean handlePlayPause() {
        if (isMusicPlaying) {
            mediaPlayer.pause();
            isMusicPlaying = false;
        } else {
            mediaPlayer.play();
            isMusicPlaying = true;
        }
        return isMusicPlaying;
    }

    void stopMusic() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
    }
    private MediaPlayer mediaPlayer;
    boolean isMusicPlaying = false;
    boolean showMusicConfirmationDialog() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Music Confirmation");
        alert.setHeaderText("Do you want to train with music?");

        ButtonType buttonTypeYes = new ButtonType("Yes", ButtonBar.ButtonData.YES);
        ButtonType buttonTypeNo = new ButtonType("No", ButtonBar.ButtonData.NO);

        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == buttonTypeYes) {
            // handle yes response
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
    private File getRandomMusicFile() {
        File musicFolder = new File("src/main/resources/Music");
        File[] musicFiles = musicFolder.listFiles((dir, name) -> name.endsWith(".mp3"));

        if (musicFiles != null && musicFiles.length > 0) {
            Random random = new Random();
            return musicFiles[random.nextInt(musicFiles.length)];
        }

        return null;
    }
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
