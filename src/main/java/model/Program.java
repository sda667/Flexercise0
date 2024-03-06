package model;

import java.util.ArrayList;
import java.util.List;

public class Program {
    private String title;
    private String description;
    private int difficulty; //Between 1 star(easy) and 5 stars(hard).
    private final List<Exercise> exercises; //Initializing the list of exercises.

    public Program(String title, String description, int difficulty){
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.exercises = new ArrayList<>(); // Initializing the list of exercises.
    }
    //Setters and getters for title, description and difficulty.
    public String getTitle() {return title;}

    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}

    public int getDifficulty() {return difficulty;}

    public void setDifficulty(int difficulty) {this.difficulty = difficulty;}

    // Methods for managing the list of exercises.
    public List<Exercise> getExercises() {
        return exercises;
    }

    public void addExercise(Exercise exercise) {
        this.exercises.add(exercise);
    }

    // Method to remove a muscle from the list
    public void removeExercise(Exercise exercise) {
        this.exercises.remove(exercise);
    }
}
