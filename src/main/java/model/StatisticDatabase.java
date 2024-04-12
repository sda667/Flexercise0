package model;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;


public class StatisticDatabase {
    /**
     Class creating the statistics database and interacting with it
     */

    private final Connection connection = DatabaseManager.getInstance().getConnection();


    public void updateStatistics(String exerciseName,int set, int rep,  int timeNumber) throws DatabaseException {
        /**
         * Update an existing program in the table based on its name
         *
         * @param name The name of the program to modify
         * @param exercises A (new) list of exercises and pauses in order to change
         * @param newDescription The (new) description of the program
         * @param newDifficulty The (new) difficulty level
         */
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

    public void clearStatisticsTable() {
        /**
         * Delete all exercises from the table.
         */
        String sql = "DELETE FROM Statistics";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int deleted = pstmt.executeUpdate();
            System.out.println(deleted + " exercises statistics deleted with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public int getTotalSets(String name) throws DatabaseException {
        /**
         * Get the actual number of sets done for an exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the total number of sets for the target exercise
         */
        String sql = "SELECT sets FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

    public int getTotalRepetitions(String name) throws DatabaseException {
        /**
         * Get the actual number of repetitions done for an exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the total number of repetitions for the target exercise
         */
        String sql = "SELECT repetitions FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


    public int getTotalTime(String name) throws DatabaseException {
        /**
         * Get the actual time passed on the exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the total time passed on this exercise
         */
        String sql = "SELECT time FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


    public int averageRepsPerSet(String name) throws DatabaseException {
     /**
      * Calculating the average repetitions done by a set of the target exercise
      *
      * @param name The name of the target exercise
      * @return An integer representing the average repetitions calculated
      */
     int totalSets = getTotalSets(name);
     int totalReps = getTotalRepetitions(name);
     return totalReps/totalSets;
    }


    public int averageTimePerSet(String name) throws DatabaseException {
        /**
         * Calculating the average time took for a set of the target exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the average time calculated
         */
        int totalSets = getTotalSets(name);
        int totalTime = getTotalTime(name);
        return totalTime/totalSets;
    }


    public int averageTimePerRep(String name) throws DatabaseException {
        /**
         * Calculating the average time took for a repetition of the target exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the average time calculated
         */
        int totalTime = getTotalTime(name);
        int totalReps = getTotalRepetitions(name);
        return totalTime/totalReps;
    }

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