package controller;

import model.*;
import model.database.ExerciseDatabase;
import model.database.ProgramDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.programView.ProgramViewController.ProgramViewListener;
import view.sessionView.SessionViewController;


/**
 * Class used to control the program part
 */
public class ProgramController implements ProgramViewListener {

    private ProgramDatabase programDatabase = null;
    private ExerciseDatabase exerciseDatabase = null;
    private SessionViewController sessionViewController;

    /**
     * Constructor to manage DatabaseException
     */
    public ProgramController() {
        try {
            programDatabase = new ProgramDatabase();
            exerciseDatabase = new ExerciseDatabase();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
    }

    public void setSessionViewController(SessionViewController sessionViewController) {
        this.sessionViewController = sessionViewController;
    }

    /**
     * Function to save a program in database
     * @param programName Name of program
     * @param description Description of program
     * @param difficulty Difficulty of program
     * @param pause Pause time between 2 exercises in the program
     * @param programExerciseList List of exercises in the program
     */
    public void saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);
        try {
            ProgramDatabase programDB = new ProgramDatabase();
            if (programDB.getProgramByName(program.getTitle()) != null){
                programDB.updateProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), program.getDifficulty(), program.getPause());
            } else{
                programDB.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), program.getDifficulty(), program.getPause());
            }
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the program to the database.", false);
        }
    }

    /**
     * Get all the names of programs present in the table
     * @return An array of strings representing every program name
     */
    public String[] getAllProgramNames() {
        try {
            return programDatabase.getAllProgramNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the names of the programs saved in the database.", true);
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
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the list of the names of all saved exercises from the database.", true);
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
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to delete the program from the database.", false);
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
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the program from the database.", true);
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
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the exercise from the database.", true);
            return null;
        }
    }

    /**
     * Creates a string containing all the exercise information necessary for a session
     * @param lastProgramSelected program from which the session is created
     */
    public void generateSession(Program lastProgramSelected) {
        StringBuilder exerciseListInfo = new StringBuilder();
        exerciseListInfo.append(String.format(
                "PROGRAM DETAILS%n%n Pause time: %d sec%n%n",
                lastProgramSelected.getPause()
        ));
        for (String exerciseName : lastProgramSelected.getExerciseListNames()) {
            Exercise exercise = this.getExerciseByName(exerciseName);
            if (exercise.getExerciseTime() == 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nSets: %d%nReps: %d%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseSets(), exercise.getExerciseReps() ));
            } else if (exercise.getExerciseReps() == 0 && exercise.getExerciseSets()== 0) {
                exerciseListInfo.append(String.format("Exercise Name: %s%nDescription: %s%nExercise time: %d sec%n%n",
                        exercise.getName(), exercise.getDescription(), exercise.getExerciseTime()));
            }
        }
        this.sessionViewController.applySession(String.valueOf(exerciseListInfo));
    }
}