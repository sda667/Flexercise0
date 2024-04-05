package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;


    private DatabaseManager() {
        String url = "jdbc:sqlite:src/main/resources/database.db";
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        createProgramTable();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    public void createProgramTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Programs (
                 name text PRIMARY KEY,
                 exercises text[] NOT NULL,
                 description text NOT NULL,
                 difficulty INTEGER NOT NULL
                );"""; //Fields for the table values
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}

