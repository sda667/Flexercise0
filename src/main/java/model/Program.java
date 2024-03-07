package model;

import javafx.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Program {
    private String title;
    private String description;
    private int difficulty; // Between 1 star(easy) and 5 stars(hard).
    private final Map<Exercise, Pair<Integer, Integer>> exerciseDetails; // Mapping each exercise to its rest and repetitions.

    public Program(String title, String description, int difficulty) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.exerciseDetails = new HashMap<>();
    }

    // Setters and getters for title, description and difficulty.
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    // Methods for managing exercise details.
    public Map<Exercise, Pair<Integer, Integer>> getExerciseDetails() {
        return exerciseDetails;
    }

    public void addExercise(Exercise exercise, int restTime, int repetitions) {
        this.exerciseDetails.put(exercise, new Pair<>(restTime, repetitions));
    }

    public void removeExercise(Exercise exercise) {
        this.exerciseDetails.remove(exercise);
    }
}

