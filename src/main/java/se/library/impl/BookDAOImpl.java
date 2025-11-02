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
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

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

    @Override
    public List<Book> findAll()  {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, Author_id, title, isbn, pub_year FROM Book";

        try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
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
        }
        return null;
    }

    public void findAllWithAuthor() {
        String sql = "SELECT Book.title as title, Author.name as author, Book.isbn as isbn, " +
                "Book.pub_year as published FROM Book LEFT JOIN Author ON Book.author_id = Author.id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
                ResultSet rs = pstmt.executeQuery();

                    while (rs.next()) {
                        String title = rs.getString("title");
                        String author = rs.getString("author");
                        String isbn = rs.getString("isbn");
                        String published = rs.getString("published");

                        System.out.printf("%-5s %-25s %15s %-20s%n",
                                title, author, isbn, published);
                    }

            } catch(SQLException e){
                System.err.println("❌ Fel vid findAllWithAuthor: " + e.getMessage());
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
            return false;
        }

    }
}

