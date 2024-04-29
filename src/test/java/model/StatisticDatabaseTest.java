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

class StatisticDatabaseTest {

    private StatisticDatabase statisticDatabase;
    private Connection connection;
    private String url = "jdbc:sqlite:src/main/resources/database.db";

    @BeforeEach
    void setUp() throws SQLException, DatabaseException {
        connection = DriverManager.getConnection(url);
        try (Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS STATISTICS (sets INT, repetitions INT, time INT, exercise VARCHAR(255))");
            statement.execute("INSERT INTO STATISTICS (sets, repetitions, time, exercise) VALUES (0, 0, 0, 'exercise')");
        }

        statisticDatabase = new StatisticDatabase();
    }

    @Test
    void testUpdateStatistics() {
        assertDoesNotThrow(() -> {
            statisticDatabase.updateStatistics("exercise", 1, 1, 1);
        });
    }
}