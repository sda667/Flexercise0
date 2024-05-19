package view.statisticsView;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import org.jetbrains.annotations.NotNull;
import view.exerciseView.ExerciseViewController;
import view.musicView.MusicViewController;
import view.programView.ProgramViewController;
import view.sessionView.SessionViewController;

public class StatisticsViewController {
    public BorderPane statisticsMenu;
    public ScrollPane statisticsDetailsScrollPane;
    public Label statisticsDetailsLabel;
    public ScrollPane averageDetailsScrollPane;
    public Label averageDetailsLabel;
    private record parseAndAccumulate(int totalReps, int totalSets, int totalTime, int exerciseCount) {
    }
    protected ProgramViewController programViewController;
    protected ExerciseViewController exerciseViewController;
    protected SessionViewController sessionViewController;
    protected MusicViewController musicViewController;
    protected Parent statisticsRoot;

    protected StatisticsViewListener listener;

    public void setProgramViewController(ProgramViewController programViewController) { this.programViewController = programViewController; }
    public void setExerciseViewController(ExerciseViewController exerciseViewController) { this.exerciseViewController = exerciseViewController; }
    public void setSessionViewController(SessionViewController sessionViewController) { this.sessionViewController = sessionViewController; }
    public void setMusicViewController(MusicViewController musicViewController) { this.musicViewController = musicViewController; }

    public void setParent(Parent statisticsRoot) { this.statisticsRoot = statisticsRoot; }
    public void setListener(StatisticsViewListener listener) { this.listener = listener; }

    public StatisticsViewController() {
    }

    /**
     * Change view to session menu
     */
    public void showStatisticsMenu() {
        statisticsRoot.toFront();
        exerciseViewController.exerciseMenu.setVisible(false);
        programViewController.programMenu.setVisible(false);
        sessionViewController.sessionMenu.setVisible(false);
        sessionViewController.sessionDetailsScrollPane.setVisible(false);
        statisticsDetailsScrollPane.setVisible(true);
        musicViewController.musicMenu.setVisible(false);
        averageDetailsScrollPane.setVisible(true);
        statisticsMenu.setVisible(true);
        programViewController.resetDetailsLabels();
        generateStatistics();
    }

    /**
     * Generates statistics for exercises done in the sport session.
     * This method retrieves the list of exercise names, total repetitions, total sets,
     * and total time from the statistics DB.
     */
    public void generateStatistics() {
        StringBuilder statisticsListInfo = new StringBuilder();
        String[] list = listener.getExerciseNames();
        for (String exerciseName : list) {
            int reps = listener.getTotalRepetitions(exerciseName);
            int sets = listener.getTotalSets(exerciseName);
            int timer = listener.getTotalTime(exerciseName);
            statisticsListInfo.append(String.format("Exercise Name: %s%nTotal Reps: %d%nTotal Sets: %d%nTotal Time " +
                    "(seconds) : %d%n%n", exerciseName, reps,sets, timer));
        }
        this.statisticsDetailsLabel.setText(statisticsListInfo.toString());
        this.statisticsDetailsScrollPane.setVisible(true);
        generateAverageDetails();
    }

    /**
     * Generates and displays average details for exercises based on the statistics provided.
     * The method calculates the average repetitions, sets, and time per exercise and displays
     * them in the `averageDetailsLabel`.
     */
    public void generateAverageDetails() {
        String statisticsInfo = statisticsDetailsLabel.getText();
        String[] lines = statisticsInfo.split("\n");
        parseAndAccumulate result = getParseAndAccumulate(lines);
        try{
            if (result.exerciseCount() == 0){
                return;
            }
        double averageReps = (double) result.totalReps() / result.exerciseCount();
        double averageSets = (double) result.totalSets() / result.exerciseCount();
        double averageTime = (double) result.totalTime() / result.exerciseCount();

        String averageDetails = String.format(" Average Reps: %.2f%n Average Sets: %.2f%n Average Time: %.2f", averageReps, averageSets, averageTime);
        averageDetailsLabel.setText("AVERAGE STATISTICS :"+"\n" + averageDetails);
        } catch(ArithmeticException e){
            System.out.println("Division by zero is not allowed.");
        }
    }

    /**
     * Parses the statistics details from the given lines and accumulates the total
     * repetitions, sets, and time.
     * @param lines The array of strings containing the statistics details.
     */
    @NotNull
    private parseAndAccumulate getParseAndAccumulate(String[] lines) {
        int totalReps = 0;
        int totalSets = 0;
        int totalTime = 0;
        int exerciseCount = 0;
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
        parseAndAccumulate result = new parseAndAccumulate(totalReps, totalSets, totalTime, exerciseCount);
        return result;
    }

    public interface StatisticsViewListener {
        String[] getExerciseNames();
        int getTotalRepetitions(String exerciseName);
        int getTotalSets(String exerciseName);
        int getTotalTime(String exerciseName);
    }
}
