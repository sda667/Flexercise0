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
     **/
    String url = "jdbc:sqlite:src/main/resources/programs.db";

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
        /*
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
        /*
        Add a new program to the table
        */
        String sql = "INSERT INTO Programs(name, exercises, description, difficulty) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, arrayToString(exercises));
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
        /*
        Update an existing exercise in the table based on its name
        */
        String sql = "UPDATE Programs SET exercises=?, description=?, difficulty=? WHERE name=?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String newMusclesStr = arrayToString(exercises);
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
        /*
        Delete the program from the table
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
        /*
        Return the description of the program with the given name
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
        /*
        Return the exercises of the program with the given name
         */
        String sql = "SELECT exercises FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString("exercises").split(",");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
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

    public static void main (String[] args) {
        ProgramDatabase db = new ProgramDatabase();
        // Always use these statements
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Push up x10", "Pause 30", "Curls x10", "Pause 60"};

        // [(Un)comment these method calls for tests]
        db.addNewProgram("Test", exercises, "Test Program", 1);
        db.updateProgram("Test", exercises, "Update Done", 0);
        db.deleteProgram("Test");
    }
}

