package se.library.menu;

import se.library.dao.authorDAO;
import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.impl.authorImpl;
import se.library.model.Author;
import se.library.model.Book;
import se.library.util.DbConnection;

import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;

//Metoder för de olika book-relaterade menyalternativen
public class BookMenuChoices {

    DbConnection dbConnection = new DbConnection();
    InputReader inputReader = new InputReader();
    BookDAO bookImpl = new BookDAOImpl(dbConnection.getURL(), dbConnection.getUSER(), dbConnection.getPASSWORD());
    authorDAO authorImpl = new authorImpl(dbConnection.getURL(), dbConnection.getUSER(), dbConnection.getPASSWORD());
    int bookCount;

    //Lägg till bok
    public void addBook() {
        try {
            //Be användare om titel på boken att lägga till
            String title = inputReader.readString("Ange bokens titel");

            //Listar alla författare för att i nästa steg välja rätt ID för boken
            List<Author> authors = authorImpl.findAll();

            boolean authorIdMatch = false;
            int authorId = -1;

            while (!authorIdMatch) {
                authorId = inputReader.readInt("Välj ID för författaren från listan ovan");
                for (Author author : authors) {
                    if (isAuthorIdMatch(author, authorId)) {
                        authorIdMatch = true;
                    } else {
                        System.out.println("Felaktigt val. Ange Id från listan med författare");
                    }
                }
            }
            String isbn = inputReader.readString("Ange bokens ISBN");

            boolean publishYearMatch = false;
            String publishYear = "";

            //Kontrollera att ett någorlunda relevant årtal matats in (mellan 1000-2999)
            while (!publishYearMatch) {
                publishYear = inputReader.readString("Ange årtal då boken publicerades");
                if (isYearMatch(publishYear)) {
                    publishYearMatch = true;
                } else
                    System.out.println("Felaktigt val");
            }

            bookImpl.create(new Book(authorId, title, isbn, publishYear));
            System.out.println();

        } catch (SQLException e) {
            System.out.println("❌ Fel vid tillägg av ny bok!");
            System.out.println("Felmeddelande: " + e.getMessage());
        }
    }

    //Hjälpmetod för att kontrollera att författarId finns i systemet
    private static boolean isAuthorIdMatch(Author author, int authorId) {
        return (authorId == author.getId());
    }

    private static boolean isYearMatch(String year) {
        return Pattern.matches("^[1-2][0-9][0-9][0-9]$", year);
    }

    //Visa alla böcker
   public void listBooks() {
       try {
           List<Book> books = bookImpl.findAll();

           if (books.isEmpty()) {
               System.out.println("Det finns inga böcker att låna");
           } else {
               printBooks(books);
           }
       } catch (SQLException e) {
           System.err.println("❌ Problem att hitta böcker: " + e.getMessage());
           System.out.println("Felmeddelande: " + e.getMessage());
       }
   }

    //Visa alla böcker med författarnamn
    public void listBooksWithAuthor() {
        try {
            bookImpl.findAllWithAuthor();
        } catch (SQLException e) {
            System.err.println("❌ Problem att hitta böcker: " + e.getMessage());
            System.out.println("Felmeddelande: " + e.getMessage());
        }
    }

    //Sök bok efter titel
    public void findBookByTitle() {

        String title = inputReader.readString("Ange titel på boken du vill söka efter");
        bookImpl.findByTitle(title);
    }

    public void findBookById (int id)  {
        id = inputReader.readInt("Ange id på boken du vill söka efter:")
        try {
            bookImpl.findById(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //Hjälpmetod för att printa en lista med böcker
    private void printBooks(List<Book> books) {
        System.out.printf("%-6s %-13s %-30s %-20s %10s%n", "ID", "FörfattarID", "Titel", "ISBN", "Publ.år");
        System.out.println("═".repeat(87));
        bookCount = 0 ;
        for (Book book : books) {
            System.out.printf("%-6s %-13s %-30s %-14s %10s%n",
                    book.getId(),
                    book.getAuthorId(),
                    book.getTitle(),
                    book.getIsbn(),
                    book.getPublishedYear());
            bookCount++;
        }
        System.out.println("═".repeat(87));
        System.out.println("Antal böcker i systemet: " + bookCount + "\n");
    }
}

