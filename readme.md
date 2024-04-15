# Sport Application

An application to train yourself.


## Compilation and launch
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


