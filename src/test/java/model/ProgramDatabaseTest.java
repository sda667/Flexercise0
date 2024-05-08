package model;
import controller.DatabaseException;
import model.database.ProgramDatabase;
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

class ProgramDatabaseTest {
    String url = "jdbc:sqlite:src/main/resources/database.db";

    @BeforeEach
    void setupTests() throws  DatabaseException{
        ProgramDatabase programDatabase = new ProgramDatabase();
        programDatabase.clearProgramTable();
    }

    @AfterAll
    static void finishTests() throws DatabaseException {
        ProgramDatabase programDatabase = new ProgramDatabase();
        programDatabase.clearProgramTable();
    }

    @Test
     void testAddNewProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram", exercises, "Program for a test", 0,10);
        String sql = "SELECT description FROM Programs WHERE name = 'TestProgram'";
        String actualDescription = getDescriptionFromQuery(sql);
        assertEquals("Program for a test", actualDescription);
    }


    @Test
    void testGetProgramExercises() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Push ups", "Pause", "Curls", "Stop" };
        db.addNewProgram("TestProgram", exercises, "Test Description", 0,10);
        String exercises_get = Arrays.toString(db.getExercises("TestProgram"));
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
    void testUpdateExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ExistingProgram";
        db.addNewProgram(name, exercises, "Original Description", 1,10);
        db.updateProgram(name, new String[]{"Exercise 2"}, "Updated Description", 2,10);
        assertEquals("Updated Description", db.getDescription(name));
    }

    @Test
    void testUpdateNonExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgram";
        db.updateProgram(name, new String[]{"Exercise 1"}, "New Description", 1,10);
        assertNull(db.getDescription(name));
    }
    @Test
    void testDeleteExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercise 1"};
        String name = "ProgramToDelete";
        db.addNewProgram(name, exercises, "Program Description", 1,10);
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }

    @Test
     void testDeleteNonExistingProgram() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String name = "NonExistingProgramToDelete";
        db.deleteProgram(name);
        assertNull(db.getDescription(name));
    }
    @Test
    void testGetAllProgramNames() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercice1"};
        db.addNewProgram("TestProgram1", exercises, "Program for a test", 0,10);
        db.addNewProgram("TestProgram2", exercises, "Another program for a test", 0,10);

        String[] programNames = db.getAllProgramNames();
        String[] expectedNames = {"TestProgram1", "TestProgram2"};
        Arrays.sort(programNames);
        Arrays.sort(expectedNames);
        assertArrayEquals(expectedNames, programNames);
    }
    @Test
    void testGetProgramByName() throws DatabaseException {
        ProgramDatabase db = new ProgramDatabase();
        String[] exercises = {"Exercice1"};
        String programName = "TestProgram";
        db.addNewProgram(programName, exercises, "Program for a test", 0,10);

        Program program = db.getProgramByName(programName);

        assertEquals("Program for a test", program.getDescription());
        assertEquals(0, program.getDifficulty());
        assertEquals(10, program.getPause());
        assertArrayEquals(exercises, program.getExerciseListNames());
    }
}