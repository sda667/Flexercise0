package model;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ExerciseDatabaseTest {

    String url = "jdbc:sqlite:src/main/resources/database.db";

    @Test
    public void testAddNewExercise() {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", actualDescription);
    }

    @Test
    public void testUpdateExercise() {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test", true,10,0,0);
        app.updateExercise("TestExercise", muscles, "Updated Test", "Test",true,10,0,0);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExercise");
        assertEquals("Updated Test", actualDescription);
    }

    @Test
    public void testDeleteExercise(){
        ExerciseDatabase app = new ExerciseDatabase();
        app.deleteExercise("TestExercise");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertNull(actualDescription);
    }

    @Test
    public void testGetExerciseDescription(){
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String description = app.getExerciseDescription("TestExercise");
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", description);
    }

    @Test
    public void testGetExerciseMuscles() {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps", "quadriceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",true,10,0,0);
        String muscle_get = Arrays.toString(app.getExerciseMuscles("TestExercise"));
        app.deleteExercise("TestExercise");
        assertEquals(Arrays.toString(muscles), muscle_get);
    }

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

    @Test
    public void testGetAllExercises() {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise1", muscles, "Exercise 1 for test", "Test",true,10,0,0);
        app.addNewExercise("TestExercise2", muscles, "Exercise 2 for test", "Test",true,10,0,0);
        app.addNewExercise("TestExercise3", muscles, "Exercise 3 for test", "Test",true,10,0,0);

        String[] expectedExercises = {"TestExercise1","TestExercise2","TestExercise3"};
        String[] actualExercises = app.getAllExercises();

        Arrays.sort(expectedExercises);
        Arrays.sort(actualExercises);

        assertArrayEquals(expectedExercises, actualExercises);

        // Cleanup
        for (String exercise : expectedExercises) {
            app.deleteExercise(exercise);
        }
    }

    @Test
    public void testGetAllMuscles() {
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

        // Cleanup
        for (String exercise : expectedMuscles) {
            app.deleteExercise(exercise);
        }
    }

    @Test
    public void testMain() {
        //To do.
    }
}