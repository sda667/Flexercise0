package controller;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;


/**
 * Class used to control the stqtistics part
 */
public class StatisticsController {
    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public StatisticsController() throws DatabaseException {
        //Public default constructor
    }
    private final ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private final StatisticDatabase statisticDatabase = new StatisticDatabase();


    /**
     * Get all the exercises present in the table
     * @return An array of strings representing every exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getExerciseNames() throws DatabaseException {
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
