package view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class SportSessionController {
    public Button testButton;

    @FXML
    void clickTesting(ActionEvent event){
        System.out.println("Test button");
    }

}
