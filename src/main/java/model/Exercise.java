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
    private boolean hasTimer;
    private int time;
    private int sets;
    private int reps;
    private byte[] image;

    /**
     * Exercise constructor
     * @param name name of exercise
     * @param description description of exercise
     * @param difficulty difficulty of exercise
     * @param muscles muscles used by exercise
     * @param hasTimer whether the exercise is a timed exercise
     * @param time timer needed to perform exercise if it is timed
     * @param sets sets needed to perform exercise if it isn't timed
     * @param reps repetitions needed to perform exercise if it isn't timed
     */
    public Exercise(String name, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps, byte[] image){
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
        this.muscles = muscles != null ? muscles : new ArrayList<>();
        this.hasTimer = hasTimer;
        this.time = time;
        this.sets = sets;
        this.reps = reps;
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


    /**
     * Setter for timer variable
     * @param hasTimer whether exercise uses a timer
     */
    public void setHasTimer(boolean hasTimer) {
        this.hasTimer = hasTimer;
    }


    /**
     * Getter for reps variable
     * @return repetitions needed to perform the exercise
     */
    public int getReps() {
        return reps;
    }


    /**
     * Setter for reps variable
     * @param reps repetitions needed to perform the exercise
     */
    public void setReps(int reps) {
        this.reps = reps;
    }


    /**
     * Setter for sets variable
     * @return sets needed to perform the exercise
     */
    public int getSets() {
        return sets;
    }


    /**
     * Setter for sets variable
     * @param sets sets needed to perform the exercise
     */
    public void setSets(int sets) {
        this.sets = sets;
    }


    /**
     * Getter for time variable
     * @return time needed to perform the exercise
     */
    public int getTime() {
        return time;
    }

    /**
     * Getter for image variable
     * @return the image
     */
    public byte[] getImage() {
        return image;
    }
    /**
     * Setter for time variable
     * @param time time needed to perform the exercise
     */
    public void setTime(int time) {
        this.time = time;
    }


    /**
     * Getter for hasTimer variable
     * @return whether the exercise uses a timer
     */
    public boolean hasTimer() {
        return hasTimer;
    }
}