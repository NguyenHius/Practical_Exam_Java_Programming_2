package dao;

import connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class NationalDao {
    public void insertNational(String name) {
        String sql = "INSERT INTO National(NationalName) VALUES (?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteNational(int id) {
        String sql = "DELETE FROM National WHERE NationalId=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
