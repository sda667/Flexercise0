package model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseTest {

    private Exercise exercise;
    @BeforeEach
    void setUp() {
        exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,3,12, "image".getBytes());
    }

    @Test
    void setName() {
        exercise.setName("Exercise 2");
        assertEquals("Exercise 2", exercise.getName(), "Exercise name should be updated.");
    }

    @Test
    void getName() {
        assertEquals("Exercise 1", exercise.getName(), "Incorrect exercise name.");
    }

    @Test
    void setDescription() {
        exercise.setDescription("New description");
        assertEquals("New description", exercise.getDescription(), "Exercise description should be updated.");
    }

    @Test
    void getDescription() {
        assertEquals("Description", exercise.getDescription(), "Incorrect exercise description.");
    }

    @Test
    void setDifficulty() {
        exercise.setDifficulty("Hard");
        assertEquals("Hard", exercise.getDifficulty(), "Exercise difficulty should be updated.");
    }

    @Test
    void getDifficulty() {
        assertEquals("Easy", exercise.getDifficulty(), "Incorrect exercise difficulty.");
    }

    @Test
    void getMuscles() {
        assertEquals(Arrays.asList("biceps", "triceps"), exercise.getMuscles(), "Incorrect exercise muscles.");
    }

    @Test
    void setHasTimer() {
        exercise.setHasTimer(false);
        assertFalse(exercise.hasTimer(), "Exercise timer should be set to false.");
        exercise.setHasTimer(true);
        assertTrue(exercise.hasTimer(), "Exercise timer should be set to true again.");
    }

    @Test
    void getReps() {
        assertEquals(12, exercise.getReps(), "There should be 12 repetitions.");
    }

    @Test
    void setReps() {
        exercise.setReps(10);
        assertEquals(10, exercise.getReps(), "There should be 10 repetitions after update.");
    }

    @Test
    void getSets() {
        assertEquals(3, exercise.getSets(), "There should be 3 sets.");
    }

    @Test
    void setSets() {
        exercise.setSets(2);
        assertEquals(2, exercise.getSets(), "There should be 2 sets after update.");
    }

    @Test
    void getTime() {
        assertEquals(10, exercise.getTime(), "Timer should be 10.");
    }

    @Test
    void getImage() {
        assertArrayEquals("image".getBytes(), exercise.getImage(), "Incorrect image.");
    }

    @Test
    void setTime() {exercise.setTime(20);
        assertEquals(20, exercise.getTime(), "There should be 20 seconds of time after setting");
    }

    @Test
    void hasTimer() {assertTrue(exercise.hasTimer(), "Exercise should have a timer.");
    }
}