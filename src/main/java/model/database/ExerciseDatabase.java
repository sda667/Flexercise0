package model.database;

import controller.DatabaseException;
import model.ArrayUtil;
import model.Exercise;
import model.ExerciseDetails;
import org.jetbrains.annotations.NotNull;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;


/**
 Class creating the exercises database and interacting with it
 **/
public class ExerciseDatabase {

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    //Avoid string duplication
    static final String MUSCLES = "muscles";
    static final String NAME = "name";

    /**
     * Default empty constructor to allow the class to throws database exceptions
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public ExerciseDatabase() throws DatabaseException {
        //Public default constructor
    }

    /**
     * Execute the sql query prepared previously
     * @param name The name of the exercise
     * @param muscles A list of the muscles used for this exercise
     * @param description The description on the exercise
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param exerciseDetails sets reps timer and has timer of an exercise
     * @param image The image for the exercise in the form of an array of bytes
     * @param util An instance of arrayUtil to convert the list in a string
     * @param preparedStatement The previously prepared statement
     * @return The result of the sql query execution
     * @throws SQLException Exception in case of a sql error
     */
    public int prepareStatement(String name, String[] muscles, String description, String difficulty, @NotNull ExerciseDetails exerciseDetails, byte[] image, ArrayUtil util, PreparedStatement preparedStatement) throws SQLException {
        preparedStatement.setString(1, name);
        String musclesStr = util.arrayToString(muscles);
        preparedStatement.setString(2, musclesStr);
        preparedStatement.setString(3, description);
        preparedStatement.setString(4, difficulty);
        preparedStatement.setString(5, String.valueOf(exerciseDetails.getHasTimer()));
        preparedStatement.setString(6, String.valueOf(exerciseDetails.getTime()));
        preparedStatement.setString(7, String.valueOf(exerciseDetails.getSets()));
        preparedStatement.setString(8, String.valueOf(exerciseDetails.getReps()));
        preparedStatement.setBytes(9, image);
        return preparedStatement.executeUpdate();
    }

    /**
     * Add the first exercise to the database to get a muscle list suggestion
     * @param name The name of the exercise
     * @param muscles A list of the muscles used for this exercise
     * @param description The description on the exercise
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param exerciseDetails sets reps timer and has timer of an exercise
     * @param image The image for the exercise in the form of an array of bytes
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,ExerciseDetails exerciseDetails,byte[] image) throws DatabaseException {
        String sqlQuery = "INSERT INTO Exercises(name,muscles,description,difficulty,timer,time,sets,reps,image) VALUES(?,?,?,?,?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            int created = prepareStatement(name, muscles, description, difficulty, exerciseDetails, image, util, preparedStatement);
            if (created > 0) {
                addExerciseToStatistics(name);
            }
        } catch (SQLException e) {
            // If the exercise already exists, we don't want to add it again
        }
    }

    /**
     * Add a new program to the database with the given parameters
     * @param name The name of the exercise
     * @param muscles A list of the muscles used for this exercise
     * @param description The description on the exercise
     * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
     * @param exerciseDetails sets reps timer and has timer of an exercise
     * @param image The image for the exercise in the form of an array of bytes
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void addNewExercise(String name, String[] muscles, String description, String difficulty,ExerciseDetails exerciseDetails, byte[] image) throws DatabaseException {
        String sqlQuery = "INSERT INTO Exercises(name,muscles,description,difficulty,timer,time,sets,reps,image) VALUES(?,?,?,?,?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            int created = prepareStatement(name, muscles, description, difficulty, exerciseDetails, image, util, preparedStatement);
            if (created > 0) {
                addExerciseToStatistics(name);
            }
        } catch (SQLException e) {
            throw new DatabaseException("An exercise with the same name already exists. Please use a different name for each of your exercises", e);
        }
    }

    /**
     * @param name The name of the exercise to add
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void addExerciseToStatistics(String name) throws DatabaseException {
        String sqlQuery = "INSERT INTO Statistics(exercise, sets, repetitions, time) VALUES(?,?,?,?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)){
            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, 0);
            preparedStatement.setInt(3, 0);
            preparedStatement.setInt(4, 0);
            preparedStatement.executeUpdate();
        } catch (SQLException e){
            throw new DatabaseException(e);
        }
    }

    /**
     * Update an existing exercise in the table based on its name
     * @param name The name of the exercise to modify
     * @param newMuscles A (new) list of the muscles used
     * @param newDescription The (new) description of the exercise
     * @param newDifficulty The (new) difficulty level
     * @param newExerciseDetails The (new) sets reps timer and has timer of an exercise
     * @param newImage The image for the exercise in the form of an array of bytes
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void updateExercise(String name, String[] newMuscles, String newDescription, String newDifficulty, @NotNull ExerciseDetails newExerciseDetails, byte[] newImage) throws DatabaseException {
        String sqlQuery = "UPDATE Exercises SET muscles=?, description=?, difficulty=?, timer=?, time=?, sets=?, reps=?, image=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            String newMusclesStr = util.arrayToString(newMuscles);
            preparedStatement.setString(1, newMusclesStr);
            preparedStatement.setString(2, newDescription);
            preparedStatement.setString(3, newDifficulty);
            preparedStatement.setString(4, String.valueOf(newExerciseDetails.getHasTimer()));
            preparedStatement.setString(5, String.valueOf(newExerciseDetails.getTime()));
            preparedStatement.setString(6, String.valueOf(newExerciseDetails.getSets()));
            preparedStatement.setString(7, String.valueOf(newExerciseDetails.getReps()));
            preparedStatement.setBytes(8, newImage);
            preparedStatement.setString(9, name);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("There is no exercise with the specified name. Please check and use the correct exercise name", e);
        }
    }

    /**
     * Delete the exercise from the table
     * @param name The name of the exercise to delete
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void deleteExercise(String name) throws DatabaseException {
        String sqlQuery = "DELETE FROM Exercises WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            int deleted = preparedStatement.executeUpdate();
            if (deleted > 0) {
                deleteFromStatistic(name);
            }
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred while trying to delete the exercise. Please check that the specified name is an existing exercise", e);
        }
    }

    /**
     * Delete the exercise from the statistic table
     * @param name The name of the exercise to delete
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public void deleteFromStatistic(String name) throws DatabaseException {
        String sqlQuery = "DELETE FROM Statistics WHERE exercise = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("An error occurred while trying to delete the exercise statistics. Please check that the specified name is/was an existing exercise", e);
        }
    }

    /**
     * Get a list of the exercises in the database
     * @return An array list of exercises
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public List<Exercise> getExercises() throws DatabaseException {
        List<Exercise> exercises = new ArrayList<>();
        String sqlQuery = "SELECT name, description, difficulty, muscles, timer, time, sets, reps, image FROM Exercises";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String exerciseName = resultSet.getString(NAME);
                String description = resultSet.getString("description");
                String difficulty = resultSet.getString("difficulty");
                List<String> muscles = Arrays.asList(resultSet.getString(MUSCLES).split(","));
                boolean timer = resultSet.getBoolean("timer");
                int time = resultSet.getInt("time");
                int sets = resultSet.getInt("sets");
                int reps = resultSet.getInt("reps");
                ExerciseDetails exerciseDetails = new ExerciseDetails(timer,time,sets,reps);
                byte[] image = resultSet.getBytes("image");

                Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, exerciseDetails,image);
                exercises.add(exercise);
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return exercises;
    }

    /**
     * Get the muscles used in the exercise
     * @param name The name of the target exercise
     * @return An array of strings representing the muscles
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getExerciseMuscles(String name) throws DatabaseException {
        String sqlQuery = "SELECT muscles FROM Exercises WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get the description of the exercise
     * @param name The name of the target exercise
     * @return A string containing the description
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String getExerciseDescription(String name) throws DatabaseException {
        String sqlQuery = "SELECT description FROM Exercises WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, name);
            return preparedStatement.executeQuery().getString(1);
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
    }

    /**
     * Get all the exercises present in the table
     * @return An array of strings representing every exercise
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getExerciseNames() throws DatabaseException {
        String sqlQuery = "SELECT name FROM Exercises";
        List<String> exerciseList = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                if (!Objects.equals(resultSet.getString(NAME), "FirstTest")) {
                    exerciseList.add(resultSet.getString(NAME));
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return exerciseList.toArray(new String[0]);
    }

    /**
     * Get all the muscles present in the table
     * @return An array of strings representing every muscle
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public String[] getAllMuscles() throws DatabaseException {
        String sqlQuery = "SELECT muscles FROM Exercises";
        List<String> muscleList = new ArrayList<>();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String[] muscles = resultSet.getString(MUSCLES).split(",");
                muscleList.addAll(Arrays.asList(muscles));
            }
        } catch (SQLException e) {
            throw new DatabaseException(e);
        }
        return muscleList.toArray(new String[0]);
    }

    /**
     * Retrieves an exercise from the database based on its name.
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     * @throws DatabaseException Exception in case of incorrect database access
     */
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {
        String sqlQuery = "SELECT * FROM Exercises WHERE name = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
            preparedStatement.setString(1, exerciseName);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    String name = resultSet.getString("name");
                    String description = resultSet.getString("description");
                    String difficulty = resultSet.getString("difficulty");
                    boolean hasTimer = Boolean.parseBoolean(resultSet.getString("timer"));
                    int time = resultSet.getInt("time");
                    int sets = resultSet.getInt("sets");
                    int reps = resultSet.getInt("reps");
                    ExerciseDetails exerciseDetails = new ExerciseDetails(hasTimer,time,sets,reps);
                    List<String> muscles = Arrays.asList(resultSet.getString(MUSCLES).split(","));
                    byte[] image = resultSet.getBytes("image");

                    return new Exercise(name, description, difficulty, muscles, exerciseDetails,image);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting exercise by name: " + e.getMessage());
        }
        return null; // If no exercise found with the given name
    }

    /**
     * Delete all exercises from the table.
     */
    public void clearExercisesTable() throws DatabaseException {
        String sql = "DELETE FROM Exercises";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException(e.getMessage());
        }
    }
}