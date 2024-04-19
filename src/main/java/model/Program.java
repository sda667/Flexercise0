package model;

import controller.DatabaseException;


import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


/**
 * Class used to represent a program and all information related to it.
 * A program has a title, a description, a difficulty, a list of muscles used and
 * either a timer or a combination of set and reps
 */
public class Program {
    private String title;
    private String description;
    private int difficulty;
    private String[] exerciseListNames; //Only the names of the exercises
    private final int pause;
    private final ArrayList<Exercise> programExercises;

    /**
     * Program constructor
     * @param title title of program
     * @param description description of program
     * @param difficulty difficulty of program
     * @param pause pause in between exercises of program
     */
    public Program(String title, String description, int difficulty, int pause) {
        this.title = title;
        this.description = description;
        this.difficulty = difficulty;
        this.programExercises = new ArrayList<>();
        this.pause = pause;
    }


    /**
     * Getter for title variable
     * @return title of program
     */
    public String getTitle() {
        return title;
    }


    /**
     * Setter for title variable
     * @param title title of program
     */
    public void setTitle(String title) {
        this.title = title;
    }


    /**
     * Getter for description variable
     * @return description of program
     */
    public String getDescription() {
        return description;
    }


    /**
     * Setter for description variable
     * @param description description of program
     */
    public void setDescription(String description) {
        this.description = description;
    }


    /**
     * Getter for difficulty variable
     * @return difficulty of program
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Setter for difficulty variable
     * @param difficulty difficulty of program
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }


    /**
     * Add an exercise to the list of exercises in the program
     * @param exercise exercise to be added
     */
    public void addExercise(Exercise exercise) {
        this.programExercises.add(exercise);
    }


    /**
     * Remove an exercise from the list of exercises in the program
     * @param exercise exercise to be removed
     */
    public void removeExercise(Exercise exercise) {
        this.programExercises.remove(exercise);
    }


    /**
     * Setter for exerciseListNames variable
     * @param exerciseListNames string array of names of exercises in the program
     */
    public void setExerciseListNames(String[] exerciseListNames){
        this.exerciseListNames = exerciseListNames;
    }


    /**
     * Getter for exerciseListNames variable
     * @return string array of names of exercises in the program
     */
    public String[] getExerciseListNames(){
        return this.exerciseListNames;
    }


    /**
     * Getter for pause variable
     * @return pause time between exercises in the program
     */
    public int getPause() {
        return pause;
    }

    /**
     * Getter for programExercises variable
     * @return ArrayList with all the Exercises in the program
     */
    public ArrayList<Exercise> getProgramExercises() {
        return programExercises;
    }


    /**
     * Gets exercises data from the database using the exercise list to save the program exercises as an Exercise instead of
     * a name. methode made to get all the information of an exercise to display it in session (sets, reps, description and time)
     */
    public void setProgramExercises() throws DatabaseException {
        String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/database.db";
        try{
            Connection connection = DriverManager.getConnection(url);
            String query = "SELECT * FROM exercises WHERE name = ?";
            PreparedStatement statement = connection.prepareStatement(query);


            for (String exerciseOldName : this.getExerciseListNames()) {
                String exerciseName1 = Arrays.toString(exerciseOldName.split("\n"));
                String exerciseName = exerciseName1.replaceAll("\\[", "").replaceAll("]","");
                System.out.println("ex name :"+ exerciseName); //do a try catch

                if (!exerciseName.contains("null")){
                    statement.setString(1, exerciseName);
                    ResultSet exerciseResult = statement.executeQuery();
                    Exercise newExercise = new Exercise(exerciseName, exerciseResult.getString("description"), exerciseResult.getString("difficulty"), Collections.singletonList(exerciseResult.getString("muscles")),exerciseResult.getBoolean("timer"),exerciseResult.getInt("time"),exerciseResult.getInt("sets"),exerciseResult.getInt("reps")) ;
                    this.addExercise(newExercise);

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

