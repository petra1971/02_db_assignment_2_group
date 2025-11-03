package se.library.dao;

import se.library.model.Author;

import java.util.List;

public interface authorDAO {
    Author create(Author author);
    Author findById(int id);
    boolean update(Author author, int id);
    boolean delete(int id);
    List<Author> findAll();
    List<Author> findByName(String name);
}
