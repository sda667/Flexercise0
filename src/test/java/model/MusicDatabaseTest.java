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
import java.util.List;

/**
 * This class contains tests for the MusicDatabase class.
 * It tests the functionality of adding and deleting music from the database.
 */
class MusicDatabaseTest {

    private MusicDatabase musicDb;

    private Connection connection;

    private final String url = "jdbc:sqlite:src/main/resources/database.db";

    @BeforeEach
    void setUp() throws SQLException, DatabaseException {
        connection = DriverManager.getConnection(url);
        musicDb = new MusicDatabase();
        try (PreparedStatement stmt = connection.prepareStatement("DELETE FROM Music")) {
            stmt.executeUpdate();
        }
        musicDb.addMusic("TestSong", "TestArtist", new byte[]{1, 2, 3, 4, 5}, new byte[]{1, 2, 3, 4, 5});
        musicDb.addMusic("TestSong2", "TestArtist2", new byte[]{1, 2, 3, 4, 5}, new byte[]{1, 2, 3, 4, 5});
        musicDb.addMusic("TestSong3", "TestArtist3", new byte[]{1, 2, 3, 4, 5}, new byte[]{1, 2, 3, 4, 5});
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    @Test
    void testAddMusic() throws DatabaseException, SQLException {
        String name = " NewSong";
        String artist = "NewArtist";

        musicDb.addMusic(name, artist, new byte[]{1, 2, 3, 4, 5}, new byte[]{1, 2, 3, 4, 5});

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

    @Test
    void testDeleteMusic() throws DatabaseException, SQLException {
        String name = "TestSong";

        musicDb.deleteMusic(name);

        String sql = "SELECT name FROM Music WHERE name = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                assertFalse(rs.next(), "Music should not be found after deletion");
            }
        }
    }

    @Test
    void testGetMusicByName() throws DatabaseException, SQLException {
        String name = "TestSong";
        String artist = "TestArtist";

        Music musicObj = musicDb.getMusicByName(name);
        assertEquals(name, musicObj.getName());
        assertEquals(artist, musicObj.getArtist());
        // We assume there is image and music data, but it's hard to assert byte arrays directly here
    }

    @Test
    void testGetMusics() throws DatabaseException {
        List<Music> musics = musicDb.getMusics();
        assertEquals(3, musics.size());
        while (!musics.isEmpty()) {
            Music music = musics.remove(0);
            assertNotNull(music.getName());
            assertNotNull(music.getArtist());
            assertNotNull(music.getImage());
            assertNotNull(music.getMusic());
        }
    }

    @Test
    void testGetMusicNames() throws DatabaseException {
        String[] musicNames = musicDb.getMusicNames();
        String[] expectedNames = {"TestSong", "TestSong2", "TestSong3"};
        assertArrayEquals(expectedNames, musicNames);
    }
}
