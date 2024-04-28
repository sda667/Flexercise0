package controller;

import model.*;
import model.database.ExerciseDatabase;
import model.database.ProgramDatabase;
import view.programView.ProgramViewController;


public class ProgramController {
    public ProgramController() throws DatabaseException {}
    private final ProgramDatabase programDatabase = new ProgramDatabase();
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ProgramViewController programViewController;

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
        ProgramDatabase db = new ProgramDatabase();
        db.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);
        return program;
    }
    public String[] getAllProgramNames() throws DatabaseException {
        return programDatabase.getAllProgramNames();
    }
    public String[] getExerciseNames() throws DatabaseException {
        //TODO handle exception here and remove throw from downstream signatures
        return exerciseDatabase.getExerciseNames();
    }
    public void deleteProgramInDatabase(String programName) throws DatabaseException {
        programDatabase.deleteProgram(programName);
    }
    public Program getProgramByName(String programName) throws DatabaseException {
        return programDatabase.getProgramByName(programName);
    }
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
}
