package ulb.models;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class ExerciseDatabase {

    private Connection connect() {
        String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/ulb/exercises.db";
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }

    public void createNewTable() {
        String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/ulb/exercises.db";
        String sql = "CREATE TABLE IF NOT EXISTS exercises (\n"
                + " id integer PRIMARY KEY,\n"
                + " name text NOT NULL,\n"
                + " description text NOT NULL,\n"
                + " category text NOT NULL,\n"
                + " difficulty text NOT NULL,\n"
                + " duration integer NOT NULL,\n"
                + " equipment text NOT NULL,\n"
                + " image text NOT NULL\n"
                + ");";
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void addNewExercise(int id_value, String name, String description, String category, String difficulty, int duration, String equipment, String image) {
        String url = "jdbc:sqlite:2024-groupe-01/src/main/resources/ulb/exercises.db";
        String sql = "INSERT INTO exercises(id, name, description, category, difficulty, duration, equipment, image) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id_value);
            pstmt.setString(2, name);
            pstmt.setString(3, description);
            pstmt.setString(4, category);
            pstmt.setString(5, difficulty);
            pstmt.setInt(6, duration);
            pstmt.setString(7, equipment);
            pstmt.setString(8, image);

            pstmt.executeUpdate();

            System.out.println("Nouvel exercice ajouté avec succès !");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout d'un nouvel exercice : " + e.getMessage());
        }

    }


    public static void main (String[] args) {
        ExerciseDatabase app = new ExerciseDatabase();
        app.connect();
        app.addNewExercise(1,"abdos", "abdos", "abdos", "abdos", 10, "abdos", "abdos");
    }
}



