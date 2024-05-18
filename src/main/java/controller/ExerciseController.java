package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.exerciseView.ExerciseViewController.ExerciseViewListener;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;


/**
 * Class used to control the exercise part
 */
public class ExerciseController implements ExerciseViewListener {
    private Exercise lastExerciseSelected;

    private ExerciseDatabase exerciseDatabase = null;

    /**
     * Constructor to handle DatabaseException
     */
    public ExerciseController()  {
        try{
            exerciseDatabase = new ExerciseDatabase();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
    }


    /**
     * Function to save an exercise in database
     *
     * @param exerciseName    Name of the exercise
     * @param description     Description of the exercise
     * @param difficulty      Difficulty of the exercise
     * @param muscles         Muscles used by the exercise
     * @param exerciseDetails Sets, reps, timer and hasTimer of an exercise
     */
    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, ExerciseDetails exerciseDetails, String imagePath) {
        byte[] image = null;
        try {
            image = Files.readAllBytes(Path.of(imagePath));
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Couldn't load exercise image path.", false);
        }
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, exerciseDetails, image);
        try {
            ExerciseDatabase exerciseDB = new ExerciseDatabase();
            //Modify existing exercise or add new one
            if (exerciseDB.getExerciseByName(exercise.getName()) != null){
                exerciseDB.updateExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails, exercise.getImage());
            } else {
                exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails, exercise.getImage());
            }
        } catch (DatabaseException e){
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to save the exercise in the database.", false);
        }
    }

    /**
     * Retrieves an exercise from the database based on its name.
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     */
    public Exercise getExerciseByName(String exerciseName){
        try {
            return exerciseDatabase.getExerciseByName(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
            return null;
        }
    }

    /**
     * Add the first exercise in the database
     */
    public void addFirstExercise() {

        String[] musclesList = {"Pectoralis major", "Latissimus dorsi", "Deltoids", "Biceps", "Triceps", "Rectus abdominis",
                "Obliques", "Quadriceps", "Hamstrings", "Gluteus maximus", "Gastrocnemius", "Soleus", "Trapezius",
                "Rhomboids", "Erector spinae", "Serratus anterior", "Transverse abdominis", "Adductors", "Abductor muscles",
                "Tibialis anterior"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        try {
            String DEFAULT_IMAGE_PATH = "src/main/resources/images/default.png";
            byte[] image = Files.readAllBytes(Path.of(DEFAULT_IMAGE_PATH));
            exerciseDatabase.addFirstExercise("FirstTest", musclesList, "Blank Exercise", "Easy", exerciseDetails, image);
        } catch (IOException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Couldn't load path to default exercise image.", false);
            try {
                exerciseDatabase.addFirstExercise("FirstTest", musclesList, "Blank Exercise", "Easy", exerciseDetails, new byte[0]);
            } catch (DatabaseException ex) {
                DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the muscle list for exercise creation.", true);
            }
        } catch (DatabaseException ex) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was an error while trying to load the muscle list for exercise creation.", true);
        }
    }

    /**
     * Get all the muscles present in the table
     * @return An array of strings representing every muscle
     */
    public String[] getAllMuscles() {
        try {
            return exerciseDatabase.getAllMuscles();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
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
     * Delete the exercise from the database
     * @param exerciseName The name of the exercise to delete
     */
    public void deleteExerciseInDatabase(String exerciseName) {
        try {
            exerciseDatabase.deleteExercise(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was a problem while trying to delete the exercise from the database.", false);
        }
    }

    /**
     * Get a list of the exercises in the database
     * @return An array list of exercises
     */
    public List<Exercise> getExercises() {
        try {
            return exerciseDatabase.getExercises();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
        return Collections.emptyList();
    }

    /**
     * Getter for lastExerciseSelected
     * @return Last exercise selected in the grid
     */
    public Exercise getLastExerciseSelected() {
        return lastExerciseSelected;
    }

    /**
     * Setter for lastExerciseSelected
     * @param lastExerciseSelected Last exercise selected in the grid
     */
    public void setLastExerciseSelected(Exercise lastExerciseSelected) {
        this.lastExerciseSelected = lastExerciseSelected;
    }
}