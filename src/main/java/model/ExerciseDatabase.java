package model;
import controller.DatabaseException;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class ExerciseDatabase {
    /**
     Class creating the exercises database and interacting with it
     **/

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    public ExerciseDatabase() throws DatabaseException {
    }

    public int prepareStatement(String name, String[] muscles, String description, String difficulty, boolean timer, int time, int sets, int reps, ArrayUtil util, PreparedStatement pstmt) throws SQLException {
        pstmt.setString(1, name);
        String musclesStr = util.arrayToString(muscles);
        pstmt.setString(2, musclesStr);
        pstmt.setString(3, description);
        pstmt.setString(4, difficulty);
        pstmt.setString(5, String.valueOf(timer));
        pstmt.setString(6, String.valueOf(time));
        pstmt.setString(7, String.valueOf(sets));
        pstmt.setString(8, String.valueOf(reps));
        return pstmt.executeUpdate();
    }

        /**
         * Add the first exercise to the database to get a muscle list suggestion
         *
         * @param name The name of the exercise
         * @param muscles A list of the muscles used for this exercise
         * @param description The description on the exercise
         * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
         */
    public void addFirstExercise(String name, String[] muscles, String description, String difficulty,boolean timer, int time, int sets, int reps) throws DatabaseException {

        String sql = "INSERT INTO Exercises(name, muscles, description, difficulty,timer,time,sets,reps) VALUES(?,?,?,?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int created = prepareStatement(name, muscles, description, difficulty, timer, time, sets, reps, util, pstmt);
            if (created > 0) {
                System.out.println("The exercise containing the muscle list has been added");
                addExerciseToStatistics(name);
            }
        } catch (SQLException e) {
            System.out.println("The exercise containing the muscles list already exists");
        }
    }


        /**
         * Add a new program to the database with the given parameters
         *
         * @param name The name of the exercise
         * @param muscles A list of the muscles used for this exercise
         * @param description The description on the exercise
         * @param difficulty The difficulty level being easy/medium/hard (1/2/3)
         */
    public void addNewExercise(String name, String[] muscles, String description, String difficulty,boolean timer, int time, int sets, int reps) throws DatabaseException {
        String sql = "INSERT INTO Exercises(name, muscles, description, difficulty,timer,time,sets,reps) VALUES(?,?,?,?,?,?,?,?)";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int created = prepareStatement(name, muscles, description, difficulty, timer, time, sets, reps, util, pstmt);
            if (created > 0) {
                System.out.println("New exercise added with success !");
                addExerciseToStatistics(name);
            } else {
                System.out.println("An exercise with the same name already exists.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("An exercise with the same name already exists. Please use a different name for each of your exercises", e);
        }
    }



        /**
         * @param name The name of the exercise to add
         */
    public void addExerciseToStatistics(String name) throws DatabaseException {
        String sql = "INSERT INTO Statistics(exercise, sets, repetitions, time) VALUES(?,?,?,?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)){
            pstmt.setString(1, name);
            pstmt.setInt(2, 0);
            pstmt.setInt(3, 0);
            pstmt.setInt(4, 0);
            pstmt.executeUpdate();
        } catch (SQLException e){
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


        /**
         * Update an existing exercise in the table based on its name
         *
         * @param name The name of the exercise to modify
         * @param newMuscles A (new) list of the muscles used
         * @param newDescription The (new) description of the exercise
         * @param newDifficulty The (new) difficulty level
         */
    public void updateExercise(String name, String[] newMuscles, String newDescription, String newDifficulty,boolean newTimer, int newTime, int newSets, int newReps) throws DatabaseException {
        String sql = "UPDATE Exercises SET muscles=?, description=?, difficulty=?, timer=?, time=?, sets=?, reps=? WHERE name=?";
        ArrayUtil util = new ArrayUtil();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            String newMusclesStr = util.arrayToString(newMuscles);
            pstmt.setString(1, newMusclesStr);
            pstmt.setString(2, newDescription);
            pstmt.setString(3, newDifficulty);
            pstmt.setString(4, String.valueOf(newTimer));
            pstmt.setString(5, String.valueOf(newTime));
            pstmt.setString(6, String.valueOf(newSets));
            pstmt.setString(7, String.valueOf(newReps));
            pstmt.setString(8, name);
            int updated = pstmt.executeUpdate();
            if (updated > 0) {
                System.out.println("Exercise updated with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("There is no exercise with the specified name. Please check and use the correct exercise name", e);
        }
    }


        /**
         * Delete the exercise from the table
         *
         * @param name The name of the exercise to delete
         */
    public void deleteExercise(String name) throws DatabaseException {
        String sql = "DELETE FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) {
                System.out.println("Exercise deleted with success !");
                deleteFromStatistic(name);
            } else {
                System.out.println("No exercise found with the specified name.");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("An error occurred while trying to delete the exercise. Please check that the specified name is an existing exercise", e);
        }
    }


        /**
         * Delete the exercise from the statistic table
         *
         * @param name The name of the exercise to delete
         */
    public void deleteFromStatistic(String name) throws DatabaseException {
        String sql = "DELETE FROM Statistics WHERE exercise = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            int deleted = pstmt.executeUpdate();
            if (deleted > 0) {
                System.out.println("Exercise statistics deleted with success !");
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException("An error occurred while trying to delete the exercise statistics. Please check that the specified name is/was an existing exercise", e);
        }
    }

        /**
         * Delete all exercises from the table.
         */
    public void clearExercisesTable() {
        String sql = "DELETE FROM Exercises";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int deleted = pstmt.executeUpdate();
            System.out.println(deleted + " exercises deleted with success !");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
        }
    }

    public List<Exercise> getExercises() throws DatabaseException {
        List<Exercise> exercises = new ArrayList<>();
        String sql = "SELECT name, description, difficulty, muscles, timer, time, sets, reps FROM Exercises";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String exerciseName = rs.getString("name");
                String description = rs.getString("description");
                String difficulty = rs.getString("difficulty");
                List<String> muscles = Arrays.asList(rs.getString("muscles").split(",")); // Suppose que muscles est une liste séparée par des virgules dans la base de données
                boolean timer = rs.getBoolean("timer");
                int time = rs.getInt("time");
                int sets = rs.getInt("sets");
                int reps = rs.getInt("reps");

                Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, timer, time, sets, reps);
                exercises.add(exercise);
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
        return exercises;
    }


        /**
         * Get the muscles used in the exercise
         *
         * @param name The name of the target exercise
         * @return An array of strings representing the muscles
         */
    public String[] getExerciseMuscles(String name) throws DatabaseException {
        String sql = "SELECT muscles FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1).split(",");
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }


        /**
         * Get the description of the exercise
         *
         * @param name The name of the target exercise
         * @return A string containing the description
         */
    public String getExerciseDescription(String name) throws DatabaseException {
        String sql = "SELECT description FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

        /**
         * Get the given time for a timed exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the given time
         */
    public int getTime(String name) throws DatabaseException {
        String sql = "SELECT time FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }
        /**
         * Get if it is a timer for a timed exercise
         *
         * @param name The name of the target exercise
         * @return A boolean representing the timer
         */
    public boolean getTimer(String name) throws DatabaseException {
        String sql = "SELECT timer FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getBoolean(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

        /**
         * Get the number of sets for an exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the number of sets to do
         */
    public int getSets(String name) throws DatabaseException {
        String sql = "SELECT sets FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

        /**
         * Get the number of repetitions for an exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the number of repetitions to do
         */
    public int getRepetitions(String name) throws DatabaseException {
        String sql = "SELECT reps FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getInt(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }
        /**
         * Get the number of repetitions for an exercise
         *
         * @param name The name of the target exercise
         * @return An integer representing the number of repetitions to do
         */
    public String getDifficulty(String name) throws DatabaseException {
        String sql = "SELECT difficulty FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString(1);
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
    }

        /**
         * Get all the exercises present in the table
         *
         * @return An array of strings representing every exercise
         */
    public String[] getExerciseNames() throws DatabaseException {
        String sql = "SELECT name FROM Exercises";
        List<String> exerciseList = new ArrayList<>();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstmt.executeQuery();
            while (resultSet.next()) {
                if (!Objects.equals(resultSet.getString("name"), "FirstTest")) {
                    exerciseList.add(resultSet.getString("name"));
                }
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
        return exerciseList.toArray(new String[0]);
    }


        /**
         * Get all the muscles present in the table
         *
         * @return An array of strings representing every muscle
         */
    public String[] getAllMuscles() throws DatabaseException {
        String sql = "SELECT muscles FROM Exercises";
        List<String> muscleList = new ArrayList<>();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            ResultSet resultSet = pstmt.executeQuery();
            while (resultSet.next()) {
                String[] muscles = resultSet.getString("muscles").split(",");
                muscleList.addAll(Arrays.asList(muscles));
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            throw new DatabaseException(e);
        }
        return muscleList.toArray(new String[0]);
    }



    public static void main (String[] args) throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"Muscle1", "Muscle2", "Muscle3"};

        // [(Un)comment these method calls for tests]
        app.addNewExercise("Test", muscles, "Test Exercise", "Alpha",false,0,3,15);
        System.out.println("Time: " + app.getTime("Test"));
        System.out.println("Timer: " + app.getTimer("Test"));
        System.out.println("Sets: " + app.getSets("Test"));
        System.out.println("Reps: " + app.getRepetitions("Test"));
        //app.updateExercise("Test", muscles, "Update Exercise", "Beta");
        System.out.println("All Exercises: " + Arrays.toString(app.getExerciseNames()));
        System.out.println("Get Muscle: " + Arrays.toString(app.getExerciseMuscles("Test")));
        System.out.println("All Muscles: " + Arrays.toString(app.getAllMuscles()));
        app.clearExercisesTable();
        //app.deleteExercise("Test");
        ExerciseDatabase db = new ExerciseDatabase();

        String[] name_list = db.getExerciseNames();
        for (String p: name_list){
            System.out.println(p);
        }
    }

    /**
     * Retrieves an exercise from the database based on its name.
     *
     * @param exerciseName The name of the exercise to retrieve.
     * @return The Exercise object representing the exercise with the specified name.
     * @throws DatabaseException If an error occurs while accessing the database.
     */
    public Exercise getExerciseByName(String exerciseName) throws DatabaseException {

        String sql = "SELECT * FROM Exercises WHERE name = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, exerciseName);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    String description = rs.getString("description");
                    String difficulty = rs.getString("difficulty");
                    boolean hasTimer = Boolean.parseBoolean(rs.getString("timer"));
                    int time = rs.getInt("time");
                    int sets = rs.getInt("sets");
                    int reps = rs.getInt("reps");
                    String musclesStr = rs.getString("muscles");
                    List<String> muscles = Arrays.asList(musclesStr.split(","));

                    return new Exercise(name, description, difficulty, muscles, hasTimer, time, sets, reps);
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error getting exercise by name: " + e.getMessage());
        }
        return null; // If no exercise found with the given name
    }

}