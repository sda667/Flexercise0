package view.programView;

import controller.DatabaseException;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;

public class ProgramViewGridManager {
    private static ProgramViewController programViewListener;
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    // CONSTANTS
    private static final int MAX_COLUMN_INDEX = 3;
    private static final int BUTTON_PREF_WIDTH = 100;
    private static final int BUTTON_PREF_HEIGHT = 100;

    /**
     * Set the listener for the program view controller
     * @param listener ProgramViewController
     */
    public static void setListener(ProgramViewController listener) { ProgramViewGridManager.programViewListener = listener; }

    /**
     * Creates a new Button with the specified program name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the program when clicked.
     * @param programName the name of the program associated with the button
     * @return the newly created Button
     * @throws RuntimeException if there is an issue accessing the program database
     */
    @NotNull
    Button createNewButton(String programName) {
        Button newProgramButton = new Button(programName);
        newProgramButton.setPrefWidth(100);
        newProgramButton.setPrefHeight(100);
        newProgramButton.getStyleClass().add("colored-program-button");
        // Set the action for the button to show exercise details
        newProgramButton.setOnAction(e -> {
            Program selectedProgram;
            try {
                selectedProgram = programViewListener.listener.getProgramByName(programName);
            } catch (DatabaseException exc) {
                throw new RuntimeException(exc);
            }
            showProgramDetails(selectedProgram);
        });
        return newProgramButton;
    }

    /**
     * Add a program to the grid in the program menu
     * @param newProgram Program being added
     */
    void addProgramToGrid(Program newProgram) {
        Button newProgramButton = new Button(newProgram.getTitle());
        newProgramButton.setPrefWidth(BUTTON_PREF_HEIGHT);
        newProgramButton.setPrefHeight(BUTTON_PREF_WIDTH);
        newProgramButton.getStyleClass().add("colored-program-button");
        newProgramButton.setOnAction(e -> showProgramDetails(newProgram));

        // Add the new button to the GridPane at the current column and row indices
        GridPane.setColumnIndex(newProgramButton, programCurrentColumnIndex);
        GridPane.setRowIndex(newProgramButton, programCurrentRowIndex);
        programViewListener.programGrid.getChildren().add(newProgramButton);

        // Update the column and row indices for the next button
        updateGridIndex();
    }

    /**
     * Reload program grid with all existing exercises
     * @throws DatabaseException Exception in case of incorrect database access
     */
    void updateProgramGrid() throws DatabaseException {
        programCurrentColumnIndex = 0;
        programCurrentRowIndex = 0;
        programViewListener.programGrid.getChildren().clear();
        initializeProgramsFromDatabase();
    }

    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     * @throws DatabaseException Exception in case of incorrect database access
     */
    void initializeProgramsFromDatabase() throws DatabaseException {
        try {
            String[] allProgramNames = programViewListener.listener.getAllProgramNames();

            for (String programName : allProgramNames) {
                Button newProgramButton = createNewButton(programName);
                // Add the new button to the GridPane at the current column and row indices
                GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
                GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
                programViewListener.programGrid.getChildren().add(newProgramButton);

                // Update the column and row indices for the next button
                updateGridIndex();
            }
        } catch (DatabaseException e) {
            throw new DatabaseException("An error occurred when retrieving the programs in the DB. Please reload the program", e);
        }
    }

    /**
     * Show details of a program on the app
     * @param selectedProgram Program with the details to be shown
     */
    public void showProgramDetails(Program selectedProgram) {
        String listExercises = Arrays.toString(selectedProgram.getExerciseListNames()).replace("[", "").replace("]", "");
        programViewListener.programDetailsLabel.setText("Name : " + selectedProgram.getTitle() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + listExercises + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty() + "\n" +
                "Pause time : " + selectedProgram.getPause());
        programViewListener.programModifyButton.setVisible(true);
        programViewListener.programStartButton.setVisible(true);
        programViewListener.lastProgramSelected = selectedProgram;
    }
    private void updateGridIndex() {
        programCurrentColumnIndex++;
        if (programCurrentColumnIndex >= ProgramViewGridManager.MAX_COLUMN_INDEX) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
        }
    }
}
