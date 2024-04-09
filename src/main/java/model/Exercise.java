package model;

import java.util.ArrayList;
import java.util.List;

public class Exercise {
    private String name;
    private String description;
    private String difficulty;
    private final List<String> muscles;
    private boolean chrono;
    private int time;
    private int sets;
    private int reps;



    public Exercise(String name, String description, String difficulty, List<String> muscles, boolean chrono, int time, int sets, int reps){
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.muscles = muscles != null ? muscles : new ArrayList<>();
        this.chrono = chrono;
        this.time = time;
        this.sets = sets;
        this.reps = reps;
        }



    // Setters and getters for name, description, and difficulty
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getDifficulty() {
        return difficulty;
    }

    // Methods for managing the list of muscles
    public List<String> getMuscles() {
        return muscles;
    }

    public void addMuscle(String muscle) {
        this.muscles.add(muscle);
    }

    // Method to remove a muscle from the list
    public void removeMuscle(String muscle) {
        this.muscles.remove(muscle);
    }
    public void setChrono(boolean chrono) {
        this.chrono = chrono;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public boolean isChrono() {
        return chrono;
    }
}
