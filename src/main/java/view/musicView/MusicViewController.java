package view.musicView;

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
    public static final String MUSIC_FOLDER_PATH = "src/main/resources/Music";
    // JAVAFX ELEMENTS
    @FXML
    public HBox musicMenu;
    @FXML
    public ComboBox playlistListComboBox;
    @FXML
    public TextField musicNameTextField;
    @FXML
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
    @FXML
    public TextField playlistNameTextField;
    @FXML
    public Label playlistDetailsLabel;
    @FXML
    public Button musicModifyButton;

    private String musicPath;
    protected Parent musicRoot;
    protected Playlist lastPlaylistSelected;

    protected MusicViewController.MusicViewListener listener;
    protected MusicViewGridManager musicViewGridManager =  new MusicViewGridManager();
    //Getters
    /**
     * Get the list of children nodes in the music grid.
     * @return a list of {@link Node} objects representing the children of the music grid
     */
    public List<Node> getGridChildren(){return musicGrid.getChildren();}
    /**
     * Get the names of all playlists.
     * @return an array of strings representing the names of all playlists
     */
    public String[] getPlayListsNames(){return listener.getAllPlayListNames();}
    /**
     * Get a playlist by its name.
     * @param name the name of the playlist to retrieve
     * @return the {@link Playlist} object that matches the given name
     */
    public Playlist getPlaylistByName(String name){return listener.getPlayListByName(name);}
    //Setters
    /**
     * Sets the parent node for the music view.
     * @param musicRoot the parent node to set
     */
    public void setParent(Parent musicRoot) { this.musicRoot = musicRoot; }
    /**
     * Sets the listener for music view
     * @param listener the {@link MusicViewListener} to set
     */
    public void setListener(MusicViewListener listener) { this.listener = listener; }
    /**
     * Clears all children from the music grid.
     */
    public void clearMusicGridChildren(){getGridChildren().clear();}
    /**
     * Adds a button to the music grid.
     * @param button the {@link Button} to add to the music grid
     */
    public void addMusicGridChildren(Button button){getGridChildren().add(button);}
    /**
     * Sets the text of the playlist details label.
     * @param text the text to set in the playlist details label
     */
    public void setPlaylistDetailsLabel(String text){playlistDetailsLabel.setText(text);}
    /**
     * Sets the last selected playlist.
     * @param playlist the {@link Playlist} to set as the last selected playlist
     */
    public void setLastPlaylistSelected(Playlist playlist){lastPlaylistSelected = playlist;}

    //Visibility Setters
    /**
     * Sets the visibility of the music modify button.
     * @param visible a boolean indicating whether to show or hide the music modify button
     */
    public void setMusicModifyButtonVisible(boolean visible){musicModifyButton.setVisible(visible);}
    /**
     * Sets the visibility of the music delete button.
     * @param visible a boolean indicating whether to show or hide the music delete button
     */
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
     * @throws IOException if an I/O error occurs during the file copying process.
     */
    public void saveSong() throws IOException {
        if (!isAnyMusicFieldEmpty()) {
            String playlistName = musicNameTextField.getText();
            String artistName = artistNameTextField.getText();
            listener.saveMusic(playlistName, artistName, musicPath);
            Path sourcePath = Paths.get(musicPath);
            File sourceFile = sourcePath.toFile();
            if (!sourceFile.exists()) {
                throw new IllegalArgumentException("Music file does not exist: " + musicPath);
            }
            Path destinationPath = Paths.get(MUSIC_FOLDER_PATH, sourceFile.getName());
            Files.copy(sourcePath, destinationPath);
            resetMusicField();
            initializePlaylistComboBox();
        }
    }
    /**
     * Resets the music input fields.
     */
    private void resetMusicField() {
        musicNameTextField.setText("");
        artistNameTextField.setText("");
        musicPathLabel.setText("");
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
            musicPathLabel.setText("Music added");
        }
    }

    /**
     * Updates the selected song information.
     */
    public void updateSelectedSong() {
        playlistListComboBox.setOnAction(event -> {
            String selectedItem = (String) playlistListComboBox.getSelectionModel().getSelectedItem();
            if (selectedItem != null && !selectedItem.equals("null")){
                playlistSongsSelected.setText(playlistSongsSelected.getText() + selectedItem + "\n");}
        });
    }
    /**
     * Initializes the playlist combo box with music names.
     */
    private void initializePlaylistComboBox() {
        playlistListComboBox.getItems().clear();
        String[] musicListDb = listener.getMusicNames();
        playlistListComboBox.getItems().addAll(musicListDb);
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
        this.details.setVisible(false);
    }

    /**
     * Interface necessary to interact with view controller
     * Implemented by {@link controller.MusicController}
     */
    public interface MusicViewListener {
        void saveMusic(String musicName, String artistName, String music );
        void savePlaylist(String playlistName, String[] musicList);
        Music getLastMusicSelected();
        String[] getMusicNames();
        String[] getAllPlayListNames();
        Playlist getPlayListByName(String playListName);
        void deletePlaylistInDatabase(String playlistName);
    }
}