package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;

import java.util.List;

public class ExerciseController {
    public ExerciseController() throws DatabaseException {
        //Public default constructor
    }
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();



    /**
     * Function to save an exercise in database
     * @param exerciseName Name of the exercise
     * @param description Description of the exercise
     * @param difficulty Difficulty of the exercise
     * @param muscles Muscles used by the exercise
     * @param exerciseDetails sets reps timer and has timer of an exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Exercise saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails) throws DatabaseException {
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles,exerciseDetails);
        ExerciseDatabase exerciseDB = new ExerciseDatabase();
        exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails);
        return exercise;
    }
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,ExerciseDetails exerciseDetails) throws DatabaseException {
        exerciseDatabase.addFirstExercise(name, muscles, description, difficulty, exerciseDetails);
    }
    public String[] getAllMuscles() throws DatabaseException {
        return exerciseDatabase.getAllMuscles();
    }
    public String[] getExerciseNames() throws DatabaseException {
        return exerciseDatabase.getExerciseNames();
    }
    public void deleteExerciseInDatabase(String exerciseName) throws DatabaseException {
        exerciseDatabase.deleteExercise(exerciseName);
    }
    public List<Exercise> getExercises() throws DatabaseException {
        return exerciseDatabase.getExercises();
    }
}
