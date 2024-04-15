package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


/**
 * Class used to manage the database and assure the singleton pattern
 */
public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;


    /**
     * Class constructor used to initialize the connection at launch and create the database tables at first launch
     */
    private DatabaseManager() {
        String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/database.db";
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        // Database tables creation
        createProgramTable();
        createExerciseTable();
        createStatisticsTable();
    }


    /**
     * Create a DatabaseManager instance or return the correct one if already existing
     * @return The database instance
     */
    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }


    public Connection getConnection() {
        return connection;
    }


    /**
     * Create the exercise table at the first connection if not existing from a previous use
     */
    public void createExerciseTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Exercises (
                 name text PRIMARY KEY,
                 muscles text[] NOT NULL,
                 description text NOT NULL,
                 difficulty text NOT NULL,
                 timer text NOT NULL,
                 time INTEGER NOT NULL,
                 sets INTEGER NOT NULL,
                 reps INTEGER NOT NULL
              
                );"""; //Fields for the table values
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * Create the program table at the first connection if not existing from a previous use
     */
    public void createProgramTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Programs (
                 name text PRIMARY KEY,
                 exercises text[] NOT NULL,
                 description text NOT NULL,
                 difficulty INTEGER NOT NULL,
                 pause INTEGER NOT NULL
                );"""; //Fields for the table values
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Create the exercise_program table to establish many-to-many relationship between Exercises and Programs
     */
    public void createExerciseProgramTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS Exercise_Program (
             exercise_name text,
             program_name text,
             FOREIGN KEY (exercise_name) REFERENCES Exercises(name),
             FOREIGN KEY (program_name) REFERENCES Programs(name),
             PRIMARY KEY (exercise_name, program_name)
            );""";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * Create the statistics table at the first connection if not existing from a previous use
     */
    public void createStatisticsTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS Statistics (
                 exercise text PRIMARY KEY,
                 sets INTEGER NOT NULL,
                 repetitions INTEGER NOT NULL,
                 time INTEGER NOT NULL
                );"""; //Fields for the table values
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}