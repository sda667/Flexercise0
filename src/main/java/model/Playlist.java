package model;

public class Playlist {
    private String title;
    private String[] musicList;

    /**
     * Playlist constructor
     * @param title title of program
     * @param  musicList of program
     */

    public Playlist(String title, String[] musicList) {
        this.title = title;
        this.musicList = musicList;
    }

    public String[] getMusicList() {
        return musicList;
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
