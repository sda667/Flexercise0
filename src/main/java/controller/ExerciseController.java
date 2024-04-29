package controller;

import model.Exercise;
import model.ExerciseDetails;
import model.database.ExerciseDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.exerciseView.ExerciseViewController;
import view.errorMessages.ExerciseAlertsBoxes;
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
            ExerciseAlertsBoxes.exerciseImageMissing();
        }
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, exerciseDetails, image);
        try {
            ExerciseDatabase exerciseDB = new ExerciseDatabase();
            exerciseDB.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exerciseDetails, exercise.getImage());
        } catch (DatabaseException e){
            ExerciseAlertsBoxes.exerciseSaveError();
        }
    }
    public Exercise getExerciseByName(String exerciseName){
        try {
            return exerciseDatabase.getExerciseByName(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
            return null;
        }
    }
    public void addFirstExercise() {

        String[] musclesList = {"Pectoralis major", "Latissimus dorsi", "Deltoids", "Biceps", "Triceps", "Rectus abdominis",
                "Obliques", "Quadriceps", "Hamstrings", "Gluteus maximus", "Gastrocnemius", "Soleus", "Trapezius",
                "Rhomboids", "Erector spinae", "Serratus anterior", "Transverse abdominis", "Adductors", "Abductor muscles",
                "Tibialis anterior"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        try {
            byte[] image = Files.readAllBytes(Path.of("src/main/resources/images/default.png"));
            exerciseDatabase.addFirstExercise("FirstTest", musclesList, "Blank Exercise", "Easy", exerciseDetails, image);
        } catch (Exception e) {
            ExerciseAlertsBoxes.muscleListError();
        }
    }
    public String[] getAllMuscles() {
        try {
            return exerciseDatabase.getAllMuscles();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
            return new String[0];
        }
    }
    public String[] getExerciseNames() {
        try {
            return exerciseDatabase.getExerciseNames();
        } catch (DatabaseException e) {
            ExerciseAlertsBoxes.exerciseNamesError();
            return new String[0];
        }
    }
    public void deleteExerciseInDatabase(String exerciseName) {
        try {
            exerciseDatabase.deleteExercise(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("There was a problem while trying to delete the exercise from the database.");
        }
    }
    public List<Exercise> getExercises() {
        try {
            return exerciseDatabase.getExercises();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
        return Collections.emptyList();
    }
}
