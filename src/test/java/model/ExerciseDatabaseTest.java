package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
public class ExerciseDatabaseTest {

    String url = "jdbc:sqlite:src/main/resources/exercises.db";
    @Test
    public void testAddNewExercise() {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertEquals("Exercise for a test", actualDescription);
    }

    @Test
    public void testDeleteExercise(){
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        app.deleteExercise("TestExercise");
        String sql = "SELECT description FROM Exercises WHERE name = 'TestExercise'";
        String actualDescription = getDescriptionFromQuery(app, sql);
        assertNull(actualDescription);
    }


    @Test
    public void testGetExerciseDescription(){
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        String[] muscles = {"biceps"};
        app.addNewExercise("TestExercise", muscles, "Exercise for a test", "Test");
        String description = app.getExerciseDescription("TestExercise");
        assertEquals("Exercise for a test", description);
    }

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


