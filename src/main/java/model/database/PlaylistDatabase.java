package model.database;

import controller.DatabaseException;
import model.ArrayUtil;
import model.Playlist;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * This class represents a database for storing playlist information.
 * It provides methods to manage playlists in the database.
 */
public class PlaylistDatabase {
    /**
     * The connection to the database.
     */
    private final Connection connection = DatabaseManager.getInstance().getConnection();

    private static final String PLAYLIST_NAME ="playlistName";

    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public PlaylistDatabase() throws DatabaseException {
        //Public default constructor
    }

    /**
     * Adds a new playlist to the database.
     *
     * @param playlistName the name of the playlist.
     * @param songNames a comma-separated list of song names.
     * @throws DatabaseException if a database access error occurs.
     */
    public void addPlaylist(String playlistName, String[] songNames) throws DatabaseException {
        String sql = "INSERT INTO Playlists (playlistName, songNames) VALUES (?, ?);";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            stmt.setString(2, util.arrayToString(songNames));
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding playlist: " + e.getMessage(), e);
        }
    }

    /**
     * Deletes a playlist from the database.
     *
     * @param playlistName the name of the playlist to delete.
     * @throws DatabaseException if a database access error occurs.
     */
    public void deletePlaylist(String playlistName) throws DatabaseException {
        String sql = "DELETE FROM Playlists WHERE playlistName = ?;";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting playlist: " + e.getMessage(), e);
        }
    }

    /**
     * Updates an existing playlist in the database. * * @param playlistName the name of the playlist to update.
     * @param newSongNames the new comma-separated list of song names.
     * @throws DatabaseException if a database access error occurs.
     */public void updatePlaylist(String playlistName, String[] newSongNames) throws DatabaseException {
        String sql = "UPDATE Playlists SET songNames = ? WHERE playlistName = ?;";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            stmt.setString(2, util.arrayToString(newSongNames));
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating playlist: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves a list of all playlists in the database.
     * @return a List of arrays where each array contains playlistName and songNames.
     * @throws DatabaseException if a database access error occurs.
     */
    public List<String[]> getAllPlaylists() throws DatabaseException {
        List<String[]> playlists = new ArrayList<>();
        String sql = "SELECT playlistName, songNames FROM Playlists;";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                playlists.add(new String[]{rs.getString(PLAYLIST_NAME), rs.getString("songNames")});
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving playlists: " + e.getMessage(), e);
        }
        return playlists;
    }

    /**
     * Get all the names of playlist present in the table
     * @return An array of strings representing every program name
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getAllPlayListNames() throws DatabaseException {
        String sqlQuery = "SELECT playlistName FROM Playlists;";
        List<String> playList = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                playList.add(resultSet.getString(PLAYLIST_NAME));
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return playList.toArray(new String[0]);
    }

    /**
     * Retrieves a program from the database based on its name.
     * @param playlistName The name of the program to retrieve.
     * @return The Playlist object representing the playlist with the specified name.
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Playlist getPlaylistByName(String playlistName) throws DatabaseException {
        String sqlQuery = "SELECT * FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, playlistName);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString(PLAYLIST_NAME);
                    String musicStr = rs.getString("songNames");
                    String[] musicArray = musicStr.split(","); // Split the string into an array
                    // Convert array to String[]
                    String[] musicList = musicArray.clone();
                    Playlist playlist = new Playlist(name);
                    playlist.setMusics(musicList);

                    return playlist;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting playlist by name: " + e.getMessage());
        }
        return null; // If no program found with the given name
    }


}
