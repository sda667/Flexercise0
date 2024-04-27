package controller;

public class ExerciseDetails {
    private final boolean hasTimer;
    private int time;
    private int sets;
    private int reps;

    public ExerciseDetails(boolean hasTimer,int time, int sets, int reps) {
        this.hasTimer = hasTimer;
        this.time = time;
        this.sets = sets;
        this.reps = reps;
    }

    public boolean isHasTimer() {
        return hasTimer;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getSets() {
        return sets;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public int getReps() {
        return reps;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }
}
