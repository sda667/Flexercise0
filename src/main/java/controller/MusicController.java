package controller;

import model.Music;
import model.Playlist;
import model.database.ExerciseDatabase;
import model.database.MusicDatabase;
import model.database.PlaylistDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.musicView.MusicViewController.MusicViewListener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;


public class MusicController implements MusicViewListener {
    private MusicDatabase musicDatabase = null;
    private PlaylistDatabase playlistDatabase = null;
    private Music lastMusicSelected;

    /**
     * Constructor to handle DatabaseException
     */
    public MusicController()  {
        try{
            musicDatabase = new MusicDatabase();
            playlistDatabase = new PlaylistDatabase();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
    }

    public void saveMusic(String musicName, String artistName, String imagePath, String musicPath){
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

        Music musicObject = new Music(musicName, artistName, image, music);

        try {

        musicDatabase.addMusic(musicObject.getName(), musicObject.getArtist(), musicObject.getImage(), musicObject.getMusic());
        } catch (DatabaseException e){
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the music in the database.", false);
        }
    }

    public void savePlaylist(String playlistName, String[] musicList) {
        try {
            playlistDatabase = new PlaylistDatabase();
            playlistDatabase.addPlaylist(playlistName,musicList);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the palylist to the database.", false);
        }
    }

    /**
     * Delete the music from the database
     * @param musicName The name of the exercise to delete
     */
    public void deleteMusicInDatabase(String musicName) {
        try {
            musicDatabase.deleteMusic(musicName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was a problem while trying to delete the music from the database.", false);
        }
    }

    /**
     * Retrieves an exercise from the database based on its name.
     * @param musicName The name of the music to retrieve.
     * @return The Music object representing the exercise with the specified name.
     */
    public Music getMusicByName(String musicName){
        try {
            return musicDatabase.getMusicByName(musicName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
            return null;
        }
    }

    /**
     * Setter for lastMusicSelected
     * @param lastMusicSelected Last music selected in the grid
     */
    public void setLastMusicSelected(Music lastMusicSelected) {
        this.lastMusicSelected = lastMusicSelected;
    }

    /**
     * Getter for lastMusicSelected
     * @return Last music selected in the grid
     */
    public Music getLastMusicSelected() {
        return lastMusicSelected;
    }

    /**
     * Get a list of the musics in the database
     * @return An array list of musics
     */
    public List<Music> getMusics() {
        try {
            return musicDatabase.getMusics();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
        return Collections.emptyList();
    }

    /**
     * Get all the musics present in the table
     * @return An array of strings representing every music
     */
    public String[] getMusicNames() {
        try {
            return musicDatabase.getMusicNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the list of the names of all saved exercises from the database.", true);
            return new String[0];
        }
    }

    /**
     * Get all the names of programs present in the table
     * @return An array of strings representing every program name
     */
    public String[] getAllPlayListNames() {
        try {
            return playlistDatabase.getAllPlayLiseNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the names of the playList saved in the database.", true);
            return new String[0];
        }
    }

    public Playlist getPlayListByName(String playListName) {
        try {
            return playlistDatabase.getPlaylistByName(playListName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the playlist from the database.", true);
            return null;
        }
    }
}