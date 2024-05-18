package model;

/**
 * Class used to represent a music and all information related to it.
 * A music has a name, an artist name, an image and a song
 */
public class Music {
    private String name;
    private String artist;
    private final byte[] image;
    private final byte[] music;

    /**
     * Music constructor
     * @param name name of exercise
     * @param artist description of exercise
     */
    public Music(String name, String artist, byte[] image, byte[] music){
        this.name = name;
        this.artist = artist;
        this.image = image;
        this.music = music;
    }


    /**
     * Setter for name variable
     * @param name name of exercise
     */
    public void setName(String name) {
        this.name = name;
    }


    /**
     * Getter for name variable
     * @return name of music
     */
    public String getName() {
        return name;
    }


    /**
     * Setter for description variable
     * @param artist artist name
     */
    public void setArtist(String artist) {
        this.artist = artist;
    }


    /**
     * Getter for artist variable
     * @return artist of music
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Getter for image variable
     * @return the image for the exercise
     */
    public byte[] getImage() {
        return image;
    }

    /**
     * Getter for music variable
     * @return the music for the music
     */
    public byte[] getMusic() {
        return music;
    }
}