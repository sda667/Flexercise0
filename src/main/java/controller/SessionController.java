package controller;

import model.Exercise;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;


public class SessionController {
    public SessionController() throws DatabaseException {
        //Public default constructor
    }
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private final StatisticDatabase statisticDatabase = new StatisticDatabase();
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        return exerciseDatabase.getExerciseByName(exerciseName);
    }

    public void updateStatistics(String name, int sets, int reps, int time) throws DatabaseException {
        statisticDatabase.updateStatistics(name, sets, reps, time);
    }
}
