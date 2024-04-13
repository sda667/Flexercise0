package model;

import controller.DatabaseException;
import javafx.scene.control.ListView;


import java.util.Arrays;
import java.util.Collections;




public class Program {

    private String title;
    private String description;
    private int difficulty; // Between 1 star(easy) and 5 stars(hard).

    private String[] exerciseList; //Only the names of the exercises
    private final int pause;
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


    public ListView<Exercise> getProgramExercises() {
        return programExercises;
    }
    public void setProgramExercises() throws DatabaseException {
        ExerciseDatabase newDb = new ExerciseDatabase();
        for (String exerciseOldName : this.getExerciseList()) {
            String exerciseName = Arrays.toString(exerciseOldName.split("\n"));
            if (!exerciseName.contains("null")){
            Exercise newExercise = new Exercise(exerciseName, newDb.getExerciseDescription(exerciseName), newDb.getDifficulty(exerciseName), Collections.singletonList(newDb.getExerciseMuscles(exerciseName)),newDb.getTimer(exerciseName),newDb.getTime(exerciseName),newDb.getSets(exerciseName),newDb.getRepetitions(exerciseName) );
            // TODO: Can't access the exercise database and now the sets reps time and timer are all O
                //TODO: All we need to do is connect them to access the exercises data to display them in session
            programExercises.getItems().add(newExercise);
                System.out.println(newExercise.getName()); //do a try catch
                System.out.println(newExercise.getTime()); //do a try catch
            }
            else{
                System.out.println("exercise name doesnt exist in the DB \n"); //do a try catch
            }
        }


    }



}

