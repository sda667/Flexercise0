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
    public int getTotalRepetitions(String exerciseName){
        try {
            return statisticDatabase.getTotalRepetitions(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total repetitions from database", true);
            return -1;
        }

    }

    public int getTotalSets(String exerciseName){
        try {
            return statisticDatabase.getTotalSets(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total sets from database", true);
            return -1;
        }
    }

    public int getTotalTime(String exerciseName){
        try {
            return statisticDatabase.getTotalTime(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error while fetching total time from database", true);
            return -1;
        }
    }

}