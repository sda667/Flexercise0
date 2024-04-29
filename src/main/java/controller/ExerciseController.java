package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;
import view.exerciseView.ExerciseViewController;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;

public class ExerciseController {
    public ExerciseController() throws DatabaseException {
        //Public default constructor
    }
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ExerciseViewController exerciseViewController;

    public void setExerciseViewController(ExerciseViewController exerciseViewController) {
        this.exerciseViewController = exerciseViewController;
    }

    /**
     * Function to save an exercise in database
     *
     * @param exerciseName    Name of the exercise
     * @param description     Description of the exercise
     * @param difficulty      Difficulty of the exercise
     * @param muscles         Muscles used by the exercise
     * @param exerciseDetails sets reps timer and has timer of an exercise
     */
    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails, String imagePath) {
        byte[] image = null;
        try {
            image = Files.readAllBytes(Path.of(imagePath));
        } catch (IOException e) {
            exerciseViewController.exerciseImageMissing();
        }
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, exerciseDetails, image);
        try {
            ExerciseDatabase exerciseDB = new ExerciseDatabase();
            exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails, exercise.getImage());
        } catch (DatabaseException e){
            exerciseViewController.exerciseSaveError();
        }
    }
    public Exercise getExerciseByName(String exerciseName){
        try {
            return exerciseDatabase.getExerciseByName(exerciseName);
        } catch (DatabaseException e) {
            exerciseViewController.databaseAccessError();
            return null;
        }
    }
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,ExerciseDetails exerciseDetails) {
        try {
            byte[] image = Files.readAllBytes(Path.of("src/main/resources/images/default.png"));
            exerciseDatabase.addFirstExercise(name, muscles, description, difficulty, exerciseDetails, image);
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
    public List<Exercise> getExercises() {
        try {
            return exerciseDatabase.getExercises();
        } catch (DatabaseException e) {
            exerciseViewController.databaseAccessError();
        }
        return Collections.emptyList();
    }
}
