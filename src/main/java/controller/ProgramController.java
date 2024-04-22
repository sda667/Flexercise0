package controller;

import model.*;
import view.ProgramViewController;

import view.ProgramViewController;

import java.sql.Connection;


public class ProgramController {
    private final ProgramDatabase programDatabase = new ProgramDatabase();
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ProgramViewController programViewController;

    public ProgramController() throws DatabaseException {
    }

    public Program saveProgram(String programName, String description, int difficulty, int pause, String[] programExerciseList) throws DatabaseException {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseListNames(programExerciseList);
        ProgramDatabase db = new ProgramDatabase();
        db.addNewProgram(program.getTitle(), program.getExerciseListNames(), program.getDescription(), difficulty, pause);
        return program;
//        programViewController.addProgram(program);
    }
    public String[] getAllProgramNames() throws DatabaseException {
        return programDatabase.getAllProgramNames();
    }
    public String[] getExerciseNames() throws DatabaseException {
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
