package model;
import controller.DatabaseException;
import model.database.ExerciseDatabase;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;


public class ExerciseDatabaseTest {

    String url = "jdbc:sqlite:src/main/resources/database.db";

    @Test
    public void testAddNewExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", actualDescription);
    }

    @Test
    public void testUpdateExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExerciseU", muscles, "Exercise for a test", "Test", exerciseDetails);
        app.updateExercise("TestExerciseU", muscles, "Updated Test", "Test",exerciseDetails);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExerciseU'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExerciseU");
        assertEquals("Updated Test", actualDescription);
    }

    @Test
    public void testDeleteExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        app.deleteExercise("TestExercise");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertNull(actualDescription);
    }

    @Test
    public void testGetExerciseDescription() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails);
        String description = app.getExerciseDescription("TestExercise");
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", description);
    }

    @Test
    public void testGetExerciseMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps", "quadriceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails);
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


//    @Test
//    public void testGetAllMuscles() throws DatabaseException {
//        ExerciseDatabase app = new ExerciseDatabase();
//        String[] muscles1 = {"biceps"};
//        String[] muscles2 = {"quadriceps"};
//        String[] muscles3 = {"triceps"};
//        app.addNewExercise("TestExercise1", muscles1, "Exercise 1 for test", "Test",true,10,0,0);
//        app.addNewExercise("TestExercise2", muscles2, "Exercise 2 for test", "Test",true,10,0,0);
//        app.addNewExercise("TestExercise3", muscles3, "Exercise 3 for test", "Test",true,10,0,0);
//
//        String[] expectedMuscles = {"biceps", "triceps", "quadriceps"};
//        String[] actualMuscles = app.getAllMuscles();
//
//        Arrays.sort(expectedMuscles);
//        Arrays.sort(actualMuscles);
//
//        assertArrayEquals(expectedMuscles, actualMuscles);
//
//        app.deleteExercise("TestExercise1");
//        app.deleteExercise("TestExercise2");
//        app.deleteExercise("TestExercise3");
//    }

   // @Test
//    public void testMain() {
//        //To do.
//    }
}