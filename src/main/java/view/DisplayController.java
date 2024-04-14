package view;

import controller.DatabaseException;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import model.Exercise;
import model.ExerciseDatabase;
import model.Program;
import model.ProgramDatabase;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Collectors;


public class DisplayController{
    public TextField programPauseTextField;
    public TextField exerciseSetsTextField;
    public TextField exerciseTimerTextField;
    public TextField exerciseRepsTextField;
    public CheckBox exerciseTimerCheckbox;
    public Button exerciseModifyButton;
    public Button programModifyButton;
    public VBox sessionMenu;
    public Button programStartButton;
    public MenuBar menuBar;
    public VBox statisticsMenu;
    public GridPane statisticGrid;
    public Label statisticDetailsLabel;
    @FXML
    private GridPane programGrid;
    @FXML
    private Label exerciseMusclesSelected;
    @FXML
    private GridPane exerciseGrid;
    @FXML
    private VBox exerciseMenu;
    @FXML
    private VBox programMenu;
    @FXML
    private Label exerciseDetailsLabel;
    @FXML
    private Label programDetailsLabel;
    @FXML
    private VBox newExercisePane;
    @FXML
    private VBox newProgramPane;
    @FXML
    private TextField exerciseNameTextField;
    @FXML
    private TextField exerciseWorkedMusclesTextField;
    @FXML
    private TextArea exerciseDescriptionTextArea;
    @FXML
    private ComboBox<String> exerciseDifficultyComboBox;
    @FXML
    private TextField programNameTextField;
    @FXML
    private TextArea programDescriptionTextArea;
    @FXML
    private ComboBox<String> programExerciseListComboBox;
    @FXML
    private Label programExerciseListLabel;
    @FXML
    private ComboBox<String> programDifficultyComboBox;
    @FXML
    private ListView<String> exerciseListView;
    @FXML
    private Label sessionDetailsLabel;


    private Exercise lastExerciseSelected;
    private Program lastProgramSelected;
    private final List<Exercise> exercises = new ArrayList<>();
    private final List<Program> programs = new ArrayList<>();
    private String autoCompleteVariable = "";
    private String musclesUsed;
    private List<String> muscles = new ArrayList<>();
    private int exerciseCurrentColumnIndex = 0;
    private int exerciseCurrentRowIndex = 0;
    private int programCurrentColumnIndex = 0;
    private int programCurrentRowIndex = 0;
    private ExerciseDatabase exerciseDatabase = new ExerciseDatabase();
    private ProgramDatabase programDatabase = new ProgramDatabase();

    private DisplayListener listener;

    public void setListener(DisplayListener listener) {
        this.listener = listener;
    }

    public interface DisplayListener {
        void saveExercise(String exerciseName, String description, String difficulty, List<String> muscles, boolean hasTimer, int time, int sets, int reps) throws DatabaseException;

        void saveProgram(String programName, String programDescription, int programDifficulty, int pause, Label programExerciseListLabel) throws DatabaseException;
    }

    /**
     * Connects to database and performs all initializing functions
     */
    @FXML
    public void initialize() throws DatabaseException {
        setupMusclesSuggestions();
        timerCheck();
        initializeComboBox();
        initialiseExercisesFromDatabaseToGrid();
        initialiseProgramFromDatabase();
    }

    /**
     * Set up the muscles suggestions
     */
    private void setupMusclesSuggestions() throws DatabaseException {
        List<String> suggestions = getSuggestions();
        ListView<String> suggestionListView = new ListView<>(FXCollections.observableArrayList(suggestions));
        setupMusclesAutoCompletion(suggestionListView);
        Popup suggestionPopup = new Popup();
        suggestionPopup.setAutoHide(true);
        suggestionPopup.getContent().add(suggestionListView);
        suggestionListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && !muscles.contains(newValue)) {
                muscles.add(newValue);
                musclesUsed += newValue + '\n';
            }
            exerciseMusclesSelected.setText(musclesUsed);
            suggestionPopup.hide();
        });
        exerciseWorkedMusclesTextField.setOnMouseClicked(event -> suggestionPopup.show(exerciseWorkedMusclesTextField, event.getScreenX(), event.getScreenY()));
    }

    /**
     * Set up the listener of worked muscles text field
     *
     * @param suggestionListView List of default muscles
     */
    private void setupMusclesAutoCompletion(ListView<String> suggestionListView) {
        exerciseWorkedMusclesTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            autoCompleteVariable = newValue;
            try {
                filterMusclesSuggestions(autoCompleteVariable, suggestionListView);
            } catch (DatabaseException e) {
                throw new RuntimeException(e);
            }
        });
    }

    /**
     * Listens for changes in the timer checkbox. If the timer checkbox is selected, it disables the sets and
     * reps text fields and enables the time text field. If the timer checkbox is deselected, it
     * disables the time text field and enables the sets and reps text fields.
     */
    private void timerCheck() {
        exerciseTimerCheckbox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                exerciseSetsTextField.setDisable(true);
                exerciseRepsTextField.setDisable(true);
                if (exerciseTimerTextField.isDisable()) {
                    exerciseTimerTextField.setDisable(false);
                }
            } else {
                exerciseTimerTextField.setDisable(true);
                if (exerciseSetsTextField.isDisable() || exerciseRepsTextField.isDisable()) {
                    exerciseSetsTextField.setDisable(false);
                    exerciseRepsTextField.setDisable(false);
                }
            }
        });

    }

    /**
     * Filter the list of suggestions muscles
     *
     * @param filter             The letter in the text field of muscle
     * @param suggestionListView List of the default muscles
     */
    private void filterMusclesSuggestions(String filter, @NotNull ListView<String> suggestionListView) throws DatabaseException {
        List<String> filteredSuggestions = getSuggestions().stream()
                .filter(suggestion -> suggestion.toLowerCase().startsWith(filter.toLowerCase()))
                .collect(Collectors.toList());
        suggestionListView.setItems(FXCollections.observableArrayList(filteredSuggestions));
    }

    /**
     * create the exercise databased and add the default muscles in
     *
     * @return List of default muscles suggestions
     */
    @NotNull
    private List<String> getSuggestions() throws DatabaseException {

        // Add a listener to the textProperty of workedMusclesTextField
        String[] muscles_list = {"Pectoralis major", "Latissimus dorsi", "Deltoids", "Biceps", "Triceps", "Rectus abdominis",
                "Obliques", "Quadriceps", "Hamstrings", "Gluteus maximus", "Gastrocnemius", "Soleus", "Trapezius",
                "Rhomboids", "Erector spinae", "Serratus anterior", "Transverse abdominis", "Adductors", "Abductor muscles",
                "Tibialis anterior"};
        exerciseDatabase.addFirstExercise("FirstTest", muscles_list, "Blank Exercise", "Easy", true, 10, 0, 0);

        //List<String> suggestions = new ArrayList<>(Arrays.asList("Biceps","Triceps","Quadriceps","Hamstrings"));
        return Arrays.asList(exerciseDatabase.getAllMuscles());
    }

    /**
     * Opens side pane on the left of the window to add new exercises
     */
    @FXML
    protected void showNewExercisePane() {
        newProgramPane.setVisible(false);
        this.resetExerciseFields();
        newExercisePane.setVisible(true);
        exerciseTimerTextField.setDisable(true);
    }

    /**
     * Closes side pane on the left of the window to add new exercises
     */
    @FXML
    protected void hideNewExercisePane() {
        newExercisePane.setVisible(false);
        this.resetExerciseFields();
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void showNewProgramPane() {
        newExercisePane.setVisible(false);
        this.resetProgramFields();
        newProgramPane.setVisible(true);
    }

    /**
     * Opens side pane on the left of the window to add new programs
     */
    @FXML
    protected void hideNewProgramPane() {
        newProgramPane.setVisible(false);
        this.resetProgramFields();
    }

    /**
     * Check if the field is empty
     *
     * @param field The field who check
     * @return True if empty
     */
    private boolean isFieldEmpty(TextInputControl field) {
        if (field.getText().isEmpty()) {
            field.setStyle("-fx-border-color: red;");
            return true;
        } else {
            field.setStyle("-fx-border-color: lightgreen;");
            return false;
        }
    }

    /**
     * Check if the combobox is empty
     *
     * @param box The combobox who check
     * @return True if empty
     */
    private boolean isComboEmpty(ComboBox<String> box) {
        if (box.getValue() == null || box.getValue().isEmpty()) {
            box.setStyle("-fx-border-color: red;");
            return true;
        } else {
            try {
                box.setStyle("-fx-border-color: lightgreen;");
            } catch (NumberFormatException e) {
                box.setStyle("-fx-border-color: red;");
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if all fields for new exercise creation are filled
     *
     * @return true if any field is empty, false otherwise
     */
    @FXML
    protected boolean isAnyExerciseFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= isFieldEmpty(exerciseNameTextField);
        isAnyFieldEmpty |= isFieldEmpty(exerciseDescriptionTextArea);
        isAnyFieldEmpty |= isComboEmpty(exerciseDifficultyComboBox);
        if (exerciseTimerCheckbox.isSelected()) {
            isAnyFieldEmpty |= isFieldEmpty(exerciseTimerTextField);
        } else {
            System.out.println("asdasd");
            isAnyFieldEmpty |= isFieldEmpty(exerciseSetsTextField);
            isAnyFieldEmpty |= isFieldEmpty(exerciseRepsTextField);
        }

        return isAnyFieldEmpty;
    }

    /**
     * Adds a new exercise to the list of exercises, updates the exercise list combo box,
     * updates the exercise grid, and resets the exercise fields.
     *
     * @param currentExercise The exercise to be added.
     */
    @FXML
    public void addExercise(Exercise currentExercise) throws DatabaseException {
        this.exercises.add(currentExercise);
        this.addExerciseListComboBox(currentExercise);
        this.updateExerciseGrid();
        resetExerciseFields();
    }


    /**
     * Gather inputs and save exercise
     */
    @FXML
    protected void saveExercise() throws DatabaseException {
        if (!isAnyExerciseFieldEmpty()) {
            String exerciseName = exerciseNameTextField.getText();
            String description = exerciseDescriptionTextArea.getText();
            String difficulty = exerciseDifficultyComboBox.getValue();
            boolean hasTimer = exerciseTimerCheckbox.isSelected();
            int sets = 0;
            int reps = 0;
            int time = 0;
            if (hasTimer) {
                time = Integer.parseInt(exerciseTimerTextField.getText());

            } else {
                sets = Integer.parseInt(exerciseSetsTextField.getText());
                reps = Integer.parseInt(exerciseRepsTextField.getText());

            }
            listener.saveExercise(exerciseName, description, difficulty, muscles, hasTimer, time, sets, reps);
        }
    }

    /**
     * Checks if exercise list for new program is empty and changes border color to green or red accordingly
     *
     * @return true if exercise list for new program is empty, else false
     */
    @FXML
    protected boolean isProgramListLabelEmpty() {
        if (programExerciseListLabel.getText().isEmpty()) {
            programExerciseListComboBox.setStyle("-fx-border-color: red;");
            return true;
        } else {
            programExerciseListComboBox.setStyle("-fx-border-color: lightgreen;");
        }
        return false;
    }

    /**
     * Checks if all fields for new program creation are filled
     *
     * @return true if any fields is empty, false otherwise
     */
    @FXML
    protected boolean isAnyProgramFieldEmpty() {
        boolean isAnyFieldEmpty = false;
        isAnyFieldEmpty |= isFieldEmpty(programNameTextField);
        isAnyFieldEmpty |= isFieldEmpty(programPauseTextField);
        isAnyFieldEmpty |= isFieldEmpty(programDescriptionTextArea);
        isAnyFieldEmpty |= isProgramListLabelEmpty();
        isAnyFieldEmpty |= isComboEmpty(programDifficultyComboBox);
        return isAnyFieldEmpty;
    }

    /**
     * Adds a new program to the list of programs and updates the UI grid accordingly
     * and also resets the program fields of the menu after adding the program.
     *
     * @param currentProgram The program to be added.
     */
    @FXML
    public void addProgram(Program currentProgram) {
        this.programs.add(currentProgram);
        this.addProgramToGrid(currentProgram);
        resetProgramFields();
    }


    /**
     * Gather inputs and save program
     */
    @FXML
    protected void saveProgram() throws DatabaseException {
        /*
        Check if any field is empty and if not, add the program to the list
         */
        if (!isAnyProgramFieldEmpty()) {
            String programName = programNameTextField.getText();
            String programDescription = programDescriptionTextArea.getText();
            int programDifficulty = Integer.parseInt(programDifficultyComboBox.getValue());
            int pause = Integer.parseInt(programPauseTextField.getText());
            listener.saveProgram(programName, programDescription, programDifficulty, pause, programExerciseListLabel);
        }
        //Show the program menu
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);


    }

    /**
     * Reset all previous inputs for a clean interface in the exercise menu
     */
    private void resetExerciseFields() {
        exerciseNameTextField.setText("");
        exerciseWorkedMusclesTextField.clear();
        muscles = new ArrayList<>();
        exerciseDescriptionTextArea.setText("");
        exerciseDifficultyComboBox.getSelectionModel().clearSelection();
        exerciseMusclesSelected.setText("");
        musclesUsed = "";
        exerciseDifficultyComboBox.setStyle("");
        exerciseDescriptionTextArea.setStyle("");
        exerciseNameTextField.setStyle("");
        exerciseWorkedMusclesTextField.setStyle("");
        exerciseSetsTextField.setText("");
        exerciseSetsTextField.setStyle("");
        exerciseRepsTextField.setText("");
        exerciseRepsTextField.setStyle("");
        exerciseTimerCheckbox.setSelected(false);
        exerciseTimerTextField.setText("");
        exerciseTimerTextField.setStyle("");
        exerciseSetsTextField.setDisable(false);
        exerciseRepsTextField.setDisable(false);
        exerciseTimerTextField.setDisable(false);


    }

    /**
     * Reset all previous inputs for a clean interface in the program menu
     */
    private void resetProgramFields() {
        programNameTextField.setText("");
        programDescriptionTextArea.setText("");
        programDifficultyComboBox.getSelectionModel().clearSelection();
        programDifficultyComboBox.setStyle("");
        programDescriptionTextArea.setStyle("");
        programNameTextField.setStyle("");
        programExerciseListComboBox.setStyle("");
        programExerciseListLabel.setText("");
        programPauseTextField.setStyle("");
        programPauseTextField.setText("");
        programExerciseListComboBox.setValue("");
    }

    /**
     * Remove exercise and program details from interface
     */
    private void resetDetailsLabels() {
        programDetailsLabel.setText("");
        exerciseDetailsLabel.setText("");
    }

    /**
     * Add an exercise to the grid in the exercise menu
     *
     * @param newExercise Exercise being added
     */
    private void addExerciseToGrid(Exercise newExercise) {
        if (!Objects.equals(newExercise.getName(), "FirstTest")) {
            Button newExerciseButton = new Button(newExercise.getName());
            newExerciseButton.setPrefWidth(100);
            newExerciseButton.setPrefHeight(100);

            newExerciseButton.setOnAction(e -> showExerciseDetails(newExercise));

            // Add the new button to the GridPane at the current column and row indices
            GridPane.setColumnIndex(newExerciseButton, this.exerciseCurrentColumnIndex);
            GridPane.setRowIndex(newExerciseButton, this.exerciseCurrentRowIndex);
            exerciseGrid.getChildren().add(newExerciseButton);

            // Update the column and row indices for the next button
            exerciseCurrentColumnIndex++;
            if (exerciseCurrentColumnIndex >= 5) {
                exerciseCurrentColumnIndex = 0;
                exerciseCurrentRowIndex++;
            }
        }
    }

    /**
     * Initializes the exercises from the database and display in the GridPane for each exercise.
     */
    private void initialiseExercisesFromDatabaseToGrid() throws DatabaseException {
        try {
            String[] nameEx = exerciseDatabase.getExerciseNames();
            for (String ex : nameEx) {
                if (!Objects.equals(ex, "FirstTest")) {
                    Button newExerciseButton = new Button(ex);
                    newExerciseButton.setPrefWidth(100);
                    newExerciseButton.setPrefHeight(100);

                    // Set the action for the button to show exercise details
                    newExerciseButton.setOnAction(e -> {

                        Exercise selectedExercise = null;
                        try {
                            selectedExercise = exerciseDatabase.getExerciseByName(ex);
                        } catch (DatabaseException exc) {
                            throw new RuntimeException(exc);
                        }
                        showExerciseDetails(selectedExercise);
                    });
                    // Add the new button to the GridPane at the current column and row indices
                    GridPane.setColumnIndex(newExerciseButton, this.exerciseCurrentColumnIndex);
                    GridPane.setRowIndex(newExerciseButton, this.exerciseCurrentRowIndex);
                    exerciseGrid.getChildren().add(newExerciseButton);

                    // Update the column and row indices for the next button
                    exerciseCurrentColumnIndex++;
                    if (exerciseCurrentColumnIndex >= 5) {
                        exerciseCurrentColumnIndex = 0;
                        exerciseCurrentRowIndex++;
                    }
                }
            }
        } catch (DatabaseException e) {
            System.out.println("An error occurred when retrieving the exercises in the DB: " + e.getMessage());
            throw new DatabaseException("An error occurred when retrieving the exercises in the DB. Please reload the program", e);
        }
    }


    /**
     * Reload exercise grid with all existing exercises
     */
    private void updateExerciseGrid() throws DatabaseException {
        exerciseCurrentColumnIndex = 0;
        exerciseCurrentRowIndex = 0;
        exerciseGrid.getChildren().clear();
        List<Exercise> exercises = exerciseDatabase.getExercises();

        for (Exercise exercise : exercises) {
            addExerciseToGrid(exercise);
            System.out.println(exercise.hasTimer());
        }
    }

    /**
     * Reload program grid with all existing exercises
     */
    private void updateProgramGrid() {
        programCurrentColumnIndex = 0;
        programCurrentRowIndex = 0;
        programGrid.getChildren().clear();
        for (Program program : programs) {
            addProgramToGrid(program);
        }
    }


    /**
     * Add a program to the grid in the program menu
     *
     * @param newProgram Program being added
     */
    private void addProgramToGrid(Program newProgram) {
        Button newProgramButton = new Button(newProgram.getName());
        newProgramButton.setPrefWidth(200);
        newProgramButton.setPrefHeight(200);

        newProgramButton.setOnAction(e -> showProgramDetails(newProgram));

        // Add the new button to the GridPane at the current column and row indices
        GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
        GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
        programGrid.getChildren().add(newProgramButton);

        // Update the column and row indices for the next button
        programCurrentColumnIndex++;
        if (programCurrentColumnIndex >= 3) {
            programCurrentColumnIndex = 0;
            programCurrentRowIndex++;
        }
    }


    /**
     * Initializes the programs from the database and create a button in the exercises grid of the exercise menu.
     */
    private void initialiseProgramFromDatabase() throws DatabaseException {
        try {
            String[] nameProgram = programDatabase.getAllPrograms();
            for (String program : nameProgram) {
                    Button newProgramButton = new Button(program);
                    newProgramButton.setPrefWidth(200);
                    newProgramButton.setPrefHeight(200);
                    // Set the action for the button to show exercise details
                    newProgramButton.setOnAction(e -> {
                    Program selectedProgram = null;
                    try {
                        selectedProgram = programDatabase.getProgramByName(program);
                    } catch (DatabaseException exc) {
                        throw new RuntimeException(exc);
                    }
                    showProgramDetails(selectedProgram);
                });
                    // Add the new button to the GridPane at the current column and row indices
                    GridPane.setColumnIndex(newProgramButton, this.programCurrentColumnIndex);
                    GridPane.setRowIndex(newProgramButton, this.programCurrentRowIndex);
                    programGrid.getChildren().add(newProgramButton);

                    // Update the column and row indices for the next button
                    programCurrentColumnIndex++;
                    if (programCurrentColumnIndex >= 3) {
                        programCurrentColumnIndex = 0;
                        programCurrentRowIndex++;
                    }
            }
        } catch (DatabaseException e) {
            System.out.println("An error occurred when retrieving the programs in the DB: " + e.getMessage());
            throw new DatabaseException("An error occurred when retrieving the programs in the DB. Please reload the program", e);
        }
    }


        /**
     * Show details of an exercise on the app
     * @param selectedExercise Exercise with the details to be shown
     */
    private void showExerciseDetails(Exercise selectedExercise) {
        exerciseDetailsLabel.setText("Name : " + selectedExercise.getName() + "\n" +
                "Description : " + selectedExercise.getDescription() + "\n" +
                "Muscles : " + selectedExercise.getMuscles() + "\n" +
                "Difficulty : " + selectedExercise.getDifficulty()+ "\n" +
                "Timer : " + selectedExercise.hasTimer()+ "\n" +
                "Time : " + selectedExercise.getTime()+ "\n" +
                "Sets : " + selectedExercise.getSets()+ "\n" +
                "Reps : " + selectedExercise.getReps())
        ;
        exerciseModifyButton.setVisible(true);
        lastExerciseSelected = selectedExercise;
    }

    /**
     * Show details of a program on the app
     * @param selectedProgram Program with the details to be shown
     */
    private void showProgramDetails(Program selectedProgram) {
        programDetailsLabel.setText("Name : " + selectedProgram.getName() + "\n" +
                "Description : " + selectedProgram.getDescription() + "\n" +
                "Exercise list : " + Arrays.toString(selectedProgram.getExerciseListNames()) + "\n" +
                "Difficulty : " + selectedProgram.getDifficulty() + "\n" +
                "Pause time : " + selectedProgram.getPause());
        programModifyButton.setVisible(true);
        programStartButton.setVisible(true);
        lastProgramSelected = selectedProgram;
    }


    /**
     * Change view to program menu
     */
    public void showProgramSession() throws DatabaseException {
        /*
        exerciseMenu.setVisible(false);
        programMenu.setVisible(false);
        sessionMenu.setVisible(true);
        statisticsMenu.setVisible(false);
        newExercisePane.setVisible(false);
        newProgramPane.setVisible(false);
        this.resetDetailsLabels();

        if (lastProgramSelected.getProgramExercises().isEmpty()){
            System.out.println(Arrays.toString(lastProgramSelected.getExerciseListNames()));
        }
        for (String exercise:lastProgramSelected.getExerciseListNames())
            System.out.println(exercise);

        ObservableList<Exercise> ExerciseProgramSelected = lastProgramSelected.getProgramExercises().getItems();
        sessionDetailsLabel.setText("Program " + lastProgramSelected.getName()+ " details :");
        exerciseListView.getItems().clear();
        //exerciseListView.getItems().addAll(String.valueOf(ExerciseProgramSelected));
        for (Exercise exercise : ExerciseProgramSelected) {
            // Exercise formatting
            String exerciseInfo = String.format("Name: %s, Time: %d, Reps: %d, , Sets: %d",
                    exercise.getName(), exercise.getReps(), exercise.getTime(), exercise.getSets());
            // Adding each exercise to ListView
            exerciseListView.getItems().add(exerciseInfo);
        }

        System.out.println("lastProgramSelected : "+lastProgramSelected.getName());
        System.out.println("Liste exercise : ");
        for (Exercise ex: lastProgramSelected.getProgramExercises()){
            System.out.println("ex name : " + ex.getName());
            System.out.println("Timer : " + ex.getTime());
            System.out.println("Sets : " + ex.getSets());
            System.out.println("Resps : " + ex.getReps());
        }

         */
    }


    /**
     * Change view to program menu
     */
    public void showProgramMenu() {
        exerciseMenu.setVisible(false);
        programMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        programModifyButton.setVisible(false);
        programStartButton.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Change view to exercise menu
     */
    public void showExerciseMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(true);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(false);
        exerciseModifyButton.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Change view to exercise menu
     */
    public void showStatisticsMenu() {
        programMenu.setVisible(false);
        exerciseMenu.setVisible(false);
        sessionMenu.setVisible(false);
        statisticsMenu.setVisible(true);
        exerciseModifyButton.setVisible(false);
        this.resetDetailsLabels();
    }

    /**
     * Add new exercise to list of known exercises that can be selected when creating a program
     * @param newExercise Exercise to be added
     */
    private void addExerciseListComboBox(Exercise newExercise)  {

        ObservableList<String> items = programExerciseListComboBox.getItems();
        items.add(newExercise.getName());
    }

    /**
     * Delete exercise from list of known exercises that can be selected when creating a program
     * @param oldExercise Exercise to be deleted
     */
    private void deleteExerciseListComboBox(Exercise oldExercise)  {

        ObservableList<String> items = programExerciseListComboBox.getItems();
        items.remove(oldExercise.getName());
    }

    private void initializeComboBox() throws DatabaseException {
        String[] allExcerciceDb = exerciseDatabase.getExerciseNames();
        programExerciseListComboBox.getItems().addAll(allExcerciceDb);
    }


    /**
     * Visually update which exercises have been selected for a program
     */
    public void updateSelectedExercisesList(){
        programExerciseListLabel.setText(programExerciseListLabel.getText() + programExerciseListComboBox.getValue() + "\n");
    }

    /**
     * Modify an already existing exercise by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyExercise() throws DatabaseException {
        showNewExercisePane();
        exerciseNameTextField.setText(lastExerciseSelected.getName());
        exerciseDescriptionTextArea.setText(lastExerciseSelected.getDescription());
        exerciseDifficultyComboBox.setValue(lastExerciseSelected.getDifficulty());
        exerciseTimerCheckbox.setSelected(lastExerciseSelected.hasTimer());
        exerciseTimerTextField.setText(String.valueOf(lastExerciseSelected.getTime()));
        exerciseSetsTextField.setText(String.valueOf(lastExerciseSelected.getSets()));
        exerciseRepsTextField.setText(String.valueOf(lastExerciseSelected.getReps()));
        exercises.remove(lastExerciseSelected);
        exerciseDatabase.deleteExercise(lastExerciseSelected.getName());
        this.deleteExerciseListComboBox(lastExerciseSelected);
        exerciseModifyButton.setVisible(false);
        resetDetailsLabels();
        updateExerciseGrid();
    }

    /**
     * Modify an already existing program by deleting it and creating a new one
     * with prefilled fields from the previous one
     */
    public void modifyProgram() throws DatabaseException {
        showNewProgramPane();
        programNameTextField.setText(lastProgramSelected.getName());
        programDescriptionTextArea.setText(lastProgramSelected.getDescription());
        programPauseTextField.setText(String.valueOf(lastProgramSelected.getPause()));
        programDifficultyComboBox.setValue(String.valueOf(lastProgramSelected.getDifficulty()));
        programs.remove(lastProgramSelected);
        programDatabase.deleteProgram(lastProgramSelected.getName());
        programStartButton.setVisible(false);
        programModifyButton.setVisible(false);
        resetDetailsLabels();
        updateProgramGrid();
    }
}
