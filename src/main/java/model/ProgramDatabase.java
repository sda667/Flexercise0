package model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Arrays;


public class ProgramDatabase {
    /**
     Class creating the programs database and interacting with it
     */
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


    public void createProgramTable() {
        /**
        Create the program table if not already existing
        */
        String sql = """
                CREATE TABLE IF NOT EXISTS Programs (
                 name text PRIMARY KEY,
                 exercises text[] NOT NULL,
                 description text NOT NULL,
                 difficulty INTEGER NOT NULL
                );"""; //Fields for the table values
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    public void addNewProgram(String name, String[] exercises, String description, int difficulty) {
        /**
         * Add a new program to the database with the given parameters
         *
         * @param name The name of the program
         * @param exercises A list of exercises and pauses in order
         * @param description The description on the program
         * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
         */
        String sql = "INSERT INTO Programs(name, exercises, description, difficulty) VALUES(?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, util.arrayToString(exercises));
            pstmt.setString(3, description);
            pstmt.setInt(4, difficulty);
            int created = pstmt.executeUpdate();
            if (created > 0) {
                System.out.println("New program added with success !");
            } else {
                System.out.println("A program with the same name already exists.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public void updateProgram(String name, String[] exercises, String newDescription, int newDifficulty) {
        /**
         * Update an existing exercise in the table based on its name
         *
         * @param name The name of the program to modify
         * @param exercises A (new) list of exercises and pauses in order to change (or unchanged)
         * @param newDescription The (new) description on the program
         * @param newDifficulty The (new) difficulty level
         */
        String sql = "UPDATE Programs SET exercises=?, description=?, difficulty=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String newMusclesStr = util.arrayToString(exercises);
            pstmt.setString(1, newMusclesStr);
            pstmt.setString(2, newDescription);
            pstmt.setInt(3, newDifficulty);
            pstmt.setString(4, name);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Program updated with success !");
            } else {
                System.out.println("No program found with the specified name.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public void deleteProgram(String name) {
        /**
         * Delete the program from the table
         *
         * @param name The name of the program to delete
         */
        String sql = "DELETE FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) {
                System.out.println("Program deleted with success !");
            } else {
                System.out.println("No program found with the specified name.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public String getDescription(String name) {
        /**
         * Return the description of the program with the given name
         *
         * @param name The name of the target program
         * @return A string containing the description of the program
         */
        String sql = "SELECT description FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString("description");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }


    public String[] getExercises(String name) {
        /**
         * Return the exercises of the program with the given name
         *
         * @param name The name of the target program
         * @return An array of strings representing the exercises and the pauses
         */
        String sql = "SELECT exercises FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }


    public static void main (String[] args) {
        ProgramDatabase db = new ProgramDatabase();
        // Always use these statements
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Exercise 1", "Pause1", "Exercise2", "Pause2"};

        // [(Un)comment these method calls for tests]
        db.addNewProgram("Test", exercises, "Test Program", 1);
        db.updateProgram("Test", exercises, "Update Program", 0);
        System.out.println("All Exercises: " + Arrays.toString(db.getExercises("Test")));
        System.out.println("Description: " + db.getDescription("Test"));
        db.deleteProgram("Test");
    }
}