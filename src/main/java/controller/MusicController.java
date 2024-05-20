package controller;

import model.Music;
import model.Playlist;
import model.database.MusicDatabase;
import model.database.PlaylistDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.musicView.MusicViewController.MusicViewListener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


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

    /**
     * Saves music data to the database.
     * @param musicName The name of the music.
     * @param artistName The name of the artist.
     * @param musicPath The path to the music file.
     */
    public void saveMusic(String musicName, String artistName, String musicPath){
        byte[] music = null;
        try {
            music = Files.readAllBytes(Path.of(musicPath));
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Couldn't load music file path.", false);
        }
        Music musicObject = new Music(musicName, artistName, music);
        try {
        musicDatabase.addMusic(musicObject.getName(), musicObject.getArtist(), musicObject.getSong());
        } catch (DatabaseException e){
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the music in the database.", false);
        }
    }

    /**
     * Saves a playlist with the given name and list of music to the database.
     * @param playlistName The name of the playlist to save.
     * @param musicList An array of music names to include in the playlist.
     */
    public void savePlaylist(String playlistName, String[] musicList) {
        try {
            playlistDatabase = new PlaylistDatabase();
            playlistDatabase.addPlaylist(playlistName,musicList);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the palylist to the database.", false);
        }
    }

    /**
     * Getter for lastMusicSelected
     * @return Last music selected in the grid
     */
    public Music getLastMusicSelected() {
        return lastMusicSelected;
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
            return playlistDatabase.getAllPlayListNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the names of the playList saved in the database.", true);
            return new String[0];
        }
    }

    /**
     * Retrieves a playlist from the database by its name.
     * @param playlistName The name of the playlist to retrieve.
     * @return The playlist with the specified name, or {@code null} if an error occurs or the playlist does not exist.
     */
    public Playlist getPlayListByName(String playlistName) {
        try {
            return playlistDatabase.getPlaylistByName(playlistName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the playlist from the database.", true);
            return null;
        }
    }

    /**
     * Delete the program from the database
     * @param playlistName The name of the program to delete
     */
    public void deletePlaylistInDatabase(String playlistName) {
        try {
            playlistDatabase.deletePlaylist(playlistName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to delete the playlist from the database.", false);
        }
    }
}