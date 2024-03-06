package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class ProgramTest {

    @Test
    public void testProgramInitialization() {
        Program program = new Program("Title", "Description", 3); // Creating a new Program object

        // Checking if the initialization is correct
        assertEquals("Title", program.getTitle());
        assertEquals("Description", program.getDescription());
        assertEquals(3, program.getDifficulty());

        // Checking if the exercises list is initialized and empty
        List<Exercise> exercises = program.getExercises();
        assertNotNull(exercises);
        assertTrue(exercises.isEmpty());
    }

    @Test
    public void testAddExercise() {
        Program program = new Program("Title", "Description", 3);
        Exercise exercise = new Exercise("Exercise 1", "Exercise description", "1");

        program.addExercise(exercise);

        // Checking if the exercise is added to the list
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

        // Checking if the exercise is removed from the list
        List<Exercise> exercises = program.getExercises();
        assertTrue(exercises.isEmpty());
    }
}
