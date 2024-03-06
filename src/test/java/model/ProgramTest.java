package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ProgramTest {

    @Test
    public void testProgramInitialization() {
        Program program = new Program("Title", "Description", 3);

        assertEquals("Title", program.getTitle());
        assertEquals("Description", program.getDescription());
        assertEquals(3, program.getDifficulty());

        List<Exercise> exercises = program.getExercises();
        assertNotNull(exercises);
        assertTrue(exercises.isEmpty());
    }

    @Test
    public void testSetTitle() {
        Program program = new Program("Initial Title", "Description", 3);
        program.setTitle("New Title");
        assertEquals("New Title", program.getTitle());
    }

    @Test
    public void testSetDescription() {
        Program program = new Program("Title", "Initial Description", 3);
        program.setDescription("New Description");
        assertEquals("New Description", program.getDescription());
    }

    @Test
    public void testSetDifficulty() {
        Program program = new Program("Title", "Description", 1);
        program.setDifficulty(5);
        assertEquals(5, program.getDifficulty());
    }

    @Test
    public void testAddExercise() {
        Program program = new Program("Title", "Description", 3);
        Exercise exercise = new Exercise("Exercise 1", "Exercise description", "1");

        program.addExercise(exercise);

        List<Exercise> exercises = program.getExercises();
        assertEquals(1, exercises.size());
        assertTrue(exercises.contains(exercise));
    }

    @Test
    public void testRemoveExercise() {
        Program program = new Program("Title", "Description", 3);
        Exercise exercise = new Exercise("Exercise 1", "Exercise description", "1");
        program.addExercise(exercise);

        program.removeExercise(exercise);

        List<Exercise> exercises = program.getExercises();
        assertTrue(exercises.isEmpty());
    }
}
