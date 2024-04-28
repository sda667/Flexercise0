package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;

import java.util.List;

public class ExerciseController {
    public ExerciseController() throws DatabaseException {}
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();



    /**
     * Function to save an exercise in database
     * @param exerciseName Name of the exercise
     * @param description Description of the exercise
     * @param difficulty Difficulty of the exercise
     * @param muscles Muscles used by the exercise
     * @param hasTimer Whether the exercise is a timed exercise or not
     * @param time Timer needed to perform exercise if it is timed
     * @param sets Sets needed to perform exercise if it isn't timed
     * @param reps Repetitions needed to perform exercise if it isn't timed
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Exercise saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails) throws DatabaseException {
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles,exerciseDetails);
        ExerciseDatabase exerciseDB = new ExerciseDatabase();
        exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exercise.getExerciseTimer(),exercise.getExerciseTime(), exercise.getExerciseSets(), exercise.getExerciseReps());
        return exercise;
    }
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,boolean timer, int time, int sets, int reps) throws DatabaseException {
        exerciseDatabase.addFirstExercise(name, muscles, description, difficulty, timer, time, sets, reps);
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
