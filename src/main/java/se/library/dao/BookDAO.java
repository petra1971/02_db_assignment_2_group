package se.library.dao;

import se.library.model.Book;

import java.sql.SQLException;
import java.util.List;

public interface BookDAO {

    Book create(Book book) throws SQLException;
    Book findById(int id) throws SQLException;
    void findByTitle(String title);
    List<Book> findAll() throws SQLException;
    void findAllWithAuthor() throws SQLException;
    boolean update(Book book) throws SQLException;
    boolean delete(int id) throws SQLException;
}
