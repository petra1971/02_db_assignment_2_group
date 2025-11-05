package se.library.test;

import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.menu.BookMenuChoices;
import se.library.model.Book;
import se.library.util.DbConnection;

import java.sql.SQLException;
import java.util.List;

public class BookTests {

    private static final String URL = "jdbc:mysql://localhost:3306/library?serverTimezone=UTC";
    private static final String USER = "dbuser";
    private static final String PASSWORD = "password";
    private static final DbConnection dbConnection= new DbConnection();

    public static void main(String[] args) throws SQLException {
        System.out.println("Hello and welcome to your group assignment in the databas course!");

        BookDAO bookDao = new BookDAOImpl(URL, USER, PASSWORD);

        Book book = new Book(1, "Rötter", "184728320983", "1965");
        Book createdBook = bookDao.create(book);
        System.out.println("Test: Bok skapades med titel " + book.getTitle());

        Book foundBook = bookDao.findById(16);
        System.out.println("Test: Bok med id " + book.getId() + " hittades.");

        List<Book> books = bookDao.findAll();
        System.out.println("Test: Listar alla böcker som hittades med FindAll");
        for (Book b : books) {
            System.out.println("id: " + b.getId() + ", title: " + b.getTitle() + ", isbn: " +
                    b.getIsbn() + ", publication date: " + b.getPublishedYear());
        }

        Book updatedBook = new Book(14, 2, "Kullagulla", "184728320983", "1998");
//        book.setTitle("Kullagulla");
//        book.setAuthor_id(2);

        boolean updateResult = bookDao.update(book);

        if (updateResult) {
            System.out.println("Test: Bok med titel \"" + book.getTitle() + "\" uppdaterades");
        } else
            System.out.println("Test: Bok kunde inte uppdateras");

        boolean deletedBook = bookDao.delete(19);
        if (deletedBook)
            System.out.println("Test: Bok raderades");
        else {
            System.out.println("Test: Boken hittades inte och kunde därför inte tas bort");
        }
        System.out.println();

        BookMenuChoices bookChoices = new BookMenuChoices();
//        bookChoices.listBooks();
        System.out.println("Test: LIstBooksWithAUthor");
        bookChoices.listBooksWithAuthor();
        System.out.println("Test: List books found by title");
        bookChoices.findBookByTitle();
    }

}