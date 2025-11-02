package se.library.impl;

import se.library.model.Book;
import se.library.dao.BookDAO;
import se.library.util.DbConnection;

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

    DbConnection dbConnection;

//    public BookDAOImpl(DbConnection dbConnection) {
//        this.url = dbConnection.getURL();
//        this.user = dbConnection.getUSER();
//        this.password = dbConnection.getPASSWORD();
//    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Book create(Book book) throws SQLException {
        String sql = "INSERT INTO Book (author_id, title, isbn, pub_year) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, book.getAuthor_id());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getPub_year());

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
    public List<Book> findAll() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT id, author_id, title, isbn, pub_year FROM Book";

        try (Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
           ResultSet rs = pstmt.executeQuery(); {

               while (rs.next()) {
                   Book book = new Book(
                           rs.getInt("id"),
                           rs.getInt("author_id"),
                           rs.getString("title"),
                           rs.getString("isbn"),
                           rs.getString("pub_year")
                   );
                   books.add(book);
                   return books;
               }
            }
        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }
        return books;
    }

    @Override
    public boolean update(Book book) throws SQLException {
        String sql = "UPDATE Book SET author_id = ?, title = ?, isbn = ?, pub_year = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, book.getAuthor_id());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getIsbn());
            pstmt.setString(4, book.getPub_year());
            pstmt.setInt(5, book.getId());

            int affectedRows = pstmt.executeUpdate();

            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) throws SQLException {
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

