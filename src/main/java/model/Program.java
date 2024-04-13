package model;

import controller.DatabaseException;
import javafx.scene.control.ListView;


import java.sql.*;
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
    String url = "jdbc:sqlite:src/main/resources/database.db";

    public ListView<Exercise> getProgramExercises() {
        return programExercises;
    }
    public void setProgramExercises() throws DatabaseException {
        try{
            Connection connection = DriverManager.getConnection(url);
            String query = "SELECT * FROM exercises WHERE name = ?";
            PreparedStatement statement = connection.prepareStatement(query);


            for (String exerciseOldName : this.getExerciseList()) {
                String exerciseName1 = Arrays.toString(exerciseOldName.split("\n"));
                String exerciseName = exerciseName1.replaceAll("\\[", "").replaceAll("]","");
                System.out.println("ex name :"+ exerciseName); //do a try catch

                if (!exerciseName.contains("null")){
                    statement.setString(1, exerciseName);
                    ResultSet exerciseResult = statement.executeQuery();
                    Exercise newExercise = new Exercise(exerciseName, exerciseResult.getString("description"), exerciseResult.getString("difficulty"), Collections.singletonList(exerciseResult.getString("muscles")),exerciseResult.getBoolean("timer"),exerciseResult.getInt("time"),exerciseResult.getInt("sets"),exerciseResult.getInt("reps")) ;
                    programExercises.getItems().add(newExercise);

                    System.out.println(newExercise.getTime()); //do a try catch
                    System.out.println(newExercise.getReps());
                }
                else{
                    System.out.println("exercise name doesnt exist in the DB \n"); //do a try catch
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }




    }



}

