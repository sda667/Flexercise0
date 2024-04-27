package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ProgramTest {

    private Program program;
    private Exercise exercise1;
    private Exercise exercise2;

    @BeforeEach
    void setUp() {
        program = new Program("Test Program", "Description", 3,10 );
        exercise1 = new Exercise("Push up", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image1".getBytes());
        exercise2 = new Exercise("Squats", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image2".getBytes());
    }

    @Test
    void testSetTitle() {
        program.setTitle("New Title");
        assertEquals("New Title", program.getTitle());
    }

    @Test
    void testSetDescription() {
        program.setDescription("New Description");
        assertEquals("New Description", program.getDescription());
    }

    @Test
    void testSetDifficulty() {
        program.setDifficulty(5);
        assertEquals(5, program.getDifficulty());
    }

    @Test
    void testGetTitle() {
        assertEquals("Test Program", program.getTitle());
    }

    @Test
    void testGetDescription() {
        assertEquals("Description", program.getDescription());
    }

    @Test
    void testGetDifficulty() {
        assertEquals(3, program.getDifficulty());
    }

    @Test
    public void testAddExercise() {
        program.addExercise(exercise1);
        program.addExercise(exercise2);

        ArrayList<Exercise> programExercise = program.getProgramExercises();

        assertEquals(2, programExercise.size());
        assertTrue(programExercise.contains(exercise1));
        assertTrue(programExercise.contains(exercise2));

    }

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

    @Test
    public void testSetExerciseList(){
        program.setExerciseListNames(new String[]{exercise1.getName(), exercise2.getName()});
        assertEquals("Push up", program.getExerciseListNames()[0]);
        assertEquals("Squats", program.getExerciseListNames()[1]);
    }
}
