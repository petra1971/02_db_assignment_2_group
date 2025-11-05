package se.library.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    private  final String URL = "jdbc:mysql://localhost:3306/library?serverTimezone=UTC";
    private final String USER = "dbuser";
    private final String PASSWORD = "password";

    public DbConnection() {
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public String getURL() {
        return URL;
    }

    public String getUSER() {
        return USER;
    }

    public String getPASSWORD() {
        return PASSWORD;
    }
}
