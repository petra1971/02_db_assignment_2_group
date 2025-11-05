package se.library.dao;

import se.library.model.Book;

import java.sql.SQLException;
import java.util.List;

public interface BookDAO {

    Book create(Book book);
    Book findById(int id);
    void findByTitle(String title);
    List<Book> findAll();
    void findAllWithAuthor();
    boolean update(Book book);
    boolean delete(int id);
}
