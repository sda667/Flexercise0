package model.database;

import controller.DatabaseException;
import model.Exercise;
import model.ExerciseDetails;
import model.Music;
//import model.MusicDetails;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * This class represents a database for storing music information.
 * It provides methods to add and delete music from the database.
 */
public class MusicDatabase {
    /**
     * The connection to the database.
     */
    private final Connection connection = DatabaseManager.getInstance().getConnection();
    /**
     * Constructs a new MusicDatabase.
     *
     * @throws DatabaseException if a database access error occurs.
     */
    public MusicDatabase() throws DatabaseException {
    }
    /**
     * Adds a new music to the database.
     *
     * @param name the name of the music.
     * @param artist the artist of the music.
     * @param image the image of the music.
     * @param music the music file.
     * @throws DatabaseException if a database access error occurs.
     */
    public void addMusic(String name, String artist, byte[] image, byte[] music) throws DatabaseException {
        String sql = "INSERT INTO Music (name, artist, image, music) VALUES (?, ?, ?, ?);";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, artist);
            stmt.setBytes(3, image);
            stmt.setBytes(4, music);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding music: " + e.getMessage(), e);
        }
    }
    /**
     * Deletes a music from the database.
     *
     * @param name the name of the music to delete.
     * @throws DatabaseException if a database access error occurs.
     */
    public void deleteMusic(String name) throws DatabaseException {
        String sql = "DELETE FROM Music WHERE name = ?;";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting music: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves an music from the database based on its name.
     * @param musicName The name of the music to retrieve.
     * @return The Music object representing the music with the specified name.
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Music getMusicByName(String musicName) throws DatabaseException {
        String sqlQuery = "SELECT * FROM Music WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, musicName);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String name = resultSet.getString("name");
                    String artist = resultSet.getString("artist");
                    //MusicDetails musicDetails = new MusicDetails(hasTimer,time,sets,reps); //TODO
                    byte[] image = resultSet.getBytes("image");
                    byte[] music = resultSet.getBytes("music");

                    return new Music(name, artist,image, music);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting music by name: " + e.getMessage());
        }
        return null;
    }

    /**
     * Get a list of the musics in the database
     * @return An array list of musics
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public List<Music> getMusics() throws DatabaseException {
        List<Music> musics = new ArrayList<>();
        String sqlQuery = "SELECT name, artist, image, music FROM Music";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String musicName = resultSet.getString("name");
                String artistName = resultSet.getString("artist");
                byte[] image = resultSet.getBytes("image");
                byte[] musicFile = resultSet.getBytes("music");

                Music music = new Music(musicName, artistName, image, musicFile);
                musics.add(music);
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return musics;
    }

    /**
     * Get all the musics present in the table
     * @return An array of strings representing every music
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getMusicNames() throws DatabaseException {
        String sqlQuery = "SELECT name FROM Music";
        List<String> musicList = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                musicList.add(resultSet.getString("name"));
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return musicList.toArray(new String[0]);
    }
}
