package model;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ProgramDatabase {
    /**
     Class creating the programs database and interacting with it
     */

    private final Connection connection = DatabaseManager.getInstance().getConnection();


    public void addNewProgram(String name, String[] exercises, String description, int difficulty, int pause) throws DatabaseException {
        /**
         * Add a new program to the database with the given parameters
         *
         * @param name The name of the program
         * @param exercises A list of exercises and pauses in order
         * @param description The description on the program
         * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
         */
        String sql = "INSERT INTO Programs(name, exercises, description, difficulty,pause) VALUES(?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, util.arrayToString(exercises));
            pstmt.setString(3, description);
            pstmt.setInt(4, difficulty);
            pstmt.setInt(5,pause);
            int created = pstmt.executeUpdate();
            if (created > 0) {
                System.out.println("New program added with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("A program with the same name already exists. Please use a different name for each of your programs", e);
        }
    }


    public void updateProgram(String name, String[] exercises, String newDescription, int newDifficulty, int newPause) throws DatabaseException {
        /**
         * Update an existing program in the table based on its name
         *
         * @param name The name of the program to modify
         * @param exercises A (new) list of exercises and pauses in order to change
         * @param newDescription The (new) description of the program
         * @param newDifficulty The (new) difficulty level
         */
        String sql = "UPDATE Programs SET exercises=?, description=?, difficulty=?, pause=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String newMusclesStr = util.arrayToString(exercises);
            pstmt.setString(1, newMusclesStr);
            pstmt.setString(2, newDescription);
            pstmt.setInt(3, newDifficulty);
            pstmt.setInt(4,newPause);
            pstmt.setString(5, name);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Program updated with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("There is no program with the specified name. Please check and use the correct program name", e);
        }
    }


    public void deleteProgram(String name) throws DatabaseException {
        /**
         * Delete the program from the table
         *
         * @param name The name of the program to delete
         */
        String sql = "DELETE FROM Programs WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) {
                System.out.println("Program deleted with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("An error occured while trying to delete the program. Please check that the specified name is an existing program", e);
        }
    }

    public void clearProgramTable() {
        /**
         * Delete all exercises from the table.
         */
        String sql = "DELETE FROM Programs";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int deleted = pstmt.executeUpdate();
            System.out.println(deleted + " programs deleted with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }


    public String getDescription(String name) throws DatabaseException {
        /**
         * Return the description of the program with the given name
         *
         * @param name The name of the target program
         * @return A string containing the description of the program
         */
        String sql = "SELECT description FROM Programs WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString("description");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new DatabaseException(e);
        }
    }

    /**
     * Get all the programs present in the table
     *
     * @return An array of strings representing every program
     */
    public String[] getAllPrograms() throws DatabaseException {
        String sql = "SELECT name FROM Programs";
        List<String> programList = new ArrayList<>();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstmt.executeQuery();
            while (resultSet.next()) {
                programList.add(resultSet.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
        return programList.toArray(new String[0]);
    }


    public String[] getExercises(String name) throws DatabaseException {
        /**
         * Return the exercises of the program with the given name
         *
         * @param name The name of the target program
         * @return An array of strings representing the exercises and the pauses
         */
        String sql = "SELECT exercises FROM Programs WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new DatabaseException(e);
        }
    }



    public static void main (String[] args) throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1", "Pause1", "Exercise2", "Pause2"};
//
//        // [(Un)comment these method calls for tests]
        //db.addNewProgram("Test", exercises, "Test Program", 1,10);
//        db.updateProgram("Test", exercises, "Update Program", 0,10);
//        System.out.println("All Exercises: " + Arrays.toString(db.getExercises("Test")));
//        System.out.println("Description: " + db.getDescription("Test"));
        //db.clearProgramTable();

        String[] description = db.getExercises("Test");

        for(String p:description)
            System.out.println(p);



    }

    public Program getProgramByName(String programName) throws DatabaseException {
        /**
         * Retrieves a program from the database based on its name.
         *
         * @param programName The name of the program to retrieve.
         * @return The Program object representing the program with the specified name.
         * @throws DatabaseException If an error occurs while accessing the database.
         */
        String sql = "SELECT * FROM Programs WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, programName);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    String description = rs.getString("description");
                    int difficulty = rs.getInt("difficulty");
                    int pause = rs.getInt("pause");
                    String exercisesStr = rs.getString("exercises");
                    String[] exerciseArray = exercisesStr.split(","); // Split the string into an array
                    // Convert array to String[]
                    String[] exerciseList = exerciseArray.clone();

                    Program program = new Program(name, description, difficulty, pause);
                    program.setExerciseList(exerciseList);
                    return program;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting program by name: " + e.getMessage());
        }
        return null; // If no program found with the given name
    }


}