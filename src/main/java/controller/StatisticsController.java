package controller;

import model.Exercise;
import model.database.ExerciseDatabase;

public class StatisticsController {
    public StatisticsController() throws DatabaseException {}
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }
}
