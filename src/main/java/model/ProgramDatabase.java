package model;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;


public class ProgramDatabase {
    /**
     Class creating the programs database and interacting with it
     */

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    public ProgramDatabase() throws DatabaseException {
    }


    /**
     * Add a new program to the database with the given parameters
     *
     * @param name The name of the program
     * @param exercises A list of exercises and pauses in order
     * @param description The description on the program
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param pause The duration of the pause
     */
    public void addNewProgram(String name, String[] exercises, String description, int difficulty, int pause) throws DatabaseException {
        String sqlQuery = "INSERT INTO Programs(name, exercises, description, difficulty,pause) VALUES(?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, util.arrayToString(exercises));
            preparedStatement.setString(3, description);
            preparedStatement.setInt(4, difficulty);
            preparedStatement.setInt(5,pause);
            int created = preparedStatement.executeUpdate();
            if (created > 0) {
                System.out.println("New program added with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("A program with the same name already exists. Please use a different name for each of your programs", e);
        }
    }

    /**
     * Update an existing program in the table based on its name
     *
     * @param name The name of the program to modify
     * @param exercises A (new) list of exercises and pauses in order to change
     * @param newDescription The (new) description of the program
     * @param newDifficulty The (new) difficulty level
     * @param newPause The (new) duration of the pause
     */
    public void updateProgram(String name, String[] exercises, String newDescription, int newDifficulty, int newPause) throws DatabaseException {
        String sqlQuery = "UPDATE Programs SET exercises=?, description=?, difficulty=?, pause=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            String newMusclesStr = util.arrayToString(exercises);
            preparedStatement.setString(1, newMusclesStr);
            preparedStatement.setString(2, newDescription);
            preparedStatement.setInt(3, newDifficulty);
            preparedStatement.setInt(4,newPause);
            preparedStatement.setString(5, name);
            int updated = preparedStatement.executeUpdate();
            if (updated > 0) {
                System.out.println("Program updated with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("There is no program with the specified name. Please check and use the correct program name", e);
        }
    }


    /**
     * Delete the program from the table
     *
     * @param name The name of the program to delete
     */
    public void deleteProgram(String name) throws DatabaseException {
        String sqlQuery = "DELETE FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            int deleted = preparedStatement.executeUpdate();
            if (deleted > 0) {
                System.out.println("Program deleted with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("An error occured while trying to delete the program. Please check that the specified name is an existing program", e);
        }
    }


    /**
     * Return the description of the program with the given name
     *
     * @param name The name of the target program
     * @return A string containing the description of the program
     */
    public String getDescription(String name) throws DatabaseException {
        String sqlQuery = "SELECT description FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString("description");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new DatabaseException(e);
        }
    }

    /**
     * Get all the names of programs present in the table
     *
     * @return An array of strings representing every program name
     */
    public String[] getAllProgramNames() throws DatabaseException {
        String sqlQuery = "SELECT name FROM Programs";
        List<String> programList = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                programList.add(resultSet.getString("name"));
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
        return programList.toArray(new String[0]);
    }


    /**
     * Return the exercises of the program with the given name
     *
     * @param name The name of the target program
     * @return An array of strings representing the exercises and the pauses
     */
    public String[] getExercises(String name) throws DatabaseException {
        String sqlQuery = "SELECT exercises FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            throw new DatabaseException(e);
        }
    }


    /**
     * Retrieves a program from the database based on its name.
     *
     * @param programName The name of the program to retrieve.
     * @return The Program object representing the program with the specified name.
     * @throws DatabaseException If an error occurs while accessing the database.
     */
    public Program getProgramByName(String programName) throws DatabaseException {
        String sqlQuery = "SELECT * FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, programName);
            try (ResultSet rs = preparedStatement.executeQuery()) {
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
                    program.setExerciseListNames(exerciseList);
                    return program;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting program by name: " + e.getMessage());
        }
        return null; // If no program found with the given name
    }
}