package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Program.
 * Ensures that program properties and behavior are correctly managed through its methods.
 */
class ProgramTest {

    private Program program;
    private Exercise exercise1;
    private Exercise exercise2;

    /**
     * Setup method that initializes common objects before each test.
     */
    @BeforeEach
    void setUp() {
        program = new Program("Test Program", "Description", 3, 10);
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 0, 0);
        exercise1 = new Exercise("Push up", "Description", "Easy", Arrays.asList("biceps", "triceps"), exerciseDetails);
        exercise2 = new Exercise("Squats", "Description", "Easy", Arrays.asList("biceps", "triceps"), exerciseDetails);
    }

    /**
     * Tests setting the title of the program.
     */
    @Test
    void testSetTitle() {
        program.setTitle("New Title");
        assertEquals("New Title", program.getTitle());
    }

    /**
     * Tests setting the description of the program.
     */
    @Test
    void testSetDescription() {
        program.setDescription("New Description");
        assertEquals("New Description", program.getDescription());
    }

    /**
     * Tests setting the difficulty level of the program.
     */
    @Test
    void testSetDifficulty() {
        program.setDifficulty(5);
        assertEquals(5, program.getDifficulty());
    }

    /**
     * Tests retrieving the title of the program.
     */
    @Test
    void testGetTitle() {
        assertEquals("Test Program", program.getTitle());
    }

    /**
     * Tests retrieving the description of the program.
     */
    @Test
    void testGetDescription() {
        assertEquals("Description", program.getDescription());
    }

    /**
     * Tests retrieving the difficulty level of the program.
     */
    @Test
    void testGetDifficulty() {
        assertEquals(3, program.getDifficulty());
    }

    /**
     * Tests adding exercises to the program and verifying the list of exercises.
     */
    @Test
    public void testAddExercise() {
        program.addExercise(exercise1);
        program.addExercise(exercise2);
        ArrayList<Exercise> programExercise = program.getProgramExercises();
        assertEquals(2, programExercise.size());
        assertTrue(programExercise.contains(exercise1));
        assertTrue(programExercise.contains(exercise2));
    }

    /**
     * Tests removing an exercise from the program and verifying the list of exercises.
     */
    @Test
    public void testRemoveExercise() {
        program.addExercise(exercise1);
        program.addExercise(exercise2);
        program.removeExercise(exercise1);
        ArrayList<Exercise> programExercise = program.getProgramExercises();
        assertEquals(1, programExercise.size());
        assertFalse(programExercise.contains(exercise1));
        assertTrue(programExercise.contains(exercise2));
    }

    /**
     * Tests setting the list of exercise names in the program.
     */
    @Test
    public void testSetExerciseList(){
        program.setExerciseListNames(new String[]{exercise1.getName(), exercise2.getName()});
        assertEquals("Push up", program.getExerciseListNames()[0]);
        assertEquals("Squats", program.getExerciseListNames()[1]);
    }
}
