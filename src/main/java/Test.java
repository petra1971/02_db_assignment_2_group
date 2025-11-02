import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.model.Book;
import se.library.util.DbConnection;

import java.sql.SQLException;
import java.util.List;

public class Test {

    private static final String URL = "jdbc:mysql://localhost:3306/library?serverTimezone=UTC";
    private static final String USER = "dbuser";
    private static final String PASSWORD = "password";
    private static final DbConnection dbConnection= new DbConnection();

    public static void main(String[] args) throws SQLException {
        System.out.println("Hello and welcome to your group assignment in the databas course!");

        BookDAO bookDao = new BookDAOImpl(URL, USER, PASSWORD);
//        BookChoices bookChoices = new BookChoices(bookDao);

        Book book = new Book(1, "Rötter", "184728320983", "1965");
        Book createdBook = bookDao.create(book);
        System.out.println("Bok skapades med titel " + book.getTitle());

        Book foundBook = bookDao.findById(1);
        System.out.println("Bok med titel " + book.getTitle() + " hittades.");

        List<Book> books = bookDao.findAll();
        for (Book b : books) {
            System.out.println("id: " + b.getId() + ", title: " + b.getTitle() + ", isbn: " +
                    b.getIsbn() + ", publication date: " + b.getPub_year());
        }

        Book updatedBook = new Book(1, 2, "Kullagulla", "184728320983", "1998");
//        book.setTitle("Kullagulla");
//        book.setAuthor_id(2);

        boolean updateResult = bookDao.update(book);

        if (updateResult) {
            System.out.println("Bok med titel \"" + book.getTitle() + "\" uppdaterades");
        } else
            System.out.println("Bok kunde inte uppdateras");

        boolean deletedBook = bookDao.delete(17);
        if (deletedBook)
            System.out.println("Bok raderades");
        else
            System.out.println("Boken hittades inte och kunde därför inte tas bort");
    }

}
