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
        createExerciseTable();
        createStatisticsTable();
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


    public void createExerciseTable() {
        /**
         Create the exercise table at the first connection if not existing from a previous use
         */
        String sql = """
                CREATE TABLE IF NOT EXISTS Exercises (
                 name text PRIMARY KEY,
                 muscles text[] NOT NULL,
                 description text NOT NULL,
                 difficulty text NOT NULL,
                 timer BOOLEAN NOT NULL,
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


    public void createProgramTable() {
        /**
         Create the program table at the first connection if not existing from a previous use
         */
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

    public void createExerciseProgramTable() {
        /**
         * Create the exercise_program table to establish many-to-many relationship between Exercises and Programs
         */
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


    public void createStatisticsTable() {
        /**
         Create the statistics table at the first connection if not existing from a previous use
         */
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