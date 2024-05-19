package model;

public class Playlist {
    private String title;
    private String[] musicList;

    /**
     * Playlist constructor
     * @param title title of program
     */

    public Playlist(String title) {
        this.title = title;
    }

    public String[] getMusicList() {
        return this.musicList;
    }

    public void setMusicList(String[] musicList) {
        this.musicList = musicList;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
