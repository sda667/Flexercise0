package view.statisticsView;

import controller.DatabaseException;
import controller.SessionController;
import controller.StatisticsController;


import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import model.database.ExerciseDatabase;
import model.database.StatisticDatabase;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;
import model.Exercise;
import model.Program;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Collectors;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import view.exerciseView.ExerciseViewController;
import view.programView.ProgramViewController;

public class StatisticsViewController {

    public VBox statisticsMenu;
    public ScrollPane statisticsDetailsScrollPane;
    public Label statisticsDetailsLabel;
    public ScrollPane averageDetailsScrollPane;
    public Label averageDetailsLabel;
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected SessionViewController sessionViewController;
    protected Parent statisticsRoot;
    protected StatisticsController listener;

    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }
    public void setParent(Parent statisticsRoot) { this.statisticsRoot = statisticsRoot; }
    public void setListener(StatisticsController listener) { this.listener = listener; }

    int currentExerciseIndex = 0;
    public StatisticsViewController() {}

    /**
     * Change view to session menu
     */
    public void showStatisticsMenu() throws DatabaseException {
        statisticsRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        statisticsDetailsScrollPane.setVisible(true);
        averageDetailsScrollPane.setVisible(true);
        statisticsMenu.setVisible(true);
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
//        exerciseViewController.newExercisePane.setVisible(false);
//        programViewController.newProgramPane.setVisible(false);
        programViewController.resetDetailsLabels();
        generateStatistics();
    }

    /**
     * Generates statistics for exercises done in the sport session.
     * This method retrieves the list of exercise names, total repetitions, total sets,
     * and total time from the statistics DB.
     * @throws DatabaseException if there is an issue accessing the database
     */
    public void generateStatistics() throws DatabaseException {
        StringBuilder statisticsListInfo = new StringBuilder();
        String[] list = listener.getExerciseNames();
        StatisticDatabase statisticDatabase = new StatisticDatabase();
        for (String exerciseName : list) {
//            int reps = listener.getTotalRepetitions(exerciseName);
//            int sets = listener.getTotalSets(exerciseName);
//            int time = listener.getTotalTime(exerciseName);
            //TODO need to be worked with the listner
            int reps = statisticDatabase.getTotalRepetitions(exerciseName);
            int sets = statisticDatabase.getTotalSets(exerciseName);
            int time = statisticDatabase.getTotalTime(exerciseName);
            System.out.println("reps : "+ reps + "sets : "+ sets + "time :" + time);
            statisticsListInfo.append(String.format("Exercises Name: %s%nTotal Reps: %d%nTotal Sets: %d%nTotal Time (seconds) : %d%n%n",exerciseName,
                        reps,sets, time));
        }
        this.statisticsDetailsLabel.setText(statisticsListInfo.toString());
        this.statisticsDetailsScrollPane.setVisible(true);
        generateAverageDetails();
    }

    public void generateAverageDetails() {
        int totalReps = 0;
        int totalSets = 0;
        int totalTime = 0;
        int exerciseCount = 0;

        String statisticsInfo = statisticsDetailsLabel.getText();
        String[] lines = statisticsInfo.split("\n");

        for (String line : lines) {
            if (line.startsWith("Total Reps:")) {
                int reps = Integer.parseInt(line.split(":")[1].trim());
                totalReps += reps;
            } else if (line.startsWith("Total Sets:")) {
                int sets = Integer.parseInt(line.split(":")[1].trim());
                totalSets += sets;
                exerciseCount++;
            } else if(line.startsWith("Total Time (seconds) :")) {
                int timer = Integer.parseInt(line.split(":")[1].trim());
                totalTime += timer;
                exerciseCount++;
            }
        }

        double averageReps = (double) totalReps / exerciseCount;
        double averageSets = (double) totalSets / exerciseCount;
        double averageTime = (double) totalTime / exerciseCount;

        String averageDetails = String.format("Average Reps: %.2f%nAverage Sets: %.2f%nAverage Time: %.2f", averageReps, averageSets, averageTime);
        averageDetailsLabel.setText("Average details :"+"\n" + averageDetails);
    }


}
