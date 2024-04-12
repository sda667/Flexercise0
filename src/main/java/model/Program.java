package model;

import javafx.scene.control.ListView;

import java.util.HashMap;
import java.util.Map;



public class Program {

    private String title;
    private String description;
    private int difficulty; // Between 1 star(easy) and 5 stars(hard).

    private String[] exerciseList; //Only the names of the exercises
    private int pause;
    private final ListView<Exercise> programExercises;

    public Program(String title, String description, int difficulty, int pause) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.programExercises = new ListView<>();
        this.pause = pause;
    }

    // Setters and getters for title, description and difficulty.
    public String getName() {
        return title;
    }

    public void setName(String title) {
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

    public void addExercise(Exercise exercise) {
        this.programExercises.getItems().add(exercise);
    }

    public void removeExercise(Exercise exercise) {
        this.programExercises.getItems().remove(exercise);
    }

    public void setExerciseList(String[] exerciseList){
        this.exerciseList = exerciseList;
    }

    public String[] getExerciseList(){
        return this.exerciseList;
    }

    public int getPause() {
        return pause;
    }

    public void setPause(int pause) {
        this.pause = pause;
    }

    public ListView<Exercise> getProgramExercises() {
        return programExercises;
    }
    public void setProgramExercises(String [] exerciseNames){
        Map<String, Exercise> map = new HashMap<>();
        for (Exercise exercise : programExercises.getItems()) {
            map.put(exercise.getName(), exercise);
        }
        //for (String name : exerciseNames){
            //TODO: compare exercises names with the db and take the whole exercise and save it in program to access it from
            // session (important lines: controller/MainController.java l42 view/DisplayController.java l568 l548 l378
        //}

}}

