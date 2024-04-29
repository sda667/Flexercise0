package model.database;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;


/**
 * Class creating the statistics database and interacting with it
 */
public class StatisticDatabase {
    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public StatisticDatabase() throws DatabaseException {
        //Public default constructor
    }
    private final Connection connection = DatabaseManager.getInstance().getConnection();


    /**
     * Update an existing program in the table based on its name
     * @param exerciseName name of exercise being updated
     * @param set number of sets in exercise being updated
     * @param rep number of repetitions in exercise being updated
     * @param timeNumber time to perform exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void updateStatistics(String exerciseName, int set, int rep, int timeNumber) throws DatabaseException {
        String sql = "UPDATE Statistics SET sets=?, repetitions=?, time=? WHERE exercise=?";
        int actualSets = getTotalSets(exerciseName);
        int actualReps = getTotalRepetitions(exerciseName);
        int actualTime = getTotalTime(exerciseName);
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, actualSets + set);
            preparedStatement.setInt(2, actualReps + rep);
            preparedStatement.setInt(3, actualTime + timeNumber);
            preparedStatement.setString(4, exerciseName);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get the actual number of sets done for an exercise
     * @param name The name of the target exercise
     * @return An integer representing the total number of sets for the target exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public int getTotalSets(String name) throws DatabaseException {
        String sql = "SELECT sets FROM Statistics WHERE exercise = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getInt(1);
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get the actual number of repetitions done for an exercise
     * @param name The name of the target exercise
     * @return An integer representing the total number of repetitions for the target exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public int getTotalRepetitions(String name) throws DatabaseException {
        String sql = "SELECT repetitions FROM Statistics WHERE exercise = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getInt(1);
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get the actual time passed on the exercise
     * @param name The name of the target exercise
     * @return An integer representing the total time passed on this exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public int getTotalTime(String name) throws DatabaseException {
        String sql = "SELECT time FROM Statistics WHERE exercise = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getInt(1);
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Delete all statistics from the table.
     */
    public void clearStatisticsTable() throws DatabaseException {
        String sql = "DELETE FROM Statistics";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException(e.getMessage());
        }
    }
}