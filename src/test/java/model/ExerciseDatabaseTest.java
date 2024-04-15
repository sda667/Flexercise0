package model;
import controller.DatabaseException;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;

/**
 * Tests for the ExerciseDatabase class to validate functionality of exercise management.
 */
public class ExerciseDatabaseTest {
    /**
     * URL to the database.
     */
    String url = "jdbc:sqlite:src/main/resources/database.db";
    /**
     * Tests the addition of a new exercise to the database and verifies its description.
     *
     * @throws DatabaseException if there is a failure in exercise addition or deletion.
     */
    @Test
    public void testAddNewExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", actualDescription);
    }
    /**
     * Tests the update functionality for an exercise's description in the database.
     *
     * @throws DatabaseException if updating or deleting the exercise fails.
     */
    @Test
    public void testUpdateExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExerciseU", muscles, "Exercise for a test", "Test", true,10,0,0);
        app.updateExercise("TestExerciseU", muscles, "Updated Test", "Test",true,10,0,0);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExerciseU'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExerciseU");
        assertEquals("Updated Test", actualDescription);
    }
    /**
     * Tests the deletion of an exercise from the database and ensures no description is found afterward.
     *
     * @throws DatabaseException if deleting the exercise fails.
     */
    @Test
    public void testDeleteExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        app.deleteExercise("TestExercise");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertNull(actualDescription);
    }
    /**
     * Tests retrieving an exercise's description from the database.
     *
     * @throws DatabaseException if the retrieval or deletion fails.
     */
    @Test
    public void testGetExerciseDescription() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String description = app.getExerciseDescription("TestExercise");
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", description);
    }
    /**
     * Tests retrieving an exercise's muscles from the database.
     *
     * @throws DatabaseException if the retrieval or deletion fails.
     */
    @Test
    public void testGetExerciseMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps", "quadriceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String muscle_get = Arrays.toString(app.getExerciseMuscles("TestExercise"));
        app.deleteExercise("TestExercise");
        assertEquals(Arrays.toString(muscles), muscle_get);
    }
    /**
     * Retrieves the description of an exercise from the database.
     *
     * @param app the ExerciseDatabase object to use for the query.
     * @param sql the SQL query to execute.
     * @return the description of the exercise.
     */
    @Nullable
    private String getDescriptionFromQuery(ExerciseDatabase app, String sql) {
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet resultSet = stmt.executeQuery(sql)) {
            if (resultSet.next()) {
                return resultSet.getString("description");
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }
    /**
     * Tests the retrieval of all muscles from the database.
     *
     * @throws DatabaseException if the retrieval or deletion fails.
     */
    @Test
    public void testGetAllMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles1 = {"biceps"};
        String[] muscles2 = {"quadriceps"};
        String[] muscles3 = {"triceps"};
        app.addNewExercise("TestExercise1", muscles1, "Exercise 1 for test", "Test",true,10,0,0);
        app.addNewExercise("TestExercise2", muscles2, "Exercise 2 for test", "Test",true,10,0,0);
        app.addNewExercise("TestExercise3", muscles3, "Exercise 3 for test", "Test",true,10,0,0);

        String[] expectedMuscles = {"biceps", "triceps", "quadriceps"};
        String[] actualMuscles = app.getAllMuscles();

        Arrays.sort(expectedMuscles);
        Arrays.sort(actualMuscles);

        assertArrayEquals(expectedMuscles, actualMuscles);

        app.deleteExercise("TestExercise1");
        app.deleteExercise("TestExercise2");
        app.deleteExercise("TestExercise3");
    }
}