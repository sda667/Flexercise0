package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class used to represent an exercise and all information related to it.
 * An exercise has a name, a description, a difficulty, a list of muscles used and
 * either a timer or a combination of set and reps
 */
public class Exercise {
    private String name;
    private String description;
    private String difficulty;
    private final List<String> muscles;
    private final ExerciseDetails exerciseDetails;
    private final byte[] image;

    /**
     * Exercise constructor
     * @param name name of exercise
     * @param description description of exercise
     * @param difficulty difficulty of exercise
     * @param muscles muscles used by exercise
     * @param exerciseDetails sets reps timer and has timer of an exercise
     *
     */
    public Exercise(String name, String description, String difficulty, List<String> muscles,ExerciseDetails exerciseDetails, byte[] image){
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.muscles = muscles != null ? muscles : new ArrayList<>();
        this.exerciseDetails = exerciseDetails;
        this.image = image;
        }


    /**
     * Setter for name variable
     * @param name name of exercise
     */
    public void setName(String name) {
        this.name = name;
    }


    /**
     * Getter for name variable
     * @return name of exercise
     */
    public String getName() {
        return name;
    }


    /**
     * Setter for description variable
     * @param description description of exercise
     */
    public void setDescription(String description) {
        this.description = description;
    }


    /**
     * Getter for description variable
     * @return description of exercise
     */
    public String getDescription() {
        return description;
    }


    /**
     * Setter for difficulty variable
     * @param difficulty difficulty of exercise
     */
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }


    /**
     * Getter for difficulty variable
     * @return difficulty of exercise
     */
    public String getDifficulty() {
        return difficulty;
    }
    public void setMuscles(List<String> muscles) {
        this.muscles.clear();
        this.muscles.addAll(muscles);
    }

    /**
     * Getter for muscles variable
     * @return muscles used by exercise
     */
    public List<String> getMuscles() {
        return muscles;
    }


    /**
     * Getter for timer variable
     * @return whether the exercise has a timer or not
     */
   public boolean getExerciseTimer(){
        return exerciseDetails.getHasTimer();
   }


    /**
     * Setter for time variable
     * @param timer whether the exercise has a timer or not
     */
   public void setExerciseTimer(boolean timer) {exerciseDetails.setHasTimer(timer);}


    /**
     * Setter for time variable
     * @param time the time in seconds to perform an exercise
     */
    public void setExerciseTime(int time){exerciseDetails.setTime(time);}

    /**
     * Setter for sets variable
     * @param sets the number of set to perform the exercise
     */
    public void setExerciseSets(int sets){exerciseDetails.setSets(sets);}

    /**
     * Setter for reps variable
     * @param reps the number of repetitions in one set of the exercise
     */
    public void setExerciseReps(int reps){exerciseDetails.setReps(reps);}

    /**
     * Getter for time variable
     * @return the time in seconds to perform the exercise
     */
    public int getExerciseTime(){
        return exerciseDetails.getTime();
    }

    /**
     * Getter for sets variable
     * @return the number of sets to perform the exercise
     */
    public int getExerciseSets(){
        return exerciseDetails.getSets();
    }

    /**
     * Getter for reps variable
     * @return the number of repetitions in one set of the exercise
     */
    public int getExerciseReps(){
        return exerciseDetails.getReps();
    }

    /**
     * Getter for image variable
     * @return the image for the exercise
     */
    public byte[] getImage() {
        return image;
    }

}