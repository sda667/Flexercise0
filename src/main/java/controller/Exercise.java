package controller;

import model.ExerciseDetails;

import java.util.List;


public class Exercise {
    private final String exerciseName;
    private String description;
    private String difficulty;
    private List<String> muscles;
    private ExerciseDetails exerciseDetails;


    public Exercise(String exerciseName, String description, String difficulty,
                    List<String> muscles, ExerciseDetails exerciseDetails) {
        this.exerciseName = exerciseName;
        this.description = description;
        this.difficulty = difficulty;
        this.muscles = muscles;
        this.exerciseDetails = exerciseDetails;
    }

    public String getExerciseName() {
        return exerciseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public List<String> getMuscles() {
        return muscles;
    }

    public void setMuscles(List<String> muscles) {
        this.muscles = muscles;
    }


    public ExerciseDetails getExerciseDetails() {
        return exerciseDetails;
    }

    public void setExerciseDetails(ExerciseDetails exerciseDetails) {
        this.exerciseDetails = exerciseDetails;
    }
}
