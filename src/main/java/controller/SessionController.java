package controller;

import model.Exercise;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;
import view.errorMessages.DatabaseAlertsBoxes;
import view.sessionView.SessionViewController.SessionViewListener;


/**
 * Class used to control the session part
 */
public class SessionController implements SessionViewListener {
    private ExerciseDatabase exerciseDatabase = null;
    private StatisticDatabase statisticDatabase = null;

    /**
     * Controller to handle DatabaseException
     */
    public SessionController() {
        try {
            exerciseDatabase = new ExerciseDatabase();
            statisticDatabase = new StatisticDatabase();
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.defaultDatabaseAccessError();
        }

    }


    /**
     * Retrieves an exercise from the database based on its name.
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     */
    public Exercise getExerciseByName(String exerciseName) {
        try {
            return exerciseDatabase.getExerciseByName(exerciseName);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error when trying to load exercise for session.", true);
            return null;
        }
    }

    /**
     * Update an existing program in the table based on its name
     * @param name Name of the exercise being updated
     * @param sets Number of sets in the exercise being updated
     * @param reps Number of repetitions in the exercise being updated
     * @param time Given time to perform exercise
     */
    public void updateStatistics(String name, int sets, int reps, int time) {
        try{
            statisticDatabase.updateStatistics(name, sets, reps, time);
        } catch (DatabaseException e) {
            DatabaseAlertsBoxes.customDatabaseAccessError("Error when trying to update statistics", false);
        }

    }

}