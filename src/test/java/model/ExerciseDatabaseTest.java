package model;
import controller.DatabaseException;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;
import org.jetbrains.annotations.Nullable;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;


class ExerciseDatabaseTest {

    String url = "jdbc:sqlite:src/main/resources/database.db";


    @BeforeEach
    void setupTests() throws  DatabaseException{
        ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
        exerciseDatabase.clearExercisesTable();
    }

    @AfterAll
    static void finishTests() throws DatabaseException {
        ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
        exerciseDatabase.clearExercisesTable();
        StatisticDatabase statisticDatabase = new StatisticDatabase();
        statisticDatabase.clearStatisticsTable();
    }

    @Test
    void testAddNewExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        byte[] image = "image".getBytes();
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails,image);

        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertEquals("Exercise for a test", actualDescription);
    }

    @Test
    void testUpdateExercise() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps"};
        byte[] image = "image".getBytes();
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExerciseU", muscles, "Exercise for a test", "Test", exerciseDetails,image);
        app.updateExercise("TestExerciseU", muscles, "Updated Test", "Test",exerciseDetails,image);
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExerciseU'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertEquals("Updated Test", actualDescription);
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
        assertEquals("Exercise for a test", description);
    }

    @Test
    void testGetExerciseMuscles() throws DatabaseException {
        ExerciseDatabase app = new ExerciseDatabase();
        String[] muscles = {"biceps", "triceps", "quadriceps"};
        byte[] image = "image".getBytes();
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test",exerciseDetails,image);
        String muscle_get = Arrays.toString(app.getExerciseMuscles("TestExercise"));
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
}