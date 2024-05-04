package model.database;

import controller.DatabaseException;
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

    /**
     * Constructs a new PlaylistDatabase.
     *
     * @throws DatabaseException if a database access error occurs.
     */
    public PlaylistDatabase() throws DatabaseException {
    }

    /**
     * Adds a new playlist to the database.
     *
     * @param playlistName the name of the playlist.
     * @param songNames a comma-separated list of song names.
     * @throws DatabaseException if a database access error occurs.
     */
    public void addPlaylist(String playlistName, String songNames) throws DatabaseException {
        String sql = "INSERT INTO Playlists (playlistName, songNames) VALUES (?, ?);";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            stmt.setString(2, songNames);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding playlist: " + e.getMessage(), e);
        }
    }

}
