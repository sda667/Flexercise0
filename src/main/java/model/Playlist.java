package model;

public class Playlist {
    private String title;
    private String[] musics;

    /**
     * Playlist constructor
     * @param title title of program
     */
    public Playlist(String title) {
        this.title = title;
    }

    /**
     * Retrieves an array containing all the music names.
     * @return An array containing the names of all the music.
     */
    public String[] getMusics() {
        return this.musics;
    }

    /**
     * Sets the array of music names.
     * @param musics An array containing the names of music to be set.
     */
    public void setMusics(String[] musics) {
        this.musics = musics;
    }

    /**
     * Retrieves the title of the playlist.
     * @return The title of the playlist.
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the playlist.
     * @param title The new title to playlist.
     */
    public void setTitle(String title) {
        this.title = title;
    }
}
