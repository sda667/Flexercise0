package ulb.models;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExerciseTest {
    //lksrfezlm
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
}