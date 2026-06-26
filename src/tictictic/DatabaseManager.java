package tictictic;
import java.sql.*;

public class DatabaseManager {

    private static final String URL = "jdbc:postgresql://localhost:5433/TicTacToe";

    private static final String USER = "postgres";
    private static final String PASSWORD = "admin123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}