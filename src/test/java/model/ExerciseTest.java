package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseTest {

    private Exercise exercise;
    @BeforeEach
    void setUp() {
        ExerciseDetails exerciseDetails = new ExerciseDetails(true, 10, 3, 12);
        exercise = new Exercise("Exercise 1", "Description", "Easy", Arrays.asList("biceps", "triceps"),exerciseDetails, "image".getBytes());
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
    void getExerciseReps() {
        assertEquals(12, exercise.getExerciseReps(), "There should be 12 repetitions.");
    }

    @Test
    void setExerciseReps() {
        exercise.setExerciseReps(10);
        assertEquals(10, exercise.getExerciseReps(), "There should be 10 repetitions after setting");
    }

    @Test
    void getExerciseSets() {
        assertEquals(3, exercise.getExerciseSets(), "There should be 3 sets.");
    }

    @Test
    void setExerciseSets() {
        exercise.setExerciseSets(2);
        assertEquals(2, exercise.getExerciseSets(), "There should be 2 sets after setting");
    }

    @Test
    void getExerciseTime() {
        assertEquals(10, exercise.getExerciseTime(), "Timer should be 10.");
    }

    @Test
    void getImage() {
        assertArrayEquals("image".getBytes(), exercise.getImage(), "Incorrect image.");
    }

    @Test
    void setExerciseTime() {exercise.setExerciseTime(20);
        assertEquals(20, exercise.getExerciseTime(), "There should be 20 seconds of time after setting");
    }

    @Test
    void getExerciseTimer() {assertTrue(exercise.getExerciseTimer(), "Exercise should have a timer.");
    }

    @Test
    void setExerciseTimer() {
        exercise.setExerciseTimer(false);
        assertFalse(exercise.getExerciseTimer(), "Exercise timer should be set to false.");
        exercise.setExerciseTimer(true);
        assertTrue(exercise.getExerciseTimer(), "Exercise timer should be set to true again.");
    }
}