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
    private ExerciseDetails exerciseDetails;
    private byte[] image;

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
     * Adds a muscle to the list of muscles used by the exercise
     * @param muscle muscle to be added
     */
    public void addMuscle(String muscle) {
        this.muscles.add(muscle);
    }


    /**
     * Removes a muscle from list of muscles used by exercise
     * @param muscle muscle to be removed
     */
    public void removeMuscle(String muscle) {
        this.muscles.remove(muscle);
    }


   public boolean getExerciseTimer(){
        return exerciseDetails.hasTimer();
   }


   public void setExerciseTimer(boolean timer) {exerciseDetails.setHasTimer(timer);}


    public void setExerciseTime(int time){exerciseDetails.setTime(time);}

    public void setExerciseSets(int sets){exerciseDetails.setSets(sets);}

    public void setExerciseReps(int reps){exerciseDetails.setReps(reps);}

    public int getExerciseTime(){
        return exerciseDetails.getTime();
    }

    public int getExerciseSets(){
        return exerciseDetails.getSets();
    }

    public int getExerciseReps(){
        return exerciseDetails.getReps();
    }


    public ExerciseDetails getExerciseDetails() {
        return exerciseDetails;}
    /**
     * Getter for image variable
     * @return the image
     */
    public byte[] getImage() {
        return image;
    }

    public void setExerciseDetails(ExerciseDetails exerciseDetails) {
        this.exerciseDetails = exerciseDetails;
    }
}