package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;
import view.DisplayController;

import java.io.IOException;
import java.util.List;

public class MainController extends Application implements DisplayController.DisplayListener {
    private DisplayController displayController;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/view/hello-view.fxml"));
        Parent root = fxmlLoader.load();
        displayController = fxmlLoader.getController();
        displayController.setListener(this);
        Scene scene = new Scene(root, 1000, 800);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException {
        Exercise exercise = new Exercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
        ExerciseDatabase db = new ExerciseDatabase();
        db.addNewExercise(exercise.getName(), new String[]{String.valueOf(exercise.getMuscles())},exercise.getDescription() ,exercise.getDifficulty(),exercise.hasTimer(),exercise.getTime(), exercise.getSets(), exercise.getReps());
        displayController.addExercise(exercise);
    }

    public void saveProgram(String programName, String description, int difficulty, int pause, Label programExerciseListLabel) throws DatabaseException {
        Program program = new Program(programName, description, difficulty, pause);
        program.setExerciseList(programExerciseListLabel.getText().split("\n"));

        ProgramDatabase db = new ProgramDatabase();
        //db.addNewProgram(program.getName(), program.getExerciseList(), program.getDescription(), difficulty, pause);
        // TODO changer l'ajout a la db de progm a maincontroller
        program.setProgramExercises();
        displayController.addProgram(program);
    }
}
