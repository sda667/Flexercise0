package controller;

import model.*;
import model.database.ExerciseDatabase;
import model.database.ProgramDatabase;


/**
 * Class used to control the program part
 */
public class ProgramController {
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
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Program saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) throws DatabaseException {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);
        ProgramDatabase programDB = new ProgramDatabase();
        programDB.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);
        return program;
    }

    /**
     * Get all the names of programs present in the table
     * @return An array of strings representing every program name
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getAllProgramNames() throws DatabaseException {
        return programDatabase.getAllProgramNames();
    }

    /**
     * Get all the exercises present in the table
     * @return An array of strings representing every exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getExerciseNames() throws DatabaseException {
        return exerciseDatabase.getExerciseNames();
    }

    /**
     * Delete the program from the database
     * @param programName The name of the program to delete
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void deleteProgramInDatabase(String programName) throws DatabaseException {
        programDatabase.deleteProgram(programName);
    }

    /**
     * Retrieves a program from the database based on its name
     * @param programName The name of the program to retrieve
     * @return The Program object representing the program with the specified name
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Program getProgramByName(String programName) throws DatabaseException {
        return programDatabase.getProgramByName(programName);
    }

    /**
     * Retrieves an exercise from the database based on its name.
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
}