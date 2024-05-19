package view.musicView;

import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Music;
import model.Playlist;
import view.ViewUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class MusicViewController {
    public HBox musicMenu;
    public ComboBox playlistListComboBox;
    public TextField musicNameTextField;
    public TextField artistNameTextField;
    @FXML
    public Button musicDeleteButton;
    @FXML
    public GridPane musicGrid;
    @FXML
    public HBox details;
    @FXML
    public Label playlistSongsSelected;
    @FXML
    public Label musicPathLabel;
    public TextField playlistNameTextField;
    public Label playlistDetailsLabel;
    public Button musicModifyButton;
    private String imagePath;
    private String musicPath;
    @FXML
    public Label imagePathLabel;
    protected Parent musicRoot;
    public Playlist lastPlaylistSelected;

    protected MusicViewController.MusicViewListener listener;
    protected MusicViewGridManager musicViewGridManager =  new MusicViewGridManager();
    //Getters
    public List<Node> getGridChildren(){return musicGrid.getChildren();}
    public String[] getPlayListsNames(){return listener.getAllPlayListNames();}
    public Playlist getPlaylistByName(String name){return listener.getPlayListByName(name);}
    //Setters
    public void setParent(Parent musicRoot) { this.musicRoot = musicRoot; }
    public void setListener(MusicViewListener listener) { this.listener = listener; }
    public void clearMusicGridChildren(){getGridChildren().clear();}
    public void addMusicGridChildren(Button button){getGridChildren().add(button);}
    public void setPlaylistDetailsLabel(String text){playlistDetailsLabel.setText(text);}
    public void setLastPlaylistSelected(Playlist playlist){lastPlaylistSelected = playlist;}

    //Visibility Setters
    public void setMusicModifyButtonVisible(boolean visible){musicModifyButton.setVisible(visible);}
    public void setMusicDeleteButtonVisible(boolean visible){musicDeleteButton.setVisible(visible);}

    /**
     * Change view to session menu
     */
    public void showMusicMenu() {
        musicRoot.toFront();
        musicMenuVisibility(true);
    }

    /**
     * Sets the visibility of the music menu.
     * @param show {@code true} to make the music menu visible, {@code false} to hide it.
     */
    public void musicMenuVisibility(boolean show){musicMenu.setVisible(show);}

    /**
     * This method is called to perform post-initialization tasks for the music view grid.
     * It initializes the playlist from the database and sets up the playlist combo box.
     */
    public void postInitialize() {
        MusicViewGridManager.setController(this);
        musicViewGridManager.initializePlaylistFromDatabase();
        initializePlaylistComboBox();
    }

    /**
     * Saves the current song to the database and copies the music file to the specified music folder.
     * @throws DatabaseException if there is an error saving the music information to the database.
     * @throws IOException if an I/O error occurs during the file copying process.
     * @throws IllegalArgumentException if the music file does not exist at the specified path.
     */
    public void saveSong() throws DatabaseException, IOException {
        if (!isAnyMusicFieldEmpty()) {
            String playlistName = musicNameTextField.getText();
            String artistName = artistNameTextField.getText();
            listener.saveMusic(playlistName, artistName, imagePath, musicPath);
            String MUSIC_FOLDER_PATH = "src/main/resources/Music";
            Path sourcePath = Paths.get(musicPath);
            File sourceFile = sourcePath.toFile();
            if (!sourceFile.exists()) {
                throw new IllegalArgumentException("Music file does not exist: " + musicPath);
            }

            Path destinationPath = Paths.get(MUSIC_FOLDER_PATH, sourceFile.getName());
            Files.copy(sourcePath, destinationPath);

            musicNameTextField.setText("");
            artistNameTextField.setText("");
            imagePathLabel.setText("");
            musicPathLabel.setText("");
        }
    }

    /**
     * Opens a file chooser dialog for the user to select a music file and updates the music path label.
     */
    public void loadMusicPath() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Music File");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Music Files", "*.mp3")
        );
        File chosenFile = fileChooser.showOpenDialog(new Stage());
        if (chosenFile != null) {
            musicPath = chosenFile.getAbsolutePath();
            musicPathLabel.setText(musicPath);
        }
    }
    public void updateSelectedSong() {
        playlistListComboBox.setOnAction(event -> {
            String selectedItem = (String) playlistListComboBox.getSelectionModel().getSelectedItem();
            if (selectedItem != null && !selectedItem.equals("null")){
                playlistSongsSelected.setText(playlistSongsSelected.getText() + selectedItem + "\n");}
        });
    }

    private void initializePlaylistComboBox() {
        playlistListComboBox.getItems().clear();
        String[] musicListDb = listener.getMusicNames();
        playlistListComboBox.getItems().addAll(musicListDb);
    }

    /**
     * Delete the selected music and reload display
     */
    public void deleteMusic() {
        Music lastMusicSelected = listener.getLastMusicSelected();
        listener.deleteMusicInDatabase(lastMusicSelected.getName());
        //this.exerciseResetDefaultMenu(); //TODO
    }

    /**
     * Checks if all fields for new music creation are filled
     * If not all fields are filled then a colored border is displayed to show which ones are necessary
     * @return true if all fields are filled
     */
    public boolean isAnyMusicFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(musicNameTextField);
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(artistNameTextField);
        return isAnyFieldEmpty;
    }

    /**
     * Checks if any of the playlist fields are empty.
     * @return {@code true} if any of the playlist fields are empty, {@code false} otherwise.
     */
    public boolean isAnyPlaylistFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= ViewUtils.isFieldEmpty(playlistNameTextField);
        isAnyFieldEmpty |= ViewUtils.isLabelEmpty(playlistSongsSelected, playlistListComboBox);
        return isAnyFieldEmpty;
    }


    /**
     * Opens a new file browser window to select an image.
     * This image is used for the music icon. If no image is selected then a default one is used.
     */
    public void loadImagePath() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose music image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg")
        );
        File chosenFile = fileChooser.showOpenDialog(new Stage());
        if (chosenFile == null){
            imagePath = "src/main/resources/images/default.png";
        } else {
            imagePath = chosenFile.getAbsolutePath();
        }
        imagePathLabel.setText(imagePath);
    }

    /**
     * Modify an already existing music by prefilling the exercise creation fields with the information of
     * the last selected music. The music will be modified when saving it again with the same name.
     */
    public void modifyMusic() {
        Music lastMusicSelected = listener.getLastMusicSelected();
        musicNameTextField.setText(lastMusicSelected.getName());
        artistNameTextField.setText(lastMusicSelected.getArtist());
    }

    /**
     * Saves the current playlist if none of the playlist fields are empty.
     */
    public void savePlaylist() {
        if (!isAnyPlaylistFieldEmpty()){
            String playlistName = playlistNameTextField.getText();
            listener.savePlaylist(playlistName,playlistSongsSelected.getText().split("\n"));
            this.playlistResetDefaultMenu();
        }
    }

    /**
     * Resets the playlist text fields to its default menu state.
     */
    public void playlistResetDefaultMenu(){
        playlistNameTextField.setText("");
        this.initializePlaylistComboBox();
        playlistSongsSelected.setText("");
        musicViewGridManager.updatePlaylistGrid();
        musicModifyButton.setVisible(false);
    }

    /**
     * Delete the selected playlist and reload display
     */
    public void deletePlaylist() {
        listener.deletePlaylistInDatabase(lastPlaylistSelected.getTitle());
        this.playlistResetDefaultMenu();
    }

    public interface MusicViewListener {
        void saveMusic(String musicName, String artistName, String image, String music );
        void savePlaylist(String playlistName, String[] musicList);
        void deleteMusicInDatabase(String musicName);
        Music getLastMusicSelected();
        Music getMusicByName(String musicName);
        void setLastMusicSelected(Music lastMusicSelected);
        String[] getMusicNames();
        String[] getAllPlayListNames();
        Playlist getPlayListByName(String playListName);
        void deletePlaylistInDatabase(String playlistName);
    }
}
