# Sport Application

An application to train yourself.


## Compilation and launch
### CLI

The compilation and management of dependencies is managed by `maven'. Thus, execute:
mvn test        # test the program
mvn package     # to generate the . jar
mvn javafx:run  # to launch the frontend application

### IntelliJ
Il faut rajouter une configuration de lancement comme suit :

Run → Edit Configurations… → + → Maven

Et mettre la commande suivante dans le champ Command line :

## external libraries

The following libraries are used:

- Junit (5.10)
- SQLite-JDBC (3.41)
- OpenJFX (19)
- Ikonli (12.3.1)
- Dotenv-Java (3.0.0)
- Spark (2.9.4)
- Gson (2.10.1)
- JJWT (0.11.5)
- JSoup (1.15.3)

