package model.database;
import controller.DatabaseException;

import java.sql.*;


/**
 * Class used to manage the database and assure the singleton pattern
 */
public class DatabaseManager {
    private static DatabaseManager instance;
    private final Connection connection;

    /**
     * Class constructor used to initialize the connection at launch and create the database tables at first launch
     * @throws DatabaseException Exception in case of incorrect database access
     */
    private DatabaseManager() throws DatabaseException {
        String url = "jdbc:sqlite:src/main/resources/database.db";
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new DatabaseException("DatabaseManager constructor error", e);
        }

        createProgramTable();
        createExerciseTable();
        createStatisticsTable();
        createMusicTable();
        createPlaylistTable();
    }


    /**
     * Create a DatabaseManager instance or return the correct one if already existing
     * @throws DatabaseException Exception in case of incorrect database access
     * @return The database instance
     */
    public static DatabaseManager getInstance() throws DatabaseException {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Getter for the private connection
     * @return The connection object
     */
    public Connection getConnection() {
        return connection;
    }

    /**
     * Create the exercise table at the first connection if not existing from a previous use
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void createExerciseTable() throws DatabaseException {
        String sqlQuery = """
                CREATE TABLE IF NOT EXISTS Exercises (
                 name text PRIMARY KEY,
                 muscles text[] NOT NULL,
                 description text NOT NULL,
                 difficulty text NOT NULL,
                 timer text NOT NULL,
                 time INTEGER NOT NULL,
                 sets INTEGER NOT NULL,
                 reps INTEGER NOT NULL,
                 image BLOB NOT NULL
                );""";
        try (Statement statement = connection.createStatement()) {
            statement.execute(sqlQuery);
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred during the creation of the exercise table", e);
        }
    }

    /**
     * Create the program table at the first connection if not existing from a previous use
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void createProgramTable() throws DatabaseException {
        String sqlQuery = """
                CREATE TABLE IF NOT EXISTS Programs (
                 name text PRIMARY KEY,
                 exercises text[] NOT NULL,
                 description text NOT NULL,
                 difficulty INTEGER NOT NULL,
                 pause INTEGER NOT NULL
                );""";
        try (Statement statement = connection.createStatement()) {
            statement.execute(sqlQuery);
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred during the creation of the program table", e);
        }
    }

    /**
     * Create the statistics table at the first connection if not existing from a previous use
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void createStatisticsTable() throws DatabaseException {
        String sqlQuery = """
                CREATE TABLE IF NOT EXISTS Statistics (
                 exercise text PRIMARY KEY,
                 sets INTEGER NOT NULL,
                 repetitions INTEGER NOT NULL,
                 time INTEGER NOT NULL
                );""";
        try (Statement statement = connection.createStatement()) {
            statement.execute(sqlQuery);
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred during the creation of the statistics table", e);
        }
    }
    /**
     * Creates the Music table upon first connection if it does not already exist.
     * The Music table contains the following columns: name (primary key), artist, image, and music.
     *
     * @throws DatabaseException if a SQL error occurs during the creation of the table.
     */
    private void createMusicTable() throws DatabaseException {
        String sql = "CREATE TABLE IF NOT EXISTS Music (" +
                "name TEXT PRIMARY KEY," +
                "artist TEXT NOT NULL," +
                "image BLOB," +
                "music BLOB NOT NULL);";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.execute();
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred during the creation of the Music table", e);
        }
    }
    private void createPlaylistTable() throws DatabaseException {
        String sql = "CREATE TABLE IF NOT EXISTS Playlists (" +
                "playlistName TEXT PRIMARY KEY," +
                "songNames TEXT);";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.execute();
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred during the creation of the Playlist table", e);
        }
    }

}