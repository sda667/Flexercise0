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


}