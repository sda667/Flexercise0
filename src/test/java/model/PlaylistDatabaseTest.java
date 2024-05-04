package model;

import controller.DatabaseException;
import model.database.PlaylistDatabase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * This class contains tests for the PlaylistDatabase class.
 * It tests the functionality of managing playlists in the database.
 */
class PlaylistDatabaseTest {
    private PlaylistDatabase playlistDb;
    private Connection connection;
    private final String url = "jdbc:sqlite:src/main/resources/database.db";

    @BeforeEach
    void setUp() throws SQLException, DatabaseException {
        connection = DriverManager.getConnection(url);
        playlistDb = new PlaylistDatabase();
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM Playlists")) {
            stmt.executeUpdate();
        }
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void testAddPlaylist() throws DatabaseException, SQLException {
        String playlistName = "WorkoutHits";
        String songNames = "Fair Trade, Thriller";

        playlistDb.addPlaylist(playlistName, songNames);

        String sql = "SELECT songNames FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertTrue(rs.next(), "Playlist should be found in the database");
                assertEquals(songNames, rs.getString("songNames"));
            }
        }
    }
    @Test
    void testUpdatePlaylist() throws DatabaseException, SQLException {
        String playlistName = "ChillVibes";
        String songNames = "Someone Like You, Hello";
        String updatedSongNames = "Someone Like You, Hello, Rolling in the Deep";

        playlistDb.addPlaylist(playlistName, songNames);
        playlistDb.updatePlaylist(playlistName, updatedSongNames);

        String sql = "SELECT songNames FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertTrue(rs.next(), "Updated playlist should be found in the database");
                assertEquals(updatedSongNames, rs.getString("songNames"));
            }
        }
    }
    @Test
    void testDeletePlaylist() throws DatabaseException, SQLException {
        String playlistName = "PartyHits";
        String songNames = "Uptown Funk, 24K Magic";

        playlistDb.addPlaylist(playlistName, songNames);
        playlistDb.deletePlaylist(playlistName);

        String sql = "SELECT playlistName FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertFalse(rs.next(), "Playlist should not be found after deletion");
            }
        }
    }

}
