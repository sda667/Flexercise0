package model;

/**
 * Class which contains the information for the sets and reps or timer of an exercise
 */
public class ExerciseDetails {
    private boolean hasTimer;
    private int time;
    private int sets;
    private int reps;
    /**
        * Exercise details constructor
        * @param hasTimer whether the exercise is a timed exercise
        * @param time timer needed to perform exercise if it is timed
        * @param sets sets needed to perform exercise if it isn't timed
        * @param reps repetitions needed to perform exercise if it isn't timed

     **/
    public ExerciseDetails(boolean hasTimer,int time, int sets, int reps) {
        this.hasTimer = hasTimer;
        this.time = time;
        this.sets = sets;
        this.reps = reps;
    }


    /**
     * Getter for hasTimer variable
     * @return whether the exercise uses a timer
     */
    public boolean getHasTimer() {
        return hasTimer;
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
     * Setter for time variable
     * @param time time needed to perform the exercise
     */
    public void setTime(int time) {
        this.time = time;
    }
}
