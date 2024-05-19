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

    public String[] getMusics() {
        return this.musics;
    }

    public void setMusics(String[] musics) {
        this.musics = musics;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
