package model;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Exercise model.
 * Validates the functionality of getters, setters, and the constructor of the Exercise class.
 */
public class ExerciseTest {
    /**
     * Tests getter and setter for the name property.
     */
    @Test
    public void testGetterSetterName() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0);
        exercise.setName("Exercise 2");
        assertEquals("Exercise 2", exercise.getName(), "Exercise name should be updated.");
    }
    /**
     * Tests getter and setter for the description property.
     */
    @Test
    public void testGetterSetterDescription() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0);
        exercise.setDescription("New description");
        assertEquals("New description", exercise.getDescription(), "Exercise description should be updated.");
    }
    /**
     * Tests getter and setter for the difficulty property.
     */
    @Test
    public void testGetterSetterDifficulty() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0);
        exercise.setDifficulty("Hard");
        assertEquals("Hard", exercise.getDifficulty(), "Exercise difficulty should be updated.");
    }
    /**
     * Tests the constructor of the Exercise class.
     */
    @Test
    public void testConstructor() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0);
        assertNotNull(exercise, "Exercise object shouldn't be null after initialization.");
    }
    /**
     * Tests getter and setter for the muscles' property.
     */
    @Test
    public void testMuscleManagement() {
        List<String> list = new ArrayList<>();
        // Initialize the exercise
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",list,true,10,0,0);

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
    /**
     * Tests the getter and setter for the timer property of an Exercise.
     */
    @Test
    public void testSetTimer() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 0, 0);

        // Check initial state
        assertTrue(exercise.getExerciseTimer(), "Exercise should initially have a timer.");

        // Set timer to false
        exercise.setHasTimer(false);
        assertFalse(exercise.getExerciseTimer(), "Exercise timer should be set to false.");

        // Set timer back to true
        exercise.setHasTimer(true);
        assertTrue(exercise.getExerciseTimer(), "Exercise timer should be set to true again.");
    }
    /**
     * Tests the setter and getter for the number of repetitions in an exercise.
     */
    @Test
    public void testGetterSetterReps(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15);
        exercise.setReps(10);
        assertEquals(10, exercise.getExerciseReps(), "There should be 10 repetitions after setting");
    }
    /**
     * Tests the setter and getter for the number of sets in an exercise.
     */
    @Test
    public void testGetterSetterSets(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15);
        exercise.setSets(2);
        assertEquals(2, exercise.getExerciseSets(), "There should be 2 sets after setting");
    }
    /**
     * Tests the setter and getter for the time property of an exercise.
     */
    @Test
    public void testGetterSetterTime(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15);
        exercise.setTime(20);
        assertEquals(20, exercise.getExerciseTime(), "There should be 20 seconds of time after setting");
    }
}