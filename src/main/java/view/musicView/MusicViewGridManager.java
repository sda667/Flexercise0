package view.musicView;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Music;
import model.Playlist;
import org.jetbrains.annotations.NotNull;
import view.musicView.MusicViewController.MusicViewListener;

import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.Objects;

/**
 * Class used to manage the grid of musics in the music view
 */
public class MusicViewGridManager {
    MusicViewGridManager(){
        //Non public constructor
    }
    // STATIC VARIABLES TO KEEP TRACK OF THE CURRENT COLUMN AND ROW INDICES
    protected static int musicCurrentColumnIndex = 0;
    protected static int musicCurrentRowIndex = 0;
    protected static MusicViewListener listener;
    protected static final int MAX_INDEX = 4;
    private static MusicViewController musicViewController;

    /**
     * Set the listener for the music view controller
     * @param listener MusicViewListener
     */
    public static void  setListener(MusicViewListener listener) { MusicViewGridManager.listener = listener; }

    /**
     * Set the controller for the music view grid manager
     * @param controller MusicViewController
     */
    public static void setController(MusicViewController controller) { MusicViewGridManager.musicViewController = controller; }

    /**
     * Create a button for a music
     * @param musicName Name of the music
     * @param musicDetailsLabel Label
     * @param musicModifyButton Button
     * @return Button
     */
    @NotNull
    private static Button createMusicButton(String musicName, Label musicDetailsLabel, Button musicModifyButton, @NotNull Button musicDeleteButton) {
        Music selectedMusic = listener.getMusicByName(musicName);
        Button newMusicButton = setupButton(selectedMusic.getName(), selectedMusic.getImage());
        setButtonAction(newMusicButton, selectedMusic, musicDetailsLabel, musicModifyButton, musicDeleteButton);
        newMusicButton.getStyleClass().add("colored-button");
        return newMusicButton;
    }

    /**
     * Set up a button with the music image and name
     * @param musicName Name of the music
     * @param imageData Image data of the music
     * @return Button with the music image and name
     */
    @NotNull
    private static Button setupButton(String musicName, byte[] imageData) {
        Label titre = new Label(musicName);
        titre.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold");
        Button newMusicButton = new Button();
        newMusicButton.setPrefSize(100, 100);
        newMusicButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        newMusicButton.setOnMouseEntered(e -> {
            newMusicButton.setStyle("-fx-background-color: #504099");
        });
        newMusicButton.setOnMouseExited(e -> {
            newMusicButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        });
        ImageView imageView = createImageView(imageData);
        VBox vbox = new VBox(10);
        vbox.getChildren().addAll(imageView, titre);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(0);
        newMusicButton.setGraphic(vbox);
        return newMusicButton;
    }

    /**
     * Create an ImageView from image data
     * @param imageData Image data to create the ImageView
     * @return ImageView created from the image data
     */
    @NotNull
    private static ImageView createImageView(byte[] imageData) {
        Image image = new Image(new ByteArrayInputStream(imageData));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(70);
        imageView.setFitHeight(70);
        return imageView;
    }

    /**
     * Set the action of a button to show the details of an music
     * @param button Button to set the action on
     * @param selectedMusic Music to show the details of
     * @param musicDetailsLabel Label to display the details of the music
     * @param musicModifyButton Button to modify the music
     */
    private static void setButtonAction(@NotNull Button button, Music selectedMusic, Label musicDetailsLabel, Button musicModifyButton, @NotNull Button musicDeleteButton) {
        button.setOnAction(e -> showMusicDetails(selectedMusic, musicDetailsLabel, musicModifyButton, musicDeleteButton));
    }

    /**
     * Show details of a music on the app
     * @param selectedMusic Music with the details to be shown
     */
    public static void showMusicDetails(@NotNull Music selectedMusic, @NotNull Label musicDetailsLabel, @NotNull Button musicModifyButton, @NotNull Button musicDeleteButton) {
        setMusicDetails(selectedMusic, musicDetailsLabel);

        musicModifyButton.setVisible(true);
        musicDeleteButton.setVisible(true);
        listener.setLastMusicSelected(selectedMusic);
    }

    /**
     * Set the details of an music with a timer
     * @param selectedMusic Music with the details to be shown
     * @param musicDetailsLabel Label to display the details of the music
     */
    private static void setMusicDetails(@NotNull Music selectedMusic, @NotNull Label musicDetailsLabel) {
        musicDetailsLabel.setText("Name : " + selectedMusic.getName() + "\n" +
                "Description : " + selectedMusic.getArtist() + "\n" );
    }

    /**
     * Add a music to the grid in the music menu
     * @param newMusic Music being added
     */
    protected static synchronized void addMusicToGrid(@NotNull Music newMusic, Label musicDetailsLabel, Button musicModifyButton, @NotNull Button musicDeleteButton, GridPane musicGrid) {
        if (!Objects.equals(newMusic.getName(), "FirstTest")) {
            Button newMusicButton = createMusicButton(newMusic.getName(), musicDetailsLabel, musicModifyButton, musicDeleteButton);

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newMusicButton, musicCurrentColumnIndex);
            GridPane.setRowIndex(newMusicButton, musicCurrentRowIndex);
            musicGrid.getChildren().add(newMusicButton);

            // Update the column and row indices for the next button
            updateGridIndex();
        }
    }

//    /**
//     * Update the music grid with the musics from the database
//     * @param musicGrid GridPane
//     * @param listener MusicViewListener
//     * @param musicDetailsLabel Label
//     * @param musicModifyButton Button
//     */
//    protected static synchronized void updateMusicGrid(@NotNull GridPane musicGrid, @NotNull MusicViewListener listener, Label musicDetailsLabel, Button musicModifyButton, @NotNull Button musicDeleteButton) {
//        musicCurrentColumnIndex = 0;
//        musicCurrentRowIndex = 0;
//        musicGrid.getChildren().clear();
//        List<Music> allMusics = listener.getMusics();
//        for (Music music : allMusics) {
//            addMusicToGrid(music, musicDetailsLabel, musicModifyButton, musicDeleteButton, musicGrid);
//        }
//    }

    /**
     * Reload playlist grid with all existing music
     */
    void updateMusicGrid() {
        musicCurrentColumnIndex = 0;
        musicCurrentRowIndex = 0;
        musicViewController.musicGrid.getChildren().clear();
        initializePalylistFromDatabase();
    }

    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    void initializePalylistFromDatabase() {
        String[] allPlaylistsName = musicViewController.listener.getAllPlayListNames();

        for (String playListName : allPlaylistsName) {
            Button newPlaylistButton = createNewButton(playListName);
            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newPlaylistButton, this.musicCurrentColumnIndex);
            GridPane.setRowIndex(newPlaylistButton, this.musicCurrentRowIndex);
            musicViewController.musicGrid.getChildren().add(newPlaylistButton);

            // Update the column and row indices for the next button
            updateGridIndex();
        }
    }

    /**
     * Creates a new Button with the specified playlist name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the playlist when clicked.
     * @param playlistName the name of the program associated with the button
     * @return the newly created Button
     */
    @NotNull
    Button createNewButton(String playlistName) {
        Button newPlaylistButton = new Button(playlistName);
        newPlaylistButton.setPrefWidth(100);
        newPlaylistButton.setPrefHeight(100);
        newPlaylistButton.getStyleClass().add("colored-program-button");
        newPlaylistButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        newPlaylistButton.setOnAction(e -> {
            Playlist selectedPlaylist;
            selectedPlaylist = musicViewController.listener.getPlayListByName(playlistName);
            showPlaylistDetails(selectedPlaylist);
        });
        newPlaylistButton.setOnMouseEntered(e -> {
            newPlaylistButton.setStyle("-fx-background-color: #504099");
        });
        newPlaylistButton.setOnMouseExited(e -> {
            newPlaylistButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        });
        return newPlaylistButton;
    }

    /**
     * Show details of a playlist on the app
     * @param selectedPlaylist Playlist with the details to be shown
     */
    public void showPlaylistDetails(Playlist selectedPlaylist) {
        String listMusic = Arrays.toString(selectedPlaylist.getMusicList()).replace("[", "").replace("]", "");
        musicViewController.playlistDetailsLabel.setText("Name : " + selectedPlaylist.getTitle() + "\n" +
                "Music list : " + listMusic + "\n");
        musicViewController.musicModifyButton.setVisible(true);
        musicViewController.musicDeleteButton.setVisible(true);
        musicViewController.lastPlaylistSelected = selectedPlaylist;
    }

    /**
     * Update the current column and row indices for the grid
     */
    private static void updateGridIndex() {
        musicCurrentColumnIndex++;
        if (musicCurrentColumnIndex >= MAX_INDEX) {
            musicCurrentColumnIndex = 0;
            musicCurrentRowIndex++;
        }
    }
}