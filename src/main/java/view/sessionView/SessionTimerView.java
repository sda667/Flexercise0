package view.sessionView;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.util.Optional;
import java.util.Random;

public class SessionTimerView {
    protected static SessionViewController listener;

    /**
     * @param listener SessionViewController
     */
    public static void setListener(SessionViewController listener) { SessionTimerView.listener = listener; }
    /**
     * Displays the timer label.
     */
    public void displayTimerLabel() { listener.timerLabel.setVisible(true); }
    /**
     * Stops the timeline if it is running.
     */
     void stopTimelineIfRunning() {
        if (listener.timeline != null) {
            listener.timeline.stop();
        }
    }
}
