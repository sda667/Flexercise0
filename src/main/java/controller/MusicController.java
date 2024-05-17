package controller;


import model.database.MusicDatabase;
import view.musicView.MusicViewController.MusicViewListener;


public class MusicController implements MusicViewListener {
    private MusicDatabase musicDatabase = null;

    @Override
    public void saveMusic(String musicName, String artistName, byte[] image, byte[] music) throws DatabaseException {
        musicDatabase.addMusic(musicName, artistName, image, music);
        }
        //TODO
    public void uploadMusic(){
    }
    public void deleteMusicInDatabase(){
    }
}
