package controller;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class DisplayController {
    @FXML
    private VBox sidePane;

    @FXML
    protected void showSidePane() {
        sidePane.setVisible(true);
    }

    @FXML
    protected void save() {
        sidePane.setVisible(false);
    }
}