package controller;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;

public class StatisticsController {
    public StatisticsController() throws DatabaseException {
        //Public default constructor
    }
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();

    private final StatisticDatabase statisticDatabase = new StatisticDatabase();
    public String[] getExerciseNames() throws DatabaseException {
        //TODO handle exception here and remove throw from downstream signatures
        return exerciseDatabase.getExerciseNames();
    }

    public int getTotalRepetitions(String exerciseName) throws DatabaseException {
        return statisticDatabase.getTotalRepetitions(exerciseName);
    }

    public int getTotalSets(String exerciseName) throws DatabaseException {
        return statisticDatabase.getTotalSets(exerciseName);
    }

    public int getTotalTime(String exerciseName) throws DatabaseException {
        return statisticDatabase.getTotalSets(exerciseName);
    }
}
