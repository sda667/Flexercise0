package view.musicView;

import controller.DatabaseException;
import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import view.statisticsView.StatisticsViewController;

public class MusicViewController {
    public HBox musicMenu;
    public TextField musicTextField;
    public TextArea musicDescriptionTextArea;
    public TextField programPauseTextField;
    public ComboBox musicListComboBox;
    public ComboBox playlistListComboBox;
    public TextField musicNameTextField;
    public TextField artistNameTextField;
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

    public void uploadMusic(ActionEvent actionEvent) {//TODO
    }

    public void updateSelectedSong(MouseEvent mouseEvent) {//TODO
    }


    public interface MusicViewListener {
        void saveMusic(String musicName, String artistName, byte[] image, byte[] music ) throws DatabaseException;

        //void uploadMusic() {//TODO

        // void deleteMusicInDatabase() { //TODO
        }
}
