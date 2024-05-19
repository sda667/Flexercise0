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
import java.util.List;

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
        playlistDb.addPlaylist("Morning Vibes", new String[]{"Sunrise, Morning Coffee"});
        playlistDb.addPlaylist("Workout Hits", new String[]{"Eye of the Tiger, Pump It"});
        playlistDb.addPlaylist("Evening Chills", new String[]{"Moonlight Sonata, Clair de Lune"});
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void testAddPlaylist() throws DatabaseException, SQLException {
        String playlistName = "WorkoutHits";
        String[] songNames = new String[]{"Fair Trade", "Thriller"};

        playlistDb.addPlaylist(playlistName, songNames);

        String sql = "SELECT songNames FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertTrue(rs.next(), "Playlist should be found in the database");

                String storedSongNames = rs.getString("songNames");
                String[] storedSongNamesArray = storedSongNames.split(",\\s*");

                assertArrayEquals(songNames, storedSongNamesArray, "Song names should match");
            }
        }
    }

    @Test
    void testUpdatePlaylist() throws DatabaseException, SQLException {
        String playlistName = "ChillVibes";
        String[] songNames = new String[]{"Someone Like You","Hello"};
        String[] updatedSongNames = new String[]{"Someone Like You", "Hello"};

        playlistDb.addPlaylist(playlistName, songNames);
        playlistDb.updatePlaylist(playlistName, updatedSongNames);

        String sql = "SELECT songNames FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertTrue(rs.next(), "Updated playlist should be found in the database");

                String storedSongNames = rs.getString("songNames");
                String[] storedSongNamesArray = storedSongNames.split(",\\s*");

                assertArrayEquals(updatedSongNames, storedSongNamesArray, "Updated song names should match");
            }
        }
    }

    @Test
    void testDeletePlaylist() throws DatabaseException, SQLException {
        String playlistName = "Workout Hits";
        playlistDb.deletePlaylist(playlistName);

        String sql = "SELECT playlistName FROM Playlists WHERE playlistName = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playlistName);
            try (ResultSet rs = stmt.executeQuery()) {
                assertFalse(rs.next(), "Playlist should not be found after deletion");
            }
        }
    }
    @Test
    void testGetAllPlaylistsAfterDeletion() throws DatabaseException, SQLException {
        playlistDb.deletePlaylist("Workout Hits");
        List<String[]> result = playlistDb.getAllPlaylists();
        assertEquals(2, result.size(), "Should return two playlists after one deletion");
        assertTrue(result.stream().anyMatch(item -> item[0].equals("Morning Vibes")),
                "Morning Vibes playlist should still be present");
        assertTrue(result.stream().anyMatch(item -> item[0].equals("Evening Chills")),
                "Evening Chills playlist should still be present");
        assertFalse(result.stream().anyMatch(item -> item[0].equals("Workout Hits")),
                "Workout Hits playlist should not be found after deletion");
    }

    @Test
    void testGetAllPlaylistsNames() throws DatabaseException {
        List<String> result = List.of(playlistDb.getAllPlayListNames());
        assertEquals(3, result.size(), "Should return three playlist names");
        assertTrue(result.contains("Morning Vibes"), "Morning Vibes playlist should be present");
        assertTrue(result.contains("Workout Hits"), "Workout Hits playlist should be present");
        assertTrue(result.contains("Evening Chills"), "Evening Chills playlist should be present");
    }

    @Test
    void testGetPlaylistByName() throws DatabaseException {
        String playlistName = "Workout Hits";
        Playlist result = playlistDb.getPlaylistByName(playlistName);
        assertEquals(playlistName, result.getTitle(), "Playlist title should match");
    }
}
