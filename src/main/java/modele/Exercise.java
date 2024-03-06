package ulb.models;

import java.util.ArrayList;
import java.util.List;

public class Exercise {
    private String name;
    private String description;
    private String difficulty;
    private final List<String> muscles; // Field to store the list of muscles

    public Exercise(String name, String description, String difficulty){
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.muscles = new ArrayList<>(); // Initializing the list of muscles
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
}
