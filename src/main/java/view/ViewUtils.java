package view;

import javafx.scene.control.TextInputControl;
import javafx.scene.control.*;
import org.jetbrains.annotations.NotNull;

/**
 * Utility class for the view
 */
public final class ViewUtils {
    private ViewUtils() {
        throw new IllegalStateException("Utility class");
    }
    public static final String BORDER_COLOR_RED = "-fx-border-color: red;";
    public static final String BORDER_COLOR_LIGHTGREEN = "-fx-border-color: lightgreen;";



    /**
     * Check if the field is empty
     *
     * @param field The field who check
     * @return True if empty
     */
    public static boolean isFieldEmpty(TextInputControl field) {
        if (field.getText().isEmpty()) {
            field.setStyle(BORDER_COLOR_RED);
            return true;
        } else {
            field.setStyle(BORDER_COLOR_LIGHTGREEN);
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
            box.setStyle(BORDER_COLOR_RED);
            return true;
        } else {
            try {
                box.setStyle(BORDER_COLOR_LIGHTGREEN);
            } catch (NumberFormatException e) {
                box.setStyle(BORDER_COLOR_RED);
                return true;
            }
        }
        return false;
    }

    /**
     * Check if the label is empty
     * @param label The label to check
     * @param box  The combobox to check
     * @return True if empty
     */
    public static boolean isLabelEmpty(@NotNull Label label, ComboBox<String> box) {
        if (label.getText().isEmpty()) {
            box.setStyle(BORDER_COLOR_RED);
            return true;
        } else {
            box.setStyle(BORDER_COLOR_LIGHTGREEN);
        }

        return false;
    }

    /**
     * Reset the field
     * @param field The field to reset
     */
    public static void resetField(@NotNull TextField field) {
        field.setText("");
        field.setStyle("");
    }

    /**
     * Reset the field
     * @param area  The area to reset
     */
    public static void resetField(@NotNull TextArea area) {
        area.setText("");
        area.setStyle("");
    }
}