package model;

import controller.DatabaseException;
import model.database.StatisticDatabase;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * This class is used to test the functionality of the StatisticDatabase class.
 */
class StatisticDatabaseTest {

    private StatisticDatabase statisticDatabase;

    private Connection connection;

    private final String url = "jdbc:sqlite:src/main/resources/database.db";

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
        statisticDatabase = new StatisticDatabase();
    }
    @AfterAll
    static void finishTests() throws DatabaseException {
        StatisticDatabase statisticDB = new StatisticDatabase();
        statisticDB.clearStatisticsTable();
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