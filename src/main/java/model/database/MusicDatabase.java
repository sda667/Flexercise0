package model.database;

import controller.DatabaseException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MusicDatabase {

    private final Connection connection = DatabaseManager.getInstance().getConnection();

    public MusicDatabase() throws DatabaseException {
    }

    public void addMusic(String name, String artist, byte[] image, byte[] music) throws DatabaseException {
        String sql = "INSERT INTO Music (name, artist, image, music) VALUES (?, ?, ?, ?);";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, artist);
            stmt.setBytes(3, image);
            stmt.setBytes(4, music);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding music: " + e.getMessage(), e);
        }
    }
    public void deleteMusic(String name) throws DatabaseException {
        String sql = "DELETE FROM Music WHERE name = ?;";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting music: " + e.getMessage(), e);
        }
    }
}
