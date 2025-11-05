package se.library.impl;

import se.library.dao.authorDAO;
import se.library.model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class authorImpl implements authorDAO {

    private final String url;
    private final String user;
    private final String password;

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public authorImpl(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    @Override
    public Author create(Author author) {
        String sql = "INSERT INTO Author (name, birth_date, nationality) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql,
                     Statement.RETURN_GENERATED_KEYS)) {

            // Sätt parametrar
            pstmt.setString(1, author.getName());
            pstmt.setString(2, author.getBirth_date());
            pstmt.setString(3, author.getNationality());

            // Kör INSERT
            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                // Hämta genererat ID
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int generatedId = rs.getInt(1);
                        author.setId(generatedId);
                        return author;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid create: " + e.getMessage());
        }

        return null;
    }

    @Override
    public Author findById(int id) {
        String sql = "SELECT id, name, birth_date, nationality FROM Author WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Namn: " + rs.getString("name"));
                    System.out.println("Född år: " + rs.getString("birth_date"));
                    System.out.println("Nationalitet: " + rs.getString("nationality"));

                    return new Author(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("birth_date"),
                            rs.getString("nationality")
                    );
                } else {
                    System.out.println("Det finns inga författare inlagda");
                }

            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findById: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean update(Author author, int id) {
        String sql = "UPDATE Author SET name = ?, birth_date = ?, nationality = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, author.getName());
            pstmt.setString(2, author.getBirth_date());
            pstmt.setString(3, author.getNationality());
            pstmt.setInt(4, author.getId());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Author WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Du kan inte ta bort denna författare, troligtvis för att den är knuten till en bok");
            return false;
        }
    }

    @Override
    public List<Author> findAll() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT id, name, birth_date, nationality FROM Author ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Author author = new Author(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("birth_date"),
                        rs.getString("nationality")
                );
                authors.add(author);
            }

            System.out.println("\n═════════════════════════════════════════════════════════════════");
            System.out.printf("%-5s %-25s %-10s %-15s%n", "ID", "Författare", "Född år", "Nationalitet");
            System.out.println("─────────────────────────────────────────────────────────────────");

            for (Author author : authors) {
                String föddår = author.getBirth_date();
                System.out.printf("%-5s %-25s %-10s %-15s%n",
                        author.getId(),
                        author.getName(),
                        föddår,
                        author.getNationality()
                );
            }

            System.out.println("═════════════════════════════════════════════════════════════════");
            System.out.printf("Antal författare: %d%n", authors.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }

        return authors;
    }

    @Override
    public List<Author> findByName(String name) {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT id, name, birth_date, nationality FROM Author WHERE name = ? ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

             pstmt.setString(1, name);
             try (ResultSet rs = pstmt.executeQuery()) {

                 while (rs.next()) {
                     Author author = new Author(
                             rs.getInt("id"),
                             rs.getString("name"),
                             rs.getString("birth_date"),
                             rs.getString("nationality")
                     );
                     authors.add(author);
                 }
             }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-25s %-10s %-15s%n", "Författare", "Född år", "Nationalitet");
            System.out.println("──────────────────────────────────────────────────────");

            for (Author author : authors) {
                String föddår = author.getBirth_date();
                System.out.printf("%-25s %-10s %-15s%n",
                        author.getName(),
                        föddår,
                        author.getNationality()
                );
            }
             System.out.println("══════════════════════════════════════════════════════");
             System.out.printf("Antal författare: %d%n", authors.size());
            } catch (SQLException e) {
                    System.err.println("❌ Fel vid findByName: " + e.getMessage());
            }

        return authors;
    }
}
