package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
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
        db.connect();
        db.createProgramTable();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(sql);
        db.deleteProgram("TestProgram");
        assertEquals("Program for a test", actualDescription);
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
    public void testConnectFailure() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true); // Permet l'accès à la propriété 'url'
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }

        assertDoesNotThrow(db::connect);
    }
    @Test
    public void testCreateProgramTableFailure() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true); // Permet l'accès à 'url'
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }

        assertDoesNotThrow(db::createProgramTable);
    }
    @Test
    public void testAddNewProgramWithDuplicateName() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        String[] exercises = {"Exercise 1"};
        String name = "DuplicateNameProgram";
        db.addNewProgram(name, exercises, "First Insert", 1);
        db.addNewProgram(name, exercises, "Second Insert", 1);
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
        assertDoesNotThrow(() -> db.addNewProgram("Test", new String[]{"Exercise"}, "Description", 1));
    }
    @Test
    public void testUpdateExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        String[] exercises = {"Exercise 1"};
        String name = "ExistingProgram";
        db.addNewProgram(name, exercises, "Original Description", 1);
        db.updateProgram(name, new String[]{"Exercise 2"}, "Updated Description", 2);
        assertEquals("Updated Description", db.getDescription(name));
    }

    @Test
    public void testUpdateNonExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        String name = "NonExistingProgram";
        db.updateProgram(name, new String[]{"Exercise 1"}, "New Description", 1);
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
        assertDoesNotThrow(() -> db.updateProgram("Test", new String[]{"Exercise1"}, "Description", 1));
    }
    @Test
    public void testDeleteExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
        String[] exercises = {"Exercise 1"};
        String name = "ProgramToDelete";
        db.addNewProgram(name, exercises, "Program Description", 1);
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }

    @Test
    public void testDeleteNonExistingProgram() {
        ProgramDatabase db = new ProgramDatabase();
        db.connect();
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
    public void testGetExercisesSQLException() {
        ProgramDatabase db = new ProgramDatabase();
        try {
            Field urlField = ProgramDatabase.class.getDeclaredField("url");
            urlField.setAccessible(true);
            urlField.set(db, "jdbc:sqlite:path/to/an/invalid/database.db");
        } catch (NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        String[] exercises = db.getExercises("NonExistentProgram");
        assertNull(exercises);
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
    @Test
    public void testMain() {
        // Capture the standard output
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));

        // Call the main method
        ProgramDatabase.main(null);

        // Get the output
        String output = outputStreamCaptor.toString().trim();

        // Check the output
        assertTrue(output.contains("New program added with success !"));
        assertTrue(output.contains("Program updated with success !"));
        assertTrue(output.contains("All Exercises: [Exercise 1, Pause1, Exercise2, Pause2]"));
        assertTrue(output.contains("Description: Update Program"));
        assertTrue(output.contains("Program deleted with success !"));
    }
}

