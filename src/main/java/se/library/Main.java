package se.library;

import se.library.impl.authorImpl;
import se.library.model.Author;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        authorImpl implementation = new authorImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");

        Author newAuthor = new Author(0, "JK Rowling", "1965", "brittisk");
        implementation.create(newAuthor);


        List<Author> authorList = implementation.findByName("Astrid Lindgren");

        implementation.findAll();

/*
        Author author = implementation.findById(19);
        author.setNationality("svensk");

        implementation.update(author, 19);

*/

        implementation.delete(19);


       List<Author> find = implementation.findByName("JK Rowling");

    }
}