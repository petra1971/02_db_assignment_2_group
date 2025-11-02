package se.library.menu;

import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.model.Book;
import se.library.util.DbConnection;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Metoder för de olika book-realterade menyalternativen
public class BookChoices  {

    DbConnection dbConnection = new DbConnection();

//    public BookChoices(DbConnection dbConnection) {
//        this.dbConnection = dbConnection;
//    }

    //För att kunna läsa in svar i consolen
    InputReader inputReader = new InputReader();

    //Instansera bok-implementationsklassen som behövs för att köra alla DAO-metoder
    BookDAO bookDao = new BookDAOImpl(dbConnection.getURL(), dbConnection.getUSER(), dbConnection.getPASSWORD());

    //Visa alla böcker
   public void printBookList() {

        try {
            List<Book> books = bookDao.findAll();

            if (books.isEmpty()) {
                System.out.println("Det finns inga böcker att låna");
            } else
                for (Book book : books) {
//                System.out.print("ID: %d | Författar-id: %-20s || Titel: %-20s | Isbn: %-30s | Publicerad: %.2f%n",
//                        book.getId(), book.getAuthor_id(), book.getTitle(), book.getIsbn(), book.getPub_year());
                book.toString();
            }

        } catch (SQLException e) {
            System.err.println("❌ Problem att hitta böcker: " + e.getMessage());
        }
    }


    //Lägg till bok

    //Sök bok efter titel

}

