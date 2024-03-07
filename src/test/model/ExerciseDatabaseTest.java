package ulb.model;
import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ExerciseDatabaseTest {

    @Test
    public void testCreateExerciseTable() {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        assertTrue("La table 'Exercises' n'a pas été créée.", tableExists("Exercises"));
    }
    private boolean tableExists(String tableName) {
        try (Connection conn = DriverManager.getConnection(url)) {
            DatabaseMetaData meta = conn.getMetaData();
            ResultSet resultSet = meta.getTables(null, null, tableName, new String[]{"TABLE"});
            return resultSet.next(); // La table existe si le ResultSet a au moins une ligne
        } catch (SQLException e) {
            System.out.println("An error occurred during the test: " + e.getMessage());
            return false;
        }
    }


    @Test
    public void testAddDeleteExercise() {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.createExerciseTable();
        String name = "TestExercise";
        String description = "Test description";
        String difficulty = "Easy";

        app.addNewExercise(name, description, difficulty);
        assertTrue("L'exercice n'a pas été ajouté.", app.exerciseExists(name));
        app.deleteExercise(name);
        assertFalse("L'exercice n'a pas été supprimé.", app.exerciseExists(name));
    }
    private boolean exerciseExists(String exerciseName) {
        String sql = "SELECT COUNT(*) FROM Exercises WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, exerciseName);
            ResultSet resultSet = pstmt.executeQuery();
            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                return count > 0; // Retourne true si au moins un exercice avec ce nom existe
            }
        } catch (SQLException e) {
            System.out.println("An error occurred during the test: " + e.getMessage());
        }
        return false;
    }


    @Test
    public void testArrayToString() {
        // Test avec un tableau de chaînes
        String[] inputArray1 = {"abc", "def", "ghi"};
        String result1 = arrayToString(inputArray1);
        assertEquals("abc,def,ghi", result1);

        // Test avec un tableau vide
        String[] inputArray2 = {};
        String result2 = arrayToString(inputArray2);
        assertEquals("", result2);

        // Test avec un seul élément dans le tableau
        String[] inputArray3 = {"single"};
        String result3 = arrayToString(inputArray3);
        assertEquals("single", result3);

        // Test avec des éléments "null"
        String[] inputArray4 = {"a", null, "c"};
        String result4 = arrayToString(inputArray4);
        assertEquals("a,null,c", result4);
    }

}