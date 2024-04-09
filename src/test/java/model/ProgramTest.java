package model;

import javafx.util.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class ProgramTest {

    private Program program;
    private Exercise exercise1;
    private Exercise exercise2;

    @BeforeEach
    void setUp() {
        program = new Program("Test Program", "Description", 3,10 );
        exercise1 = new Exercise("Push up", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0);
        exercise2 = new Exercise("Squats", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0);
    }

    @Test
    void testSetTitle() {
        program.setName("New Title");
        assertEquals("New Title", program.getName());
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
        assertEquals("Test Program", program.getName());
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
        program.addExercise(exercise1, 30, 10);
        program.addExercise(exercise2, 60, 15);

        Map<Exercise, Pair<Integer, Integer>> exerciseDetails = program.getExerciseDetails();

        assertEquals(2, exerciseDetails.size());
        assertTrue(exerciseDetails.containsKey(exercise1));
        assertTrue(exerciseDetails.containsKey(exercise2));

        Pair<Integer, Integer> exercise1Details = exerciseDetails.get(exercise1);
        assertEquals(30, (int)exercise1Details.getKey());
        assertEquals(10, (int)exercise1Details.getValue());

        Pair<Integer, Integer> exercise2Details = exerciseDetails.get(exercise2);
        assertEquals(60, (int)exercise2Details.getKey());
        assertEquals(15, (int)exercise2Details.getValue());
    }

    @Test
    public void testRemoveExercise() {
        program.addExercise(exercise1, 30, 10);
        program.addExercise(exercise2, 60, 15);

        program.removeExercise(exercise1);

        Map<Exercise, Pair<Integer, Integer>> exerciseDetails = program.getExerciseDetails();

        assertEquals(1, exerciseDetails.size());
        assertFalse(exerciseDetails.containsKey(exercise1));
        assertTrue(exerciseDetails.containsKey(exercise2));
    }

    @Test
    public void testSetExerciseList(){
        program.setExerciseList(new String[]{exercise1.getName(), exercise2.getName()});
        assertEquals("Push up", program.getExerciseList()[0]);
        assertEquals("Squats", program.getExerciseList()[1]);
    }
}
