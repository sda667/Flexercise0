package view.programView;

import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

/**
 * Class used to manage the grid of programs in the program view
 */
public class ProgramViewGridManager {


    private static ProgramViewController programViewController;
    protected int programCurrentColumnIndex = 0;
    protected int programCurrentRowIndex = 0;
    // CONSTANTS
    private static final int MAX_COLUMN_INDEX = 3;
    private static final int BUTTON_PREF_WIDTH = 100;
    private static final int BUTTON_PREF_HEIGHT = 100;

    public static ProgramViewController getProgramViewController() {
        return programViewController;
    }

    public static void setProgramViewController(ProgramViewController programViewController) {
        ProgramViewGridManager.programViewController = programViewController;
    }

    public int getProgramCurrentColumnIndex() {
        return programCurrentColumnIndex;
    }

    public void setProgramCurrentColumnIndex(int programCurrentColumnIndex) {
        this.programCurrentColumnIndex = programCurrentColumnIndex;
    }

    public int getProgramCurrentRowIndex() {
        return programCurrentRowIndex;
    }

    public void setProgramCurrentRowIndex(int programCurrentRowIndex) {
        this.programCurrentRowIndex = programCurrentRowIndex;
    }

    public GridPane getProgramViewControllerGrid() { return programViewController.getProgramGrid();}

    public List<Node> getProgramViewControllerGridChildren() {return getProgramViewControllerGrid().getChildren();}

    /**
     * Set the controller for the program view grid manager
     * @param controller ProgramViewController
     */
    public static void setController(ProgramViewController controller) { setProgramViewController(controller); }

    /**
     * Creates a new Button with the specified program name as its label.
     * Sets the preferred width and height for the button.
     * Sets the action for the button to show the details of the program when clicked.
     * @param programName the name of the program associated with the button
     * @return the newly created Button
     */
    @NotNull
    Button createNewButton(String programName) {
        Button newProgramButton = new Button(programName);
        newProgramButton.setPrefWidth(100);
        newProgramButton.setPrefHeight(100);
        newProgramButton.getStyleClass().add("colored-program-button");
        // Set the action for the button to show exercise details
        newProgramButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        newProgramButton.setOnAction(e -> {
            Program selectedProgram;
            selectedProgram = programViewController.listener.getProgramByName(programName);
            showProgramDetails(selectedProgram);
        });
        newProgramButton.setOnMouseEntered(e -> {
            newProgramButton.setStyle("-fx-background-color: #504099");
        });
        newProgramButton.setOnMouseExited(e -> {
            newProgramButton.setStyle("-fx-background-color: #313865; -fx-border-color: #504099");
        });
        return newProgramButton;
    }

    /**
     * Reload program grid with all existing programs
     */
    void updateProgramGrid() {
        programCurrentColumnIndex = 0;
        programCurrentRowIndex = 0;
        programViewController.programGrid.getChildren().clear();//TODO
        initializeProgramsFromDatabase();
    }

    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    void initializeProgramsFromDatabase() {
        String[] allProgramNames = programViewController.listener.getAllProgramNames();

        for (String programName : allProgramNames) {
            Button newProgramButton = createNewButton(programName);
            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
            GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
            programViewController.programGrid.getChildren().add(newProgramButton);

            // Update the column and row indices for the next button
            updateGridIndex();
        }
    }

    /**
     * Show details of a program on the app
     * @param selectedProgram Program with the details to be shown
     */
    public void showProgramDetails(Program selectedProgram) {
        String listExercises = Arrays.toString(selectedProgram.getExerciseListNames()).replace("[", "").replace("]", "");
        programViewController.programDetailsLabel.setText("Name : " + selectedProgram.getTitle() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + listExercises + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty() + "\n" +
                "Pause time : " + selectedProgram.getPause());
        programViewController.programModifyButton.setVisible(true);
        programViewController.programStartButton.setVisible(true);
        programViewController.programDeleteButton.setVisible(true);
        programViewController.lastProgramSelected = selectedProgram;
    }
    private void updateGridIndex() {
        programCurrentColumnIndex++;
        if (programCurrentColumnIndex >= ProgramViewGridManager.MAX_COLUMN_INDEX) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
        }
    }
}
