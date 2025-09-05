package se.lexicon;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
    private static String URL = "YOUR_URL";
    private static String USER = "YOUR_USERNAME";
    private static String PASSWORD = "YOUR_PASSWORD";

    private DbConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
