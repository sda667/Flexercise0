package model;
import controller.DatabaseException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Arrays;

/**
 * Test class for ProgramDatabase.
 * Contains tests for creating, updating, deleting, and retrieving programs from a SQL database.
 */
public class ProgramDatabaseTest {
    /**
     * URL to the database.
     */
    String url = "jdbc:sqlite:src/main/resources/database.db";
    /**
     * Tests adding a new program to the database and verifies its description.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testAddNewProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0,10);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(sql);
        db.deleteProgram("TestProgram");
        assertEquals("Program for a test", actualDescription);
    }
    /**
     * Tests retrieval of exercises associated with a specific program from the database.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testGetProgramExercises() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Push ups", "Pause", "Curls", "Stop" };
        db.addNewProgram("TestProgram", exercises, "Test Description", 0,10);
        String exercises_get = Arrays.toString(db.getExercises("TestProgram"));
        db.deleteProgram("TestProgram");
        assertEquals(Arrays.toString(exercises), exercises_get);
    }
    /**
     * Helper method to retrieve a description from the database based on SQL query.
     *
     * @param sql SQL query to execute.
     * @return Description as a string or null if an error occurs.
     */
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
    /**
     * Tests adding a new program with invalid database path to simulate SQLException handling.
     */
    @Test
    public void testAddNewProgramSQLException() throws DatabaseException {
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
    /**
     * Tests updating the details of an existing program and verifying the updated information.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testUpdateExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ExistingProgram";
        db.addNewProgram(name, exercises, "Original Description", 1,10);
        db.updateProgram(name, new String[]{"Exercise 2"}, "Updated Description", 2,10);
        assertEquals("Updated Description", db.getDescription(name));
        db.deleteProgram("ExistingProgram");
    }
    /**
     * Tests the update of a non-existing program, expecting no description to be found.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testUpdateNonExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgram";
        db.updateProgram(name, new String[]{"Exercise 1"}, "New Description", 1,10);
        assertNull(db.getDescription(name));
    }
    /**
     * Tests updating a program with invalid database path to simulate SQLException handling.
     */
    @Test
    public void testUpdateProgramSQLException() throws DatabaseException {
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
    /**
     * Tests deleting an existing program and verifying its absence from the database.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testDeleteExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ProgramToDelete";
        db.addNewProgram(name, exercises, "Program Description", 1,10);
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }
    /**
     * Tests deleting a non-existing program, expecting no description to be found.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testDeleteNonExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgramToDelete";
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }
    /**
     * Tests deleting a program with invalid database path to simulate SQLException handling.
     */
    @Test
    public void testDeleteProgramSQLException() throws DatabaseException {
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
    /**
     * Tests retrieving the description of an existing program from the database.
     *
     * @throws DatabaseException If there is an error with the database interaction.
     */
    @Test
    public void testGetDescriptionSQLException() throws DatabaseException {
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