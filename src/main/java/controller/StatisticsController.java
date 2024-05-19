package controller;

import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.statisticsView.StatisticsViewController.StatisticsViewListener;


/**
 * Class used to control the statistics part
 */
public class StatisticsController implements StatisticsViewListener{
    private StatisticDatabase statisticDatabase = null;
    private ExerciseDatabase exerciseDatabase = null;

    /**
     * Constructor handle DatabaseException
     */
    public StatisticsController() {
        try {
            statisticDatabase = new StatisticDatabase();
            exerciseDatabase = new ExerciseDatabase();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }
    }

    /**
     * Get all the exercises present in the table
     * @return An array of strings representing every exercise
     */
    public String[] getExerciseNames(){
        try {
            return exerciseDatabase.getExerciseNames();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching exercise names from database", true);
            return new String[0];
        }
    }

    /**
     * Get the actual number of repetitions done for an exercise
     * @param exerciseName The name of the target exercise
     * @return An integer representing the total number of repetitions for the target exercise
     */
    public int getTotalRepetitions(String exerciseName){
        try {
            return statisticDatabase.getTotalRepetitions(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total repetitions from database", true);
            return -1;
        }
    }

    /**
     * Get the actual number of sets done for an exercise
     * @param exerciseName The name of the target exercise
     * @return An integer representing the total number of sets for the target exercise
     */
    public int getTotalSets(String exerciseName){
        try {
            return statisticDatabase.getTotalSets(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total sets from database", true);
            return -1;
        }
    }

    /**
     * Get the actual time passed on the exercise
     * @param exerciseName The name of the target exercise
     * @return An integer representing the total time passed on this exercise
     */
    public int getTotalTime(String exerciseName){
        try {
            return statisticDatabase.getTotalTime(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total time from database", true);
            return -1;
        }
    }
}