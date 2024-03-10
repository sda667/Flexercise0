package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Arrays;

public class ProgramDatabase {
    /**
     Class creating the programs database and interacting with it
     **/
    String url = "jdbc:sqlite:src/main/resources/programs.db";

    public void connect() {
        /*
        Connect to the database or creating it if not already done
         */
        try {
            DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void createProgramTable() {
        /*
        @Create the program table if not already existing
        */
        String sql = """
                CREATE TABLE IF NOT EXISTS Programs (
                 name text PRIMARY KEY,
                 description text NOT NULL,
                 difficulty text NOT NULL
                );"""; //Fields for the table values
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void addNewProgram(String name, String description, String[] exercises, int repetitions, int pauseTime, int difficulty) {
        /*
        Add a new program to the table
        */
        String sql = "INSERT INTO Programs(name, description, exercises, repetitions, pauseTime, difficulty) VALUES(?,?,?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setString(2, description);
            pstmt.setString(3, arrayToString(exercises));
            pstmt.setInt(4, repetitions);
            pstmt.setInt(5, pauseTime);
            pstmt.setInt(6, difficulty);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public String getDescription(String name) {
        /*
        Return the description of the program with the given name
         */
        String sql = "SELECT description FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString("description");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public String[] getExercises(String name) {
        /*
        Return the exercises of the program with the given name
         */
        String sql = "SELECT exercises FROM Programs WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            return pstmt.executeQuery().getString("exercises").split(",");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }



    private String arrayToString(String[] array) {
        /*
        Return a string with the values of the array separated by a comma
         */
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append(array[i]);
        }
        return builder.toString();
    }

}

