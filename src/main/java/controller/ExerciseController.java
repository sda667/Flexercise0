package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;
import view.exerciseView.ExerciseViewController;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


/**
 * Class used to control the exercise part of the program
 */
public class ExerciseController {
    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public ExerciseController() throws DatabaseException {
        //Public default constructor
    }

    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ExerciseViewController exerciseViewController;


    /**
     * Set the view controller from the main controller
     * @param exerciseViewController The controller to set
     */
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
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails, String imagePath) throws DatabaseException {
        byte[] image = null;
        try {
            image = Files.readAllBytes(Path.of(imagePath));
        } catch (IOException e) {
            exerciseViewController.exerciseImageMissing();
        }
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, exerciseDetails, image);
        ExerciseDatabase exerciseDB = new ExerciseDatabase();
        exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails, exercise.getImage());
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

    /**
     * @param name The name of the exercise
     * @param muscles A list of the muscles used for this exercise
     * @param description The description on the exercise
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param exerciseDetails sets reps timer and has timer of an exercise
     */

    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,ExerciseDetails exerciseDetails) {
        try {
            byte[] image = Files.readAllBytes(Path.of("src/main/resources/images/default.png"));
            exerciseDatabase.addFirstExercise(name, muscles, description, difficulty, exerciseDetails, image);
        } catch (Exception e) {
            exerciseViewController.exerciseImageMissing();
        }
    }

    /**
     * Get all the muscles present in the table
     * @return An array of strings representing every muscle
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getAllMuscles() throws DatabaseException {
        return exerciseDatabase.getAllMuscles();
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
     * Delete the exercise from the database
     * @param exerciseName The name of the exercise to delete
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void deleteExerciseInDatabase(String exerciseName) throws DatabaseException {
        exerciseDatabase.deleteExercise(exerciseName);
    }

    /**
     * Get a list of the exercises in the database
     * @return An array list of exercises
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public List<Exercise> getExercises() throws DatabaseException {
        return exerciseDatabase.getExercises();
    }
}