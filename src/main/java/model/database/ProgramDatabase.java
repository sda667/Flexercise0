package model.database;
import controller.DatabaseException;
import model.ArrayUtil;
import model.Program;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;


/**
 * Class used to manage the programs database
 */
public class ProgramDatabase {
    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public ProgramDatabase() throws DatabaseException {
        //Public default constructor
    }
    private final Connection connection = DatabaseManager.getInstance().getConnection();


    /**
     * Add a new program to the database with the given parameters
     * @param name The name of the program
     * @param exercises A list of exercises and pauses in order
     * @param description The description on the program
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param pause The duration of the pause
     * @throws DatabaseException Exception in case of incorrect database access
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
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("A program with the same name already exists. Please use a different name for each of your programs", e);
        }
    }

    /**
     * Update an existing program in the table based on its name
     * @param name The name of the program to modify
     * @param exercises A (new) list of exercises and pauses in order to change
     * @param newDescription The (new) description of the program
     * @param newDifficulty The (new) difficulty level
     * @param newPause The (new) duration of the pause
     * @throws DatabaseException Exception in case of incorrect database access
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
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("There is no program with the specified name. Please check and use the correct program name", e);
        }
    }

    /**
     * Delete the program from the table
     * @param name The name of the program to delete
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void deleteProgram(String name) throws DatabaseException {
        String sqlQuery = "DELETE FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred while trying to delete the program. Please check that the specified name is an existing program", e);
        }
    }

    /**
     * Return the description of the program with the given name
     * @param name The name of the target program
     * @return A string containing the description of the program
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String getDescription(String name) throws DatabaseException {
        String sqlQuery = "SELECT description FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString("description");
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get all the names of programs present in the table
     * @return An array of strings representing every program name
     * @throws DatabaseException Exception in case of incorrect database access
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
            throw new DatabaseException(e);
        }
        return programList.toArray(new String[0]);
    }

    /**
     * Return the exercises of the program with the given name
     * @param name The name of the target program
     * @return An array of strings representing the exercises and the pauses
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getExercises(String name) throws DatabaseException {
        String sqlQuery = "SELECT exercises FROM Programs WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }


    /**
     * Retrieves a program from the database based on its name.
     * @param programName The name of the program to retrieve.
     * @return The Program object representing the program with the specified name.
     * @throws DatabaseException Exception in case of incorrect database access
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

    /**
     * Delete all programs from the table.
     */
    public void clearProgramTable() throws DatabaseException {
        String sql = "DELETE FROM Programs";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException(e.getMessage());
        }
    }
}