package model;

import javafx.util.Pair;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

public class ProgramTest {

    @Test
    public void testAddExercise() {
        Program program = new Program("Test Program", "Description", 3);

        Exercise exercise1 = new Exercise("Push up", "Description", "Easy");
        Exercise exercise2 = new Exercise("Squats", "Description", "Easy");

        program.addExercise(exercise1, 30, 10);
        program.addExercise(exercise2, 60, 15);

        Map<Exercise, Pair<Integer, Integer>> exerciseDetails = program.getExerciseDetails();

        assertEquals(2, exerciseDetails.size());
        assertTrue(exerciseDetails.containsKey(exercise1));
        assertTrue(exerciseDetails.containsKey(exercise2));

        Pair<Integer, Integer> exercise1Details = exerciseDetails.get(exercise1);
        assertEquals(30, exercise1Details.getKey());
        assertEquals(10, exercise1Details.getValue());

        Pair<Integer, Integer> exercise2Details = exerciseDetails.get(exercise2);
        assertEquals(60, exercise2Details.getKey());
        assertEquals(15, exercise2Details.getValue());
    }

    @Test
    public void testRemoveExercise() {
        Program program = new Program("Test Program", "Description", 3);

        Exercise exercise1 = new Exercise("Push up", "Description", "Easy");
        Exercise exercise2 = new Exercise("Squats", "Description", "Easy");

        program.addExercise(exercise1, 30, 10);
        program.addExercise(exercise2, 60, 15);

        program.removeExercise(exercise1);

        Map<Exercise, Pair<Integer, Integer>> exerciseDetails = program.getExerciseDetails();

        assertEquals(1, exerciseDetails.size());
        assertFalse(exerciseDetails.containsKey(exercise1));
        assertTrue(exerciseDetails.containsKey(exercise2));
    }
}
