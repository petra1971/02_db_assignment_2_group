package se.library;

import se.library.impl.authorImpl;
import se.library.model.Author;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        authorImpl implementation = new authorImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");
        List<Author> authorList = implementation.findByName("Astrid Lindgren");
/*
        author.setNationality("svensk");
        implementation.update(author, 1);

        Author newAuthor = new Author(0, "JK Rowling", "1965", "brittisk");
        implementation.create(newAuthor);

        implementation.delete(3);

        implementation.findAll();

        implementation.findByName("Astrid Lindgren");
*/
    }
}