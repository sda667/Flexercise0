package model;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ExerciseTest {

    @Test
    public void testConstructor() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertNotNull(exercise, "Exercise object shouldn't be null after initialization.");
    }

    @Test
    void setName() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setName("Exercise 2");
        assertEquals("Exercise 2", exercise.getName(), "Exercise name should be updated.");
    }

    @Test
    void getName() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertEquals("Exercise 1", exercise.getName(), "Incorrect exercise name.");
    }

    @Test
    void setDescription() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setDescription("New description");
        assertEquals("New description", exercise.getDescription(), "Exercise description should be updated.");
    }

    @Test
    void getDescription() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertEquals("Description", exercise.getDescription(), "Incorrect exercise description.");
    }

    @Test
    void setDifficulty() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        exercise.setDifficulty("Hard");
        assertEquals("Hard", exercise.getDifficulty(), "Exercise difficulty should be updated.");
    }

    @Test
    void getDifficulty() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertEquals("Easy", exercise.getDifficulty(), "Incorrect exercise difficulty.");
    }

    @Test
    void getMuscles() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image".getBytes());
        assertEquals(Arrays.asList("biceps", "triceps"), exercise.getMuscles(), "Incorrect exercise muscles.");
    }

    @Test
    void setHasTimer() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 0, 0, "image".getBytes());
        exercise.setHasTimer(false);
        assertFalse(exercise.hasTimer(), "Exercise timer should be set to false.");
        exercise.setHasTimer(true);
        assertTrue(exercise.hasTimer(), "Exercise timer should be set to true again.");
    }

    @Test
    void getReps() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        assertEquals(15, exercise.getReps(), "There should be 15 repetitions.");
    }

    @Test
    void setReps() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setReps(10);
        assertEquals(10, exercise.getReps(), "There should be 10 repetitions after update.");
    }

    @Test
    void getSets() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        assertEquals(1, exercise.getSets(), "There should be 1 set.");
    }

    @Test
    void setSets() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setSets(2);
        assertEquals(2, exercise.getSets(), "There should be 2 sets after update.");
    }

    @Test
    void getTime() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        assertEquals(10, exercise.getTime(), "Timer should be 10.");
    }

    @Test
    void getImage() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        assertArrayEquals("image".getBytes(), exercise.getImage(), "Incorrect image.");
    }

    @Test
    void setTime() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 1, 15, "image".getBytes());
        exercise.setTime(20);
        assertEquals(20, exercise.getTime(), "There should be 20 seconds of time after setting");
    }

    @Test
    void hasTimer() {
        Exercise exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"), true, 10, 0, 0, "image".getBytes());
        assertTrue(exercise.hasTimer(), "Exercise should have a timer.");
    }
}