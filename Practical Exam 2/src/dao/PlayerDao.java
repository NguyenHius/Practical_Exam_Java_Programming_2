package dao;

import connection.DBConnection;
import entity.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PlayerDao {
    public void insertPlayer(Player p) {
        String sql = "INSERT INTO Player(NationalId, PlayerName, HighScore, Level) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getNationalId());
            ps.setString(2, p.getPlayerName());
            ps.setInt(3, p.getHighScore());
            ps.setInt(4, p.getLevel());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Player
    public void deletePlayer(int id) {
        String sql = "DELETE FROM Player WHERE PlayerId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Display All Players
    public List<String> displayAll() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT p.*, n.NationalName FROM Player p JOIN National n ON p.NationalId = n.NationalId";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String row = rs.getInt("PlayerId") + " | "
                        + rs.getString("PlayerName") + " | "
                        + rs.getInt("HighScore") + " | "
                        + rs.getInt("Level") + " | "
                        + rs.getString("NationalName");

                list.add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Find by Name
    public List<String> displayAllByPlayerName(String name) {
        List<String> list = new ArrayList<>();

        String sql = "SELECT p.*, n.NationalName " +
                "FROM Player p JOIN National n ON p.NationalId = n.NationalId " +
                "WHERE p.PlayerName LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String row = rs.getInt("PlayerId") + " | "
                        + rs.getString("PlayerName") + " | "
                        + rs.getInt("HighScore") + " | "
                        + rs.getInt("Level") + " | "
                        + rs.getString("NationalName");

                list.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Top 10 Players
    public List<String> displayTop10() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT * FROM Player ORDER BY HighScore DESC LIMIT 10";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(rs.getString("PlayerName") + " - " + rs.getInt("HighScore"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
