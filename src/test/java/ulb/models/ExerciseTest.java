package ulb.models;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExerciseTest {

    @Test
    public void testGetterSetterName() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy");
        exercise.setName("Exercise 2");
        assertEquals("Exercise 2", exercise.getName(), "Exercise name should be updated.");
    }

    @Test
    public void testGetterSetterDescription() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy");
        exercise.setDescription("New description");
        assertEquals("New description", exercise.getDescription(), "Exercise description should be updated.");
    }

    @Test
    public void testGetterSetterDifficulty() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy");
        exercise.setDifficulty("Hard");
        assertEquals("Hard", exercise.getDifficulty(), "Exercise difficulty should be updated.");
    }

    @Test
    public void testConstructor() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy");
        assertNotNull(exercise, "Exercise object shouldn't be null after initialization.");
    }

    @Test
    public void testMuscleManagement() {
        // Initialize the exercise
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy");

        // Test adding muscles
        exercise.addMuscle("Biceps");
        exercise.addMuscle("Triceps");
        assertEquals(2, exercise.getMuscles().size(), "There should be 2 muscles after additions.");

        // Test removing a muscle
        exercise.removeMuscle("Biceps");
        assertEquals(1, exercise.getMuscles().size(), "There should be 1 muscle after removal.");
        assertTrue(exercise.getMuscles().contains("Triceps"), "Muscles should contain 'Triceps'.");
        assertFalse(exercise.getMuscles().contains("Biceps"), "Muscles should not contain 'Biceps' after removal.");
    }
}
