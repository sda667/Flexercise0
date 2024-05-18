package view.musicView;

import controller.DatabaseException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Exercise;
import model.Music;
import view.ViewUtils;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

import java.io.File;
import java.util.List;

public class MusicViewController {
    public HBox musicMenu;
    public TextField musicTextField;
    public TextArea musicDescriptionTextArea;
    public TextField programPauseTextField;
    public ComboBox musicListComboBox;
    public ComboBox playlistListComboBox;
    public TextField musicNameTextField;
    public TextField artistNameTextField;
    public Label musicPathLabel;
    public Label musicDetailsLabel;
    public Button musicModifyButton;
    public Button musicDeleteButton;
    public GridPane musicGrid;
    public HBox details;
    private String imagePath;
    private String musicPath;
    private String IMAGE_PATH = "src/main/resources/images/default.png";
    @FXML
    public Label imagePathLabel;
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected SessionViewController sessionViewController;
    protected StatisticsViewController statisticsViewController;
    protected Parent musicRoot;

    protected MusicViewController.MusicViewListener listener;
    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }
    public void setStatisticsViewController(StatisticsViewController statisticsViewController) { this.statisticsViewController = statisticsViewController; }

    public void setParent(Parent musicRoot) { this.musicRoot = musicRoot; }
    public void setListener(MusicViewListener listener) { this.listener = listener; }

    public MusicViewController() {
        //Public default constructor
    }

    /**
     * Change view to session menu
     */
    public void showMusicMenu() {
        musicRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsViewController.statisticsMenu.setVisible(false);
        statisticsViewController.statisticsDetailsScrollPane.setVisible(false);
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
        musicMenu.setVisible(true);
    }

    public void savePlaylist(ActionEvent actionEvent) { //TODO
    }

    public void loadMusicPath(ActionEvent actionEvent) {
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
    public void updateSelectedSong(MouseEvent mouseEvent) {//TODO
    }

    /**
     * Gather inputs and save music
     */
    @FXML
    protected void saveMusic() throws DatabaseException {
        if (!isAnyMusicFieldEmpty()) {
            String musicName = musicNameTextField.getText();
            String artistName = artistNameTextField.getText();
            listener.saveMusic(musicName, artistName, imagePath, musicPath);
            //this.exerciseResetDefaultMenu();
        }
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
            imagePath = IMAGE_PATH;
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


    public interface MusicViewListener {
        void saveMusic(String musicName, String artistName, String image, String music ) throws DatabaseException;
        void deleteMusicInDatabase(String musicName);
        Music getLastMusicSelected();
        Music getMusicByName(String musicName);
        //void uploadMusic() {//TODO
        void setLastMusicSelected(Music lastMusicSelected);
        List<Music> getMusics();
        String[] getMusicNames();
        }
}
