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

    /**
     * Retrieves the ProgramViewController instance.
     * @return the ProgramViewController instance
     */
    public static ProgramViewController getProgramViewController() {
        return programViewController;
    }

    /**
     * Sets the ProgramViewController instance.
     * @param programViewController the ProgramViewController instance to set
     */
    public static void setProgramViewController(ProgramViewController programViewController) {
        ProgramViewGridManager.programViewController = programViewController;
    }

    /**
     * Retrieves the program grid from the ProgramViewController.
     * @return the GridPane object representing the program grid
     */
    public GridPane getProgramViewControllerGrid() { return programViewController.getProgramGrid();}

    /**
     * Retrieves the children nodes of the program grid.
     * @return a list containing the children nodes of the program grid
     */
    public List<Node> getProgramViewControllerGridChildren() {
        GridPane programGrid = getProgramViewControllerGrid();
        return programGrid.getChildren();}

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
        newProgramButton.setOnAction(e -> {
            Program selectedProgram;
            selectedProgram = programViewController.listener.getProgramByName(programName);
            showProgramDetails(selectedProgram);
        });
        return newProgramButton;
    }

    /**
     * Reload program grid with all existing programs
     */
    void updateProgramGrid() {
        programCurrentColumnIndex = 0;
        programCurrentRowIndex = 0;
        getProgramViewControllerGridChildren().clear();
        initializeProgramsFromDatabase();
    }

    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    void initializeProgramsFromDatabase() {
        String[] allProgramNames = programViewController.getAllProgramsNames();
        for (String programName : allProgramNames) {
            Button newProgramButton = createNewButton(programName);
            GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
            GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
            getProgramViewControllerGridChildren().add(newProgramButton);
            updateGridIndex();
        }
    }

    /**
     * Show details of a program on the app
     * @param selectedProgram Program with the details to be shown
     */
    public void showProgramDetails(Program selectedProgram) {
        String listExercises = Arrays.toString(selectedProgram.getExerciseListNames()).replace("[", "").replace("]", "");
        programViewController.setProgramDetailsLabel("Name : " + selectedProgram.getTitle() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + listExercises + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty() + "\n" +
                "Pause time : " + selectedProgram.getPause());
        programViewController.programModifyButtonVisibility(true);
        programViewController.programStartButtonVisibility(true);
        programViewController.programDeleteButtonVisibility(true);
        programViewController.setLastProgramSelected(selectedProgram);
    }

    /**
     * Updates the grid index for program layout
     */
    private void updateGridIndex() {
        programCurrentColumnIndex++;
        if (programCurrentColumnIndex >= ProgramViewGridManager.MAX_COLUMN_INDEX) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
        }
    }
}