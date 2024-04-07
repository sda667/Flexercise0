package model;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class StatisticDatabase {
    /**
     Class creating the statistics database and interacting with it
     */

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    public void updateStatistics(String exerciseName, int rep,  int time) {
        /**
         * Update an existing program in the table based on its name
         *
         * @param name The name of the program to modify
         * @param exercises A (new) list of exercises and pauses in order to change
         * @param newDescription The (new) description of the program
         * @param newDifficulty The (new) difficulty level
         */
        String sql = "UPDATE Statistics SET repetitions=?, time=? WHERE name=?";
        int actualReps = 0;
        int actualTime = 0;
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, actualReps + rep);
            pstmt.setInt(2, actualTime + time);
            pstmt.setString(3, exerciseName);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Statistics updated with success !");
            } else {
                System.out.println("No statistics found for this exercise.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

}