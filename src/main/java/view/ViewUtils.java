package view;

import javafx.scene.control.TextInputControl;
import javafx.scene.control.*;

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
