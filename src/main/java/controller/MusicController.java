package controller;


import model.database.ExerciseDatabase;
import model.database.MusicDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.musicView.MusicViewController.MusicViewListener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class MusicController implements MusicViewListener {
    private MusicDatabase musicDatabase = null;

    public void saveMusic(String musicName, String artistName, String imagePath, String musicPath) throws DatabaseException {
        // Read image and music bytes
        byte[] image = null;
        byte[] music = null;
        try {
            image = Files.readAllBytes(Path.of(imagePath));
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Couldn't load exercise image path.", false);
        }
        try {
            music = Files.readAllBytes(Path.of(musicPath));
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Couldn't load music file path.", false);
        }

        musicDatabase.addMusic(musicName, artistName, image, music);
        }


    public void uploadMusic(){
    }
    public void deleteMusicInDatabase(){
    }
}
