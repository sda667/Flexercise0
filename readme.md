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
   <img width="1920" height="1080" alt="Screenshot 2025-05-24 at 06 36 14" src="https://github.com/user-attachments/assets/c4743de9-b5ea-4612-9187-3d1a1719929c" />

### Create a Program
- **Personalized Programs**: Create personalized exercise programs by selecting exercises that align with your fitness objectives.
- **Flexibility**: Easily edit, add, or remove exercises from your program as your fitness journey progresses.
  <img width="1920" height="1080" alt="Screenshot 2025-05-24 at 06 36 21" src="https://github.com/user-attachments/assets/db9a7b2a-57ac-4a9e-938e-132fb17d0484" />


### Create Sessions
- **Start Your Session**: Utilize your created programs to kickstart your sporting sessions.
- **Guided Workouts**: Follow along with clear instructions and timers for each exercise to ensure proper form and maximize results.
 <img width="1920" height="1080" alt="Screenshot 2025-05-24 at 06 37 29" src="https://github.com/user-attachments/assets/f75a655e-2071-4ade-b8ea-22256702f0f9" />


### Statistics
- **Progress Insights**: Track your performance over time with detailed statistics on exercises completed, sets, reps, and duration.
- **Visual Representation**: View graphical representations of your progress to identify trends and areas for improvement.
  <img width="1920" height="1080" alt="Screenshot 2025-05-24 at 06 36 32" src="https://github.com/user-attachments/assets/59b20a4b-7b2c-42b6-a7f6-f6b3c5ae15f0" />



## Compilation and launch

### Maven

The compilation and management of dependencies is managed by `maven'. Once you clone this repository, you can run the app with:

```bash
mvn clean javafx:run
```

# Test 
You can test the code with:
```bash
mvn test 
```
Some tests might not pass if you have a preexisting database.
### Release

You can also run the app by executing the `.jar` file. For this to work you will need a file called `default.png` in the same directory as `demo.jar`. 

Download `demo.jar` from the latest release and run it with:
```bash
java -jar demo.jar
```
A `default.png` file is also provided in the release.


### IntelliJ
You can also run the app through IntelliJ by cloning this repository and launching the main function of the class `Starter` located in `src/main/java/controller/Starter.java`.


## Requirements

You may need to install the following libraries if you don't use Maven to manage the dependencies:

- Junit (5.10)
- SQLite-JDBC (3.44)
- OpenJFX (17.0.6)
- ControlsFX (11.1.2)
- Ikonli (12.3.1)
- Bootstrapfx (0.4.0)
- Hansolo (11.48)

The minimum required version of Java is 21
