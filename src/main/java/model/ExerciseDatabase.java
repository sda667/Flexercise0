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
    String url = "jdbc:sqlite:src/main/resources/database.db";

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


    public void createExerciseTable() {
        /**
        Create the exercise table if not already existing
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
        /**
         * Add a new program to the database with the given parameters
         *
         * @param name The name of the program
         * @param muscles A list of the muscles used for this exercise
         * @param description The description on the program
         * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
         */
        String sql = "INSERT INTO Exercises(name, muscles, description, difficulty) VALUES(?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            String musclesStr = util.arrayToString(muscles);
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
        /**
         * Update an existing exercise in the table based on its name
         *
         * @param name The name of the program to modify
         * @param newMuscles A (new) list of the muscles used
         * @param newDescription The (new) description of the exercise
         * @param newDifficulty The (new) difficulty level
         */
        String sql = "UPDATE Exercises SET muscles=?, description=?, difficulty=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String newMusclesStr = util.arrayToString(newMuscles);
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
        /**
         * Delete the exercise from the table
         *
         * @param name The name of the exercise to delete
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
        /**
         * Get the muscles used in the exercise
         *
         * @param name The name of the target exercise
         * @return An array of strings representing the muscles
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
        /**
         * Get the description of the exercise
         *
         * @param name The name of the target exercise
         * @return A string containing the description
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
        /**
         * Get all the exercises present in the table
         *
         * @return An array of strings representing every exercise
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
        /**
         * Get all the muscles present in the table
         *
         * @return An array of strings representing every muscle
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
        app.addNewExercise("Test", muscles, "Test Exercise", "Alpha");
        app.updateExercise("Test", muscles, "Update Exercise", "Beta");
        System.out.println("All Exercises: " + Arrays.toString(app.getAllExercises()));
        System.out.println("Get Muscle: " + Arrays.toString(app.getExerciseMuscles("Test")));
        System.out.println("All Muscles: " + Arrays.toString(app.getAllMuscles()));
        app.deleteExercise("Test");
    }
}