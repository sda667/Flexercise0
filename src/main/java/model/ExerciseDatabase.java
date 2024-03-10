package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Arrays;

public class ExerciseDatabase {
    /**
     Class creating the exercises database and interacting with it
     **/
    String url = "jdbc:sqlite:src/main/resources/exercises.db";

    public void connect() {
        /*
        Connect to the database or creating it if not already done
         */
        try {
            DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    private String arrayToString(String[] array) {
        /*
        Return a string with the values of the array separated by a comma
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
        Add a new exercise to the table
        */
        String sql = "INSERT INTO Exercises(name, muscles, description, difficulty) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            String musclesStr = arrayToString(muscles);
            pstmt.setString(2, musclesStr);
            pstmt.setString(3, description);
            pstmt.setString(4, difficulty);
            int created = pstmt.executeUpdate();
            if (created > 0) {
                System.out.println("New exercise added with success !");
            } else {
                System.out.println("An exercise with the same name already exists.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

    public void updateExercise(String name, String[] newMuscles, String newDescription, String newDifficulty) {
        /*
        Update an existing exercise in the table based on its name
        */
        String sql = "UPDATE Exercises SET muscles=?, description=?, difficulty=? WHERE name=?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String newMusclesStr = arrayToString(newMuscles);
            pstmt.setString(1, newMusclesStr);
            pstmt.setString(2, newDescription);
            pstmt.setString(3, newDifficulty);
            pstmt.setString(4, name);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Exercise updated with success !");
            } else {
                System.out.println("No exercise found with the specified name.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

    public void deleteExercise(String name) {
        /*
        Delete the exercise from the table
         */
        String sql = "DELETE FROM Exercises WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) {
                System.out.println("Exercise deleted with success !");
            } else {
                System.out.println("No exercise found with the specified name.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public String[] getExerciseMuscles(String name) {
        /*
        Get the muscles used while a given exercise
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
        Get a specific exercise description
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
        Return all the exercises present in the table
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
        Return all the muscles stocked in the table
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
        // Always use these statements
        app.connect();
        app.createExerciseTable();
        String[] muscles = {"Muscle1", "Muscle2", "Muscle3"};

        // [(Un)comment these method calls for tests]
        //app.addNewExercise("Test", muscles, "Test Exercise", "Alpha");
        //app.updateExercise("Test", muscles, "Update Done", "Beta");
        //app.deleteExercise("Test");
    }
}