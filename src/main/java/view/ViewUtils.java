package view;

import javafx.scene.control.TextInputControl;
import controller.DatabaseException;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class ViewUtils {
    /**
     * Check if the field is empty
     *
     * @param field The field who check
     * @return True if empty
     */
    public static boolean isFieldEmpty(TextInputControl field) {
        if (field.getText().isEmpty()) {
            field.setStyle("-fx-border-color: red;");
            return true;
        } else {
            field.setStyle("-fx-border-color: lightgreen;");
            return false;
        }

    }
    /**
     * Check if the combobox is empty
     *
     * @param box The combobox who check
     * @return True if empty
     */
    public static boolean isComboEmpty(ComboBox<String> box) {
        if (box.getValue() == null || box.getValue().isEmpty()) {
            box.setStyle("-fx-border-color: red;");
            return true;
        } else {
            try {
                box.setStyle("-fx-border-color: lightgreen;");
            } catch (NumberFormatException e) {
                box.setStyle("-fx-border-color: red;");
                return true;
            }
        }
        return false;
    }

    public static boolean isLabelEmpty(Label label, ComboBox<String> box) {
        if (label.getText().isEmpty()) {
            box.setStyle("-fx-border-color: red;");
            return true;
        } else {
            box.setStyle("-fx-border-color: lightgreen;");
        }

        return false;
    }
    public static void resetField(TextField field) {
        field.setText("");
        field.setStyle("");
    }
    public static void resetField(TextArea area) {
        area.setText("");
        area.setStyle("");
    }

}
