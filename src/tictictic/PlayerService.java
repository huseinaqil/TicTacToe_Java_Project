package tictictic;

import java.sql.*;
import java.util.ArrayList;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*Handles login, retrieving player data, updating statistics,
 and retrieving the Top 5 scorers. All database queries related
 to the "players" table is here so GUI classes stay free of SQL.*/
public class PlayerService {

    /*Checks username and password against the database.
    Returns the matching Player object, or null if login fails.*/
    public Player login(String username, String password) {
        String sql = "SELECT * FROM players WHERE username = ? AND password = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return extractPlayer(rs);
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return null;
    }

    /*Retrieves the latest data of a player by id.
     Used by StatisticsFrame so it always shows up-to-date numbers. */
    public Player getPlayerById(int id) {
        String sql = "SELECT * FROM players WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return extractPlayer(rs);
            }

        } catch (Exception e) {
            System.out.println("Get player error: " + e.getMessage());
        }
        return null;
    }

    /*Updates wins/losses/draws and score after a game ends.
     result must be one of: "WIN", "LOSE", "DRAW".*/
    public void updateStatistics(Player player, String result) {
        int additionalScore;
        String sql;

        if (result.equalsIgnoreCase("WIN")) {
            additionalScore = 10;
            sql = "UPDATE players SET wins = wins + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("LOSE")) {
            additionalScore = 0;
            sql = "UPDATE players SET losses = losses + 1, score = score + ? WHERE id = ?";
        } else if (result.equalsIgnoreCase("DRAW")) {
            additionalScore = 3;
            sql = "UPDATE players SET draws = draws + 1, score = score + ? WHERE id = ?";
        } else {
            // Unknown result, do nothing
            return;
        }

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, additionalScore);
            stmt.setInt(2, player.getId());
            stmt.executeUpdate();

        } catch (Exception e) {
            System.out.println("Update statistics error: " + e.getMessage());
        }
    }

    /**
     * Retrieves the Top 5 players ordered by score (and wins as tiebreaker).
     */
    public List<Player> getTopFiveScorers() {
        List<Player> topPlayers = new ArrayList<>();
        String sql = "SELECT * FROM players ORDER BY score DESC, wins DESC LIMIT 5";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                topPlayers.add(extractPlayer(rs));
            }

        } catch (Exception e) {
            System.out.println("Get top scorers error: " + e.getMessage());
        }
        return topPlayers;
    }

    /**
     * Helper method to build a Player object from a ResultSet row.
     * Avoids duplicated code in login(), getPlayerById(), and getTopFiveScorers().
     */
    private Player extractPlayer(ResultSet rs) throws Exception {
        int id = rs.getInt("id");
        String uname = rs.getString("username");
        int wins = rs.getInt("wins");
        int losses = rs.getInt("losses");
        int draws = rs.getInt("draws");
        int score = rs.getInt("score");
        return new Player(id, uname, wins, losses, draws, score);
    }
}
