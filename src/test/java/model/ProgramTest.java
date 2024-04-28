package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ProgramTest {

    private Program program;
    private Exercise exercise1;
    private Exercise exercise2;

    @BeforeEach
    void setUp() {
        program = new Program("Test Program", "Description", 3,10 );
        exercise1 = new Exercise("Push up", "Description", "Easy", Arrays.asList("biceps", "triceps"),true,10,0,0, "image1".getBytes());
        exercise2 = new Exercise("Squats", "Description", "Easy",Arrays.asList("biceps", "triceps"),true,10,0,0, "image2".getBytes());
    }

    @Test
    void getTitle() {
        assertEquals("Test Program", program.getTitle());
    }

    @Test
    void setTitle() {
        program.setTitle("New Title");
        assertEquals("New Title", program.getTitle());
    }

    @Test
    void getDescription() {
        assertEquals("Description", program.getDescription());
    }

    @Test
    void setDescription() {
        program.setDescription("New Description");
        assertEquals("New Description", program.getDescription());
    }

    @Test
    void getDifficulty() {
        assertEquals(3, program.getDifficulty());
    }

    @Test
    void setDifficulty() {
        program.setDifficulty(5);
        assertEquals(5, program.getDifficulty());
    }

    @Test
    void setExerciseListNames() {
        program.setExerciseListNames(new String[]{exercise1.getName(), exercise2.getName()});
        assertEquals("Push up", program.getExerciseListNames()[0]);
        assertEquals("Squats", program.getExerciseListNames()[1]);
    }

    @Test
    void getExerciseListNames() {
        program.setExerciseListNames(new String[]{"1", "2"});
        assertArrayEquals(new String[]{"1", "2"}, program.getExerciseListNames());
    }

    @Test
    void getPause() {
        assertEquals(10, program.getPause());
    }
}
