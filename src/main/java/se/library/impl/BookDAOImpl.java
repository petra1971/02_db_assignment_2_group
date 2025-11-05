package se.library.impl;

import se.library.model.Book;
import se.library.dao.BookDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements BookDAO {

    private final String url;
    private final String user;
    private final String password;

    public BookDAOImpl(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Book create(Book book) {

        String sql = "INSERT INTO Book (author_id, title, isbn, pub_year) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, book.getAuthorId());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getPublishedYear());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                //Hämta genererat Id
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int generatedId = rs.getInt(1);
                        book.setId(generatedId);
                        System.out.println("Följande boktitel har lagts till: " + book.getTitle());
                        System.out.println();
                        return book;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Fel vid create!");
            System.out.println("Felmeddelande: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Book findById(int id) throws SQLException {
        String sql = "SELECT id, author_id, title, isbn, pub_year FROM Book WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                            rs.getInt("id"),
                            rs.getInt("author_id"),
                            rs.getString("title"),
                            rs.getString("isbn"),
                            rs.getString("pub_year")

                    );
                }
            } catch (SQLException e) {
                System.out.println("❌ Fel vid get by Id!");
                System.out.println("Felmeddelande: " + e.getMessage());
                e.printStackTrace();
            }
            return null;
        }
    }

    public void findByTitle(String title) {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT Book.id as id, Book.title as title, Author.name as author_name, Book.isbn as isbn, " +
                "Book.pub_year as published FROM Book LEFT JOIN Author ON Book.author_id = Author.id WHERE title LIKE ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, title);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("%-6s %-13s %-30s %-20s %10s%n", "ID", "Titel", "Författare", "ISBN", "Publiceringsår");
                    System.out.println("═".repeat(87));

                    int bookCounter = 0;

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String bookTitle = rs.getString("title");
                        String author = rs.getString("author_name");
                        String isbn = rs.getString("isbn");
                        String published = rs.getString("published");

                        System.out.printf("%-6s %-20s %-30s %-14s %10s%n",
                                id, bookTitle, author, isbn, published);

                        bookCounter++;
                    }
                    System.out.println("═".repeat(87));
                    System.out.println("Antal böcker i systemet: " + bookCounter + "\n");

                } else {
                    System.out.println("Det finns ingen bok med titeln \"" + title + "\"");
                    System.out.print("");
                }
            }
        } catch (SQLException e) {
            System.err.println("❌ Fel vid sökning efter bok på titel : " + e.getMessage());
            e.printStackTrace();
        }
    }

//    private void printBooks(List<Book> books, String title) {
//        System.out.printf("%-6s %-13s %-30s %-20s %10s%n", "ID", "Titel", "Författare", "ISBN", "Publiceringsår");
//        System.out.println("═".repeat(87));
//
//        if (!books.isEmpty()) {
//            for (Book book : books) {
//                System.out.printf("%-6s %-20s %-30s %-14s %10s%n",
//                        book.getId(),
//                        book.getAuthorId(),
//                        book.getTitle(),
//                        book.getIsbn(),
//                        book.getPublishedYear());
//            }
//
//            System.out.println("═".repeat(87));
//            System.out.println("Antal böcker i systemet: " + books.size() + "\n");
//        } else
//            System.out.println("Det finns ingen bok med titeln \"" + title +"\"");
//}

    @Override
    public List<Book> findAll()  {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT id, Author_id, title, isbn, pub_year FROM Book";

        try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

           ResultSet rs = pstmt.executeQuery(); {

               while (rs.next()) {
                   Book book = new Book(
                           rs.getInt("id"),
                           rs.getInt("Author_id"),
                           rs.getString("title"),
                           rs.getString("isbn"),
                           rs.getString("pub_year")
                   );
                   books.add(book);
               }
                return books;
            }
        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    public void findAllWithAuthor() {

        String sql = "SELECT Book.id as id, Book.title as title, Author.name as author, Book.isbn as isbn, " +
                "Book.pub_year as published FROM Book LEFT JOIN Author ON Book.author_id = Author.id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                ResultSet rs = pstmt.executeQuery();

                int bookCounter = 0;

                if (rs.next()) {
                    System.out.printf("%-6s %-20s %-30s %-20s %10s%n", "ID", "Titel", "Författare", "ISBN", "Publiceringsår");
                    System.out.println("═".repeat(87));

                    while (rs.next()) {
                        int id = rs.getInt("id");
                        String title = rs.getString("title");
                        String author = rs.getString("author");
                        String isbn = rs.getString("isbn");
                        String published = rs.getString("published");

                        System.out.printf("%-6s %-20s %-30s %-14s %10s%n",
                                id, title, author, isbn, published);
                        bookCounter++;
                    }
                }

                System.out.println("═".repeat(87));
                System.out.println("Antal böcker i systemet: " + bookCounter + "\n");

            } catch(SQLException e){
                System.err.println("❌ Fel vid findAllWithAuthor: " + e.getMessage());
                e.printStackTrace();
            }
        }

    @Override
    public boolean update(Book book) {
        String sql = "UPDATE Book SET author_id = ?, title = ?, isbn = ?, pub_year = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, book.getAuthorId());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getPublishedYear());
            pstmt.setInt(5, book.getId());

            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            e.printStackTrace();

            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Book WHERE id = ?";

        try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid delete: " + e.getMessage());
            e.printStackTrace();

            return false;
        }

    }
}

