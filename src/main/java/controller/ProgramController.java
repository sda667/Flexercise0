package controller;

import model.*;
import model.database.ExerciseDatabase;
import model.database.ProgramDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.programView.ProgramViewController.ProgramViewListener;


/**
 * Class used to control the program part
 */
public class ProgramController implements ProgramViewListener {
    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public ProgramController() throws DatabaseException {
        //Public default constructor
    }
    private final ProgramDatabase programDatabase = new ProgramDatabase();
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();

    /**
     * Function to save a program in database
     * @param programName Name of program
     * @param description Description of program
     * @param difficulty Difficulty of program
     * @param pause Pause time between 2 exercises in the program
     * @param programExerciseList List of exercises in the program
     */
    public Program saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);
        try {
            ProgramDatabase programDB = new ProgramDatabase();
            programDB.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.programSaveError();
        }

        return program;
    }

    /**
     * Get all the names of programs present in the table
     * @return An array of strings representing every program name
     */
    public String[] getAllProgramNames() {
        try {
            return programDatabase.getAllProgramNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.programNamesError();
            return new String[0];
        }

    }

    /**
     * Get all the exercises present in the table
     * @return An array of strings representing every exercise
     */
    public String[] getExerciseNames() {
        try {
            return exerciseDatabase.getExerciseNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.exerciseNamesError();
            return new String[0];
        }
    }

    /**
     * Delete the program from the database
     * @param programName The name of the program to delete
     */
    public void deleteProgramInDatabase(String programName) {
        try {
            programDatabase.deleteProgram(programName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.programDeleteError();
        }

    }

    /**
     * Retrieves a program from the database based on its name
     * @param programName The name of the program to retrieve
     * @return The Program object representing the program with the specified name
     */
    public Program getProgramByName(String programName) {
        try {
            return programDatabase.getProgramByName(programName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.programByNameError();
            return null;
        }
    }

    /**
     * Retrieves an exercise from the database based on its name.
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     */
    public Exercise getExerciseByName(String exerciseName) {
        try {
            return exerciseDatabase.getExerciseByName(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.exerciseByNameError();
            return null;
        }

    }
}