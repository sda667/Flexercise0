package model;

import controller.DatabaseException;
import model.database.StatisticDatabase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * This class is used to test the functionality of the StatisticDatabase class.
 */
class StatisticDatabaseTest {

    /**
     * Instance of the StatisticDatabase class that is being tested.
     */
    private StatisticDatabase statisticDatabase;

    /**
     * Connection to the SQLite database.
     */
    private Connection connection;

    /**
     * URL of the SQLite database.
     */
    private String url = "jdbc:sqlite:src/main/resources/database.db";

    /**
     * This method is executed before each test. It sets up a connection to the SQLite database,
     * creates the STATISTICS table if it does not exist, and inserts a row of test data into the table.
     * It also initializes the StatisticDatabase instance.
     *
     * @throws SQLException if a database access error occurs
     * @throws DatabaseException if an error occurs in the StatisticDatabase class
     */
    @BeforeEach
    void setUp() throws SQLException, DatabaseException {
        connection = DriverManager.getConnection(url);
        try (Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS STATISTICS (sets INT, repetitions INT, time INT, exercise VARCHAR(255))");
            statement.execute("INSERT INTO STATISTICS (sets, repetitions, time, exercise) VALUES (0, 0, 0, 'exercise')");
        }

        statisticDatabase = new StatisticDatabase();
    }

    /**
     * This test checks the updateStatistics method of the StatisticDatabase class.
     * It asserts that no exception is thrown when the method is called.
     */
    @Test
    void testUpdateStatistics() {
        assertDoesNotThrow(() -> {
            statisticDatabase.updateStatistics("exercise", 1, 1, 1);
        });
    }
}