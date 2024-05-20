package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MusicTest {

        @Test
        void testSetName() {
            Music music = new Music("TestMusic", "TestArtist", "music".getBytes());
            music.setName("NewName");
            assertEquals("NewName", music.getName());
        }

        @Test
        void testGetName() {
            Music music = new Music("TestMusic", "TestArtist", "music".getBytes());
            assertEquals("TestMusic", music.getName());
        }

        @Test
        void testSetArtist() {
            Music music = new Music("TestMusic", "TestArtist", "music".getBytes());
            music.setArtist("NewArtist");
            assertEquals("NewArtist", music.getArtist());
        }

        @Test
        void testGetArtist() {
            Music music = new Music("TestMusic", "TestArtist", "music".getBytes());
            assertEquals("TestArtist", music.getArtist());
        }

        @Test
        void testGetMusic() {
            Music music = new Music("TestMusic", "TestArtist", "music".getBytes());
            assertArrayEquals("music".getBytes(), music.getSong());
        }

}