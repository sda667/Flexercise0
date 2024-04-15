# FleXercise

FleXercise revolutionizes your fitness routine by allowing you to create personalized exercise programs tailored to your goals.  
With intuitive customization options and guided workouts, achieving your fitness objectives has never been easier.    
Track your progress with detailed statistics and visual representations, empowering you to stay motivated and focused on your journey.   
Join the FleXercise community today and elevate your fitness experience.
## Features
### Create an Exercise
- **Customization**: Choose from a wide range of exercises categorized by the muscles they target. 
- **Time Management**: Specify the duration of each exercise to match your cardio.
- **Sets and Reps**: Set the number of sets and repetitions for each exercise to match your fitness level.
- **Difficulty**: Set the difficulty of the exercise based on your ease when exercising
### Create a Program
- **Personalized Programs**: Create personalized exercise programs by selecting exercises that align with your fitness objectives.
- **Flexibility**: Easily edit, add, or remove exercises from your program as your fitness journey progresses.

### Create Sessions
- **Start Your Session**: Utilize your created programs to kickstart your sporting sessions.
- **Guided Workouts**: Follow along with clear instructions and timers for each exercise to ensure proper form and maximize results.

### Statistics
- **Progress Insights**: Track your performance over time with detailed statistics on exercises completed, sets, reps, and duration.
- **Visual Representation**: View graphical representations of your progress to identify trends and areas for improvement.


## Compilation and launch

## Release

Download demo.jet file from the latest release.
Launch .jar with command "java -jar demo.jar"

### CLI

The compilation and management of dependencies is managed by `maven'. Thus, execute:
delete the file database.db before running


```bash
mvn test        # test the program
mvn package     # to generate the . jar
mvn javafx:run  # to launch the frontend application
```
### IntelliJ
You must add a launch configuration as follows:

`Run` → `Edit Configurations…` → `+` → `Maven`

And put the following command in the `Command Line Field` like :

```bash
javafx:run
```
and in the maven interface (delete database.db file before running):

`Build` → `Build Artifacts` → `demo:jar` → `Build`

to run the jar file right click and run in the :

`out` → `artifacts` → `demo_jar` → `demo.jar`


## external libraries

The following libraries are used:

- Junit (5.10)
- SQLite-JDBC (3.44)
- OpenJFX (17.0.6)
- ControlsFX (11.1.2)
- Ikonli (12.3.1)
- Bootstrapfx (0.4.0)


