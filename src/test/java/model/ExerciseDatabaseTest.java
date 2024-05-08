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
import java.util.List;


class ExerciseDatabaseTest {

    String url = "jdbc:sqlite:src/main/resources/database.db";


    @Test
    void testAddNewExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestNewExercise", muscles, "New exercise for a test", "Test", exerciseDetails, image);

        String sql = "SELECT description FROM Exercises WHERE name = 'TestNewExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestNewExercise");
        assertEquals("New exercise for a test", actualDescription);
    }

    @Test
    void testUpdateExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExerciseToUpdate", muscles, "Exercise for a test", "Test", exerciseDetails, image);

        String[] newMuscles = {"triceps"};
        ExerciseDetails newExerciseDetails = new ExerciseDetails(false, 15, 1, 1);
        byte[] newImage = "newImage".getBytes();
        app.updateExercise("TestExerciseToUpdate", newMuscles, "Updated exercise for a test", "Hard", newExerciseDetails, newImage);

        String sql = "SELECT description FROM Exercises WHERE name = 'TestExerciseToUpdate'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestExerciseToUpdate");
        assertEquals("Updated exercise for a test", actualDescription);
    }

    @Test
    void testDeleteExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        app.deleteExercise("TestExercise");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertNull(actualDescription);
    }

    @Test
    void testGetExerciseDescription() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        byte[] image = "image".getBytes();
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails,image);
        String description = app.getExerciseDescription("TestExercise");
        app.deleteExercise("TestExercise");
        assertEquals("Exercise for a test", description);
    }

    @Test
    void testGetExerciseMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps", "quadriceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails,image);
        String[] actualMuscles = app.getExerciseMuscles("TestExercise");
        app.deleteExercise("TestExercise");
        assertArrayEquals(muscles, actualMuscles);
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
    void testAddFirstExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addFirstExercise("TestFirstExercise", muscles, "First exercise for a test", "Test", exerciseDetails, image);

        String sql = "SELECT description FROM Exercises WHERE name = 'TestFirstExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        app.deleteExercise("TestFirstExercise");
        assertEquals("First exercise for a test", actualDescription);
    }
    @Test
    void testGetExercises() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise1", muscles, "Exercise for a test", "Test", exerciseDetails, image);
        app.addNewExercise("TestExercise2", muscles, "Another exercise for a test", "Test", exerciseDetails, image);

        List<Exercise> exercises = app.getExercises();
        assertEquals(2, exercises.size());

        app.deleteExercise("TestExercise1");
        app.deleteExercise("TestExercise2");
    }
    @Test
    void testGetExerciseNames() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise1", muscles, "Exercise for a test", "Test", exerciseDetails, image);
        app.addNewExercise("TestExercise2", muscles, "Another exercise for a test", "Test", exerciseDetails, image);

        String[] exerciseNames = app.getExerciseNames();
        String[] expectedNames = {"TestExercise1", "TestExercise2"};
        Arrays.sort(exerciseNames);
        Arrays.sort(expectedNames);
        assertArrayEquals(expectedNames, exerciseNames);

        app.deleteExercise("TestExercise1");
        app.deleteExercise("TestExercise2");
    }
    @Test
    void testGetAllMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles1 = {"biceps", "triceps"};
        String[] muscles2 = {"quadriceps", "hamstrings"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise1", muscles1, "Exercise for a test", "Test", exerciseDetails, image);
        app.addNewExercise("TestExercise2", muscles2, "Another exercise for a test", "Test", exerciseDetails, image);

        String[] allMuscles = app.getAllMuscles();
        String[] expectedMuscles = {"biceps", "triceps", "quadriceps", "hamstrings"};
        Arrays.sort(allMuscles);
        Arrays.sort(expectedMuscles);
        assertArrayEquals(expectedMuscles, allMuscles);

        app.deleteExercise("TestExercise1");
        app.deleteExercise("TestExercise2");
    }
    @Test
    void testGetExerciseByName() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test", exerciseDetails, image);

        Exercise exercise = app.getExerciseByName("TestExercise");
        app.deleteExercise("TestExercise");

        assertEquals("TestExercise", exercise.getName());
        assertEquals("Exercise for a test", exercise.getDescription());
        assertEquals("Test", exercise.getDifficulty());
        assertArrayEquals(muscles, exercise.getMuscles().toArray());
        assertArrayEquals(image, exercise.getImage());
    }
}