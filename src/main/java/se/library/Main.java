package se.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    private static final String URL = "jdbc:mysql://localhost:3306/library?serverTimezone=UTC";
    private static final String USER = "dbuser";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        System.out.print("Hello and welcome to your group assignment in the databas course!");

        BookDAO bookDao = new BookDAO(URL, USER, PASSWORD);



























        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✅ Anslutning lyckades!\n");

            createBook();


        } catch (SQLException e) {
            System.out.println("❌ Fel vid infogning av data!");
            System.out.println("Felmeddelande: " + e.getMessage());
            e.printStackTrace();
        }



    }
}
