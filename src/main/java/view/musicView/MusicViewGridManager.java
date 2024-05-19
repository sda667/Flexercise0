package view.musicView;

import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Playlist;
import org.jetbrains.annotations.NotNull;
import view.musicView.MusicViewController.MusicViewListener;

import java.util.Arrays;

/**
 * Class used to manage the grid of musics in the music view
 */
public class MusicViewGridManager {
    MusicViewGridManager(){}
    protected static int musicCurrentColumnIndex = 0;
    protected static int musicCurrentRowIndex = 0;

    protected static MusicViewListener listener;
    protected static final int MAX_INDEX = 4;
    private static final String STYLE_1 = "-fx-background-color: #313865; -fx-border-color: #504099";
    private static final String STYLE_2 = "-fx-background-color: #504099";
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
     * Reload playlist grid with all existing music
     */
    void updatePlaylistGrid() {
        musicCurrentColumnIndex = 0;
        musicCurrentRowIndex = 0;
        musicViewController.clearMusicGridChildren();
        initializePlaylistFromDatabase();
    }

    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    void initializePlaylistFromDatabase() {
        String[] allPlaylistsName = musicViewController.getPlayListsNames();

        for (String playListName : allPlaylistsName) {
            Button newPlaylistButton = createNewButton(playListName);
            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newPlaylistButton, musicCurrentColumnIndex);
            GridPane.setRowIndex(newPlaylistButton, musicCurrentRowIndex);
            musicViewController.addMusicGridChildren(newPlaylistButton);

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
        newPlaylistButton.setStyle(STYLE_1);
        newPlaylistButton.setOnAction(e -> {
            Playlist selectedPlaylist;
            selectedPlaylist = musicViewController.getPlaylistByName(playlistName);
            showPlaylistDetails(selectedPlaylist);
        });
        newPlaylistButton.setOnMouseEntered(e -> newPlaylistButton.setStyle(STYLE_2));
        newPlaylistButton.setOnMouseExited(e -> newPlaylistButton.setStyle(STYLE_1));
        return newPlaylistButton;
    }

    /**
     * Show details of a playlist on the app
     * @param selectedPlaylist Playlist with the details to be shown
     */
    public void showPlaylistDetails(Playlist selectedPlaylist) {
        String listMusic = Arrays.toString(selectedPlaylist.getMusics()).replace("[", "").replace("]", "");
        musicViewController.setPlaylistDetailsLabel("Name : " + selectedPlaylist.getTitle() + "\n" +
                "Music list : " + listMusic + "\n");
        musicViewController.setMusicModifyButtonVisible(true);
        musicViewController.setMusicDeleteButtonVisible(true);
        musicViewController.setLastPlaylistSelected(selectedPlaylist);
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