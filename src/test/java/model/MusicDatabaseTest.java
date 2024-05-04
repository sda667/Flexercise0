package model;

import controller.DatabaseException;
import model.database.MusicDatabase;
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
 * This class contains tests for the MusicDatabase class.
 * It tests the functionality of adding and deleting music from the database.
 */
class MusicDatabaseTest {
    /**
     * The MusicDatabase instance to be tested.
     */
    private MusicDatabase musicDb;
    /**
     * The connection to the database.
     */
    private Connection connection;
    /**
     * The URL of the database.
     */
    private final String url = "jdbc:sqlite:src/main/resources/database.db";
    /**
     * Sets up the test environment before each test.
     * It establishes a connection to the database and creates a new MusicDatabase instance.
     *
     * @throws SQLException if a database access error occurs.
     * @throws DatabaseException if a database access error occurs.
     */
    @BeforeEach
    void setUp() throws SQLException, DatabaseException {
        connection = DriverManager.getConnection(url);
        musicDb = new MusicDatabase();
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM Music")) {
            stmt.executeUpdate();
        }
    }
    /**
     * Cleans up the test environment after each test.
     * It closes the connection to the database.
     *
     * @throws SQLException if a database access error occurs.
     */
    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }
    /**
     * Tests the addMusic method of the MusicDatabase class.
     * It adds a music to the database and then checks if the music is correctly added.
     *
     * @throws DatabaseException if a database access error occurs.
     * @throws SQLException if a database access error occurs.
     */
    @Test
    void testAddMusic() throws DatabaseException, SQLException {
        String name = "TestSong";
        String artist = "TestArtist";
        byte[] image = {1, 2, 3, 4, 5}; // Example image data
        byte[] music = {1, 2, 3, 4, 5}; // Example music data

        musicDb.addMusic(name, artist, image, music);

        String sql = "SELECT name, artist FROM Music WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                assertTrue(rs.next(), "Music should be found in the database");
                assertEquals(name, rs.getString("name"));
                assertEquals(artist, rs.getString("artist"));
                // We assume there is image and music data, but it's hard to assert byte arrays directly here
            }
        }
    }
    /**
     * Tests the deleteMusic method of the MusicDatabase class.
     * It adds a music to the database, deletes it, and then checks if the music is correctly deleted.
     *
     * @throws DatabaseException if a database access error occurs.
     * @throws SQLException if a database access error occurs.
     */
    @Test
    void testDeleteMusic() throws DatabaseException, SQLException {
        String name = "DeleteSong";
        String artist = "DeleteArtist";
        byte[] image = {6, 7, 8, 9, 0};
        byte[] music = {6, 7, 8, 9, 0};

        musicDb.addMusic(name, artist, image, music);
        musicDb.deleteMusic(name);

        String sql = "SELECT name FROM Music WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                assertFalse(rs.next(), "Music should not be found after deletion");
            }
        }
    }
}
