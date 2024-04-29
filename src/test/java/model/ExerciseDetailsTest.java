package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExerciseDetailsTest {

    private ExerciseDetails timedExerciseDetails;
    private ExerciseDetails nonTimedExerciseDetails;
    @BeforeEach
    void setUp() {
        timedExerciseDetails = new ExerciseDetails(true, 30, 0, 0);
        nonTimedExerciseDetails = new ExerciseDetails(false, 0, 3, 15);
    }

    @Test
    void getHasTimer() {
        assertTrue(timedExerciseDetails.getHasTimer());
        assertFalse(nonTimedExerciseDetails.getHasTimer());
    }

    @Test
    void setHasTimer() {
        timedExerciseDetails.setHasTimer(false);
        assertFalse(timedExerciseDetails.getHasTimer());
        nonTimedExerciseDetails.setHasTimer(true);
        assertTrue(nonTimedExerciseDetails.getHasTimer());
    }

    @Test
    void getReps() {
        assertEquals(15, nonTimedExerciseDetails.getReps());
        assertEquals(0, timedExerciseDetails.getReps());
    }

    @Test
    void setReps() {
        nonTimedExerciseDetails.setReps(10);
        assertEquals(10, nonTimedExerciseDetails.getReps());
    }

    @Test
    void getSets() {
        assertEquals(3, nonTimedExerciseDetails.getSets());
        assertEquals(0, timedExerciseDetails.getSets());
    }

    @Test
    void setSets() {
        nonTimedExerciseDetails.setSets(4);
        assertEquals(4, nonTimedExerciseDetails.getSets());
    }

    @Test
    void getTime() {
        assertEquals(0, nonTimedExerciseDetails.getTime());
        assertEquals(30, timedExerciseDetails.getTime());
    }

    @Test
    void setTime() {
        timedExerciseDetails.setTime(45);
        assertEquals(45, timedExerciseDetails.getTime());
    }
}