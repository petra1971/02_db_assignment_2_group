package se.library;

import java.sql.SQLException;
import java.util.List;

public interface BookDAO {

    Book create(Book book) throws SQLException;
    Book findById(int id) throws SQLException;
    List<Book> findAll() throws SQLException;
    void update(Book book) throws SQLException;
    void delete(int id) throws SQLException;
}
