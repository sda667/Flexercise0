package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;

public class ProgramDatabaseTest {
    String url = "jdbc:sqlite:src/main/resources/programs.db";
    @Test
    public void testAddNewProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(db, sql);
        db.deleteProgram("TestProgram");
        assertEquals("Program for a test", actualDescription);
    }

    @Test
    public void testUpdateProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0);
        db.updateProgram("TestProgram", exercises, "Updated Test", 1);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(db, sql);
        db.deleteProgram("TestProgram");
        assertEquals("Updated Test", actualDescription);
    }

    @Test
    public void testDeleteProgram(){
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        db.createProgramTable();
        db.deleteProgram("TestProgram");
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(db, sql);
        assertNull(actualDescription);
    }

    @Test
    public void testGetProgramDescription(){
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Test Description", 0);
        String description = db.getDescription("TestProgram");
        db.deleteProgram("TestProgram");
        assertEquals("Test Description", description);
    }

    @Test
    public void testGetProgramExercises(){
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Push ups", "Pause", "Curls", "Stop" };
        db.addNewProgram("TestProgram", exercises, "Test Description", 0);
        String exercises_get = Arrays.toString(db.getExercises("TestProgram"));
        db.deleteProgram("TestProgram");
        assertEquals(Arrays.toString(exercises), exercises_get);
    }

    private String getDescriptionFromQuery(ProgramDatabase app, String sql) {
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