package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;

public class ProgramDatabaseTest {
    String url = "jdbc:sqlite:src/main/resources/database.db";
    @Test
    public void testAddNewProgram() {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0,10);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(sql);
        db.deleteProgram("TestProgram");
        assertEquals("Program for a test", actualDescription);
    }


    @Test
    public void testGetProgramExercises(){
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Push ups", "Pause", "Curls", "Stop" };
        db.addNewProgram("TestProgram", exercises, "Test Description", 0,10);
        String exercises_get = Arrays.toString(db.getExercises("TestProgram"));
        db.deleteProgram("TestProgram");
        assertEquals(Arrays.toString(exercises), exercises_get);
    }


    private String getDescriptionFromQuery(String sql) {
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement();
             ResultSet resultSet = stmt.executeQuery(sql)) {
            return resultSet.getString("description");

        } catch (SQLException e) {
            System.out.println("An error occurred during the process: " + e.getMessage());
            return null;
        }
    }


    @Test
    public void testAddNewProgramWithDuplicateName() {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "DuplicateNameProgram";
        db.addNewProgram(name, exercises, "First Insert", 1,10);
        db.addNewProgram(name, exercises, "Second Insert", 1,10);
        db.deleteProgram("DuplicateNameProgram");
    }

    @Test
    public void testAddNewProgramSQLException() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true);
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        assertDoesNotThrow(() -> db.addNewProgram("Test", new String[]{"Exercise"}, "Description", 1,10));
        db.deleteProgram("Test");
    }
    @Test
    public void testUpdateExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ExistingProgram";
        db.addNewProgram(name, exercises, "Original Description", 1,10);
        db.updateProgram(name, new String[]{"Exercise 2"}, "Updated Description", 2,10);
        assertEquals("Updated Description", db.getDescription(name));
        db.deleteProgram("ExistingProgram");
    }

    @Test
    public void testUpdateNonExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgram";
        db.updateProgram(name, new String[]{"Exercise 1"}, "New Description", 1,10);
        assertNull(db.getDescription(name));
    }
    @Test
    public void testUpdateProgramSQLException() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true);
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        assertDoesNotThrow(() -> db.updateProgram("Test", new String[]{"Exercise1"}, "Description", 1,10));
    }
    @Test
    public void testDeleteExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ProgramToDelete";
        db.addNewProgram(name, exercises, "Program Description", 1,10);
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }

    @Test
    public void testDeleteNonExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgramToDelete";
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }

    @Test
    public void testDeleteProgramSQLException() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true);
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        assertDoesNotThrow(() -> db.deleteProgram("NonExistentProgram"));
    }

    @Test
    public void testGetDescriptionSQLException() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true);
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        String description = db.getDescription("NonExistentProgram");
        assertNull(description);
    }

}