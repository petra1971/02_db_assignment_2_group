package se.library;

import java.sql.*;
import java.util.List;

public class BookDAOImpl implements BookDAO{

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
    public Book create(Book book) throws SQLException {
        String sql = "INSERT INTO books (author_id, title, isbn, pub_year) VALUES (?, ?, ?, ?)";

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

        }  catch (SQLException e) {
            System.out.println("❌ Fel vid create!");
            System.out.println("Felmeddelande: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Book findById(int id) throws SQLException {
        return null;
    }

    @Override
    public List<Book> findAll() throws SQLException {
        return List.of();
    }

    @Override
    public void update(Book book) throws SQLException {

    }

    @Override
    public void delete(int id) throws SQLException {

    }
}
