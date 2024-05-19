package model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlaylistTest {

        private Playlist playlist;

        @BeforeEach
        void setUp() {
            playlist = new Playlist("Morning Vibes");
        }

        @AfterEach
        void tearDown() {
            playlist = null;
        }

        @Test
        void getMusicList() {
            String[] musicsList = new String[]{"Sunrise", "Morning Coffee"};
            playlist.setMusics(musicsList);
            assertArrayEquals(musicsList, playlist.getMusics());
        }

        @Test
        void getTitle() {
            assertEquals("Morning Vibes", playlist.getTitle());
        }

        @Test
        void setTitle() {
            playlist.setTitle("Evening Chills");
            assertEquals("Evening Chills", playlist.getTitle());
        }

}