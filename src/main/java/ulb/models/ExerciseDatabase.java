package ulb.models;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class ExerciseDatabase {
    /*
    Class creating the exercises database and interacting with it
     */
    String url = "jdbc:sqlite:src/main/resources/ulb/exercises.db";

    private void connect() {
        // Connecting to the existing database or creating it if not created yet
        try {
            DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createExerciseTable() {
        /*
        Create the exercise table if not already existing
         */
        String sql = """
                CREATE TABLE IF NOT EXISTS Exercises (
                 name text PRIMARY KEY,
                 description text NOT NULL,
                 difficulty text NOT NULL
                );"""; //Fields for the table values
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void addNewExercise(String name, String description, String difficulty) {
        /*
        Add a new exercise to the table with his values (name, description and difficulty)
         */
        String sql = "INSERT INTO Exercises(name, description, difficulty) VALUES(?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, description);
            pstmt.setString(3, difficulty);
            pstmt.executeUpdate();
            System.out.println("New exercise added with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public static void main (String[] args) {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        app.addNewExercise("Po","10 répétitions mains au niveau des épaules", "Facile");
    }
}