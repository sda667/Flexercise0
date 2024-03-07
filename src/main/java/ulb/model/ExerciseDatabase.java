package ulb.model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Arrays;

public class ExerciseDatabase {
    /**
     *
    Class creating the exercises database and interacting with it
     */
    String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/exercises.db";

    private void connect() {
        /*
        Connect to the database
         */
        try {
            DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    private String arrayToString(String[] array) {
        /*
        @input array of strings
        @return a string with the values of the array separated by a comma
         */
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append(array[i]);
        }
        return builder.toString();
    }
    public void createExerciseTable() {
        /*
        @Create the exercise table if not already existing
         */
        String sql = """
                CREATE TABLE IF NOT EXISTS Exercises (
                 name text PRIMARY KEY,
                 muscles text[] NOT NULL,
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

    public void addNewExercise(String name, String[] muscles, String description, String difficulty) {
        /*
        @input name of the exercise, muscles, description and difficulty
        @add a new exercise to the table
         */
        String sql = "INSERT INTO Exercises(name, muscles, description, difficulty) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            String musclesStr = arrayToString(muscles);
            pstmt.setString(2, musclesStr);
            pstmt.setString(3, description);
            pstmt.setString(4, difficulty);
            pstmt.executeUpdate();
            System.out.println("New exercise added with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

    public void deleteExercise(String name) {
        /*
        @input name of the exercise
        @delete the exercise from the table
         */
        String sql = "DELETE FROM Exercises WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.executeUpdate();
            System.out.println("Exercise deleted with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

    public String[] getExerciseMuscles(String name) {
        /*
        @input name of the exercise
        @return the muscles of the exercise
         */
        String sql = "SELECT muscles FROM Exercises WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }

    public String getExerciseDescription(String name) {
        /*
        @input name of the exercise
        @return the description of the exercise
         */
        String sql = "SELECT description FROM Exercises WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }


    public String[] getAllExercises() {
        /*
        @return all the exercises from the table
         */
        String sql = "SELECT name FROM Exercises";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }

    public String[] getAllMuscles() {
        /*
        @return all the muscles from the table
         */
        String sql = "SELECT muscles FROM Exercises";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }

    public static void main (String[] args) {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        String[] muscles = {"biceps", "triceps"};
        app.addNewExercise("Pop",muscles, "10 répétitions mains au niveau des épaules", "Facile");
        System.out.println(Arrays.toString(app.getAllMuscles()));
        //app.deleteExercise("Po");

    }
}