package controller;

import model.Exercise;
import model.database.ExerciseDatabase;
import view.exerciseView.ExerciseViewController;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;

public class ExerciseController {
    public ExerciseController() throws DatabaseException {}
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ExerciseViewController exerciseViewController;

    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }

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
    public Exercise saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps, String imagePath) throws DatabaseException {
        byte[] image = null;
        try {
            image = Files.readAllBytes(Path.of(imagePath));
        } catch (IOException e) {
            exerciseViewController.exerciseImageMissing();
        }
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps, image);
        ExerciseDatabase exerciseDB = new ExerciseDatabase();
        exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exercise.hasTimer(),exercise.getTime(), exercise.getSets(), exercise.getReps(), exercise.getImage());
        return exercise;
    }
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,boolean timer, int time, int sets, int reps) throws DatabaseException {
        try {
            byte[] image = Files.readAllBytes(Path.of("src/main/resources/images/default.png"));
            exerciseDatabase.addFirstExercise(name, muscles, description, difficulty, timer, time, sets, reps, image);
        } catch (Exception e) {
            exerciseViewController.exerciseImageMissing();
        }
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
