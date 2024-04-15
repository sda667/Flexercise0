package model;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;


/**
 * Class creating the statistics database and interacting with it
 */
public class StatisticDatabase {

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    public StatisticDatabase() throws DatabaseException {
    }


    /**
     * Update an existing program in the table based on its name
     * @param exerciseName name of exercise being updated
     * @param set number of sets in exercise being updated
     * @param rep number of repetitions in exercise being updated
     * @param timeNumber time to perform exercise
     * @throws DatabaseException exception in case of incorrect database access
     */
    public void updateStatistics(String exerciseName, int set, int rep, int timeNumber) throws DatabaseException {
        String sql = "UPDATE Statistics SET sets=?, repetitions=?, time=? WHERE exercise=?";
        int actualSets = getTotalSets(exerciseName);
        int actualReps = getTotalRepetitions(exerciseName);
        int actualTime = getTotalTime(exerciseName);
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, actualSets + set);
            pstmt.setInt(2, actualReps + rep);
            pstmt.setInt(3, actualTime + timeNumber);
            pstmt.setString(4, exerciseName);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Statistics updated with success !");
            } else {
                System.out.println("No statistics found for this exercise.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

    /**
     * Delete all exercises from the table.
     */
    public void clearStatisticsTable() {
        String sql = "DELETE FROM Statistics";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int deleted = pstmt.executeUpdate();
            System.out.println(deleted + " exercises statistics deleted with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    /**
     * Get the actual number of sets done for an exercise
     * @param name The name of the target exercise
     * @return An integer representing the total number of sets for the target exercise
     */
    public int getTotalSets(String name) throws DatabaseException {
        String sql = "SELECT sets FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


    /**
     * Get the actual number of repetitions done for an exercise
     * @param name The name of the target exercise
     * @return An integer representing the total number of repetitions for the target exercise
     */
    public int getTotalRepetitions(String name) throws DatabaseException {
        String sql = "SELECT repetitions FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


    /**
     * Get the actual time passed on the exercise
     * @param name The name of the target exercise
     * @return An integer representing the total time passed on this exercise
     */
    public int getTotalTime(String name) throws DatabaseException {
        String sql = "SELECT time FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


    /**
     * Calculating the average repetitions done by a set of the target exercise
     * @param name The name of the target exercise
     * @return An integer representing the average repetitions calculated
     */
    public int averageRepsPerSet(String name) throws DatabaseException {
     int totalSets = getTotalSets(name);
     int totalReps = getTotalRepetitions(name);
     return totalReps/totalSets;
    }


    /**
     * Calculating the average time took for a set of the target exercise
     * @param name The name of the target exercise
     * @return An integer representing the average time calculated
     */
    public int averageTimePerSet(String name) throws DatabaseException {
        int totalSets = getTotalSets(name);
        int totalTime = getTotalTime(name);
        return totalTime/totalSets;
    }


    /**
     * Calculating the average time took for a repetition of the target exercise
     * @param name The name of the target exercise
     * @return An integer representing the average time calculated
     */
    public int averageTimePerRep(String name) throws DatabaseException {
        int totalTime = getTotalTime(name);
        int totalReps = getTotalRepetitions(name);
        return totalTime/totalReps;
    }

    /**
     * main function for StatisticsDatabase
     * @param args terminal arguments
     * @throws DatabaseException exception in case of incorrect database access
     */
    public static void main (String[] args) throws DatabaseException {
        StatisticDatabase stats = new StatisticDatabase();

        // [(Un)comment these method calls for tests]
        stats.updateStatistics("Test",5, 10, 20);
        System.out.println("AverageReps: " + stats.averageRepsPerSet("Test"));
        System.out.println("AverageTimeSet: " + stats.averageTimePerSet("Test"));
        System.out.println("AverageTimeRep: " + stats.averageTimePerRep("Test"));
        stats.clearStatisticsTable();

    }
}