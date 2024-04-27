package model;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExerciseTest {


    @Test
    public void testGetterSetterName() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setName("Exercise 2");
        assertEquals("Exercise 2", exercise.getName(), "Exercise name should be updated.");
    }

    @Test
    public void testGetterSetterDescription() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setDescription("New description");
        assertEquals("New description", exercise.getDescription(), "Exercise description should be updated.");
    }

    @Test
    public void testGetterSetterDifficulty() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setDifficulty("Hard");
        assertEquals("Hard", exercise.getDifficulty(), "Exercise difficulty should be updated.");
    }

    @Test
    public void testConstructor() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertNotNull(exercise, "Exercise object shouldn't be null after initialization.");
    }

    @Test
    public void testMuscleManagement() {
        List<String> list = new ArrayList<>();
        // Initialize the exercise
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",list,true,10,0,0, "image".getBytes());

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

    @Test
    public void testSetTimer() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 0, 0, "image".getBytes());

        // Check initial state
        assertTrue(exercise.hasTimer(), "Exercise should initially have a timer.");

        // Set timer to false
        exercise.setHasTimer(false);
        assertFalse(exercise.hasTimer(), "Exercise timer should be set to false.");

        // Set timer back to true
        exercise.setHasTimer(true);
        assertTrue(exercise.hasTimer(), "Exercise timer should be set to true again.");
    }

    @Test
    public void testGetterSetterReps(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setReps(10);
        assertEquals(10, exercise.getReps(), "There should be 10 repetitions after setting");
    }

    @Test
    public void testGetterSetterSets(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setSets(2);
        assertEquals(2, exercise.getSets(), "There should be 2 sets after setting");
    }

    @Test
    public void testGetterSetterTime(){
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setTime(20);
        assertEquals(20, exercise.getTime(), "There should be 20 seconds of time after setting");
    }
}