package se.library.menu;

import se.library.dao.authorDAO;
import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.impl.authorImpl;
import se.library.model.Author;
import se.library.model.Book;
import se.library.model.BookAuthor;
import se.library.util.DbConnection;

import java.sql.SQLException;
import java.util.List;

//Metoder för de olika book-relaterade menyalternativen
public class BookMenuChoices {

    DbConnection dbConnection = new DbConnection();
    InputReader inputReader = new InputReader();
    BookDAO bookImpl = new BookDAOImpl(dbConnection.getURL(), dbConnection.getUSER(), dbConnection.getPASSWORD());
    authorDAO authorImpl = new authorImpl(dbConnection.getURL(), dbConnection.getUSER(), dbConnection.getPASSWORD());
    int bookCount;
    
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
           e.printStackTrace();
       }
   }

    //Visa alla böcker med författarnamn
    public void listBooksWithAuthor() {
        try {
            bookImpl.findAllWithAuthor();
        } catch (SQLException e) {
            System.err.println("❌ Problem att hitta böcker: " + e.getMessage());
            System.out.println("Felmeddelande: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //Lägg till bok
    public void addBook() {
       try {
            //Be användare om titel på boken att lägga till
            String title = inputReader.readString("Ange bokens titel");

            //Listar alla författare för att i nästa steg välja rätt ID för boken
            List<Author> authors = authorImpl.findAll();

            boolean authorIdMatch = false;
            int authorId = 0;

            while (!authorIdMatch) {
                authorId = inputReader.readInt("Välj ID för författaren från listan ovan");
                for (Author author : authors) {
                    if (isIntMatch(author, authorId, authorIdMatch)) {
                        authorIdMatch = true;
                    } else {
                        System.out.println("Felaktigt val. Ange Id från listan med författare");
                    }
                }
            }

            String isbn = inputReader.readString("Ange bokens ISBN");
            String pub_year = inputReader.readString("Ange år då boken publicerades");

            Book newBook = new Book(authorId, title, isbn, pub_year);
            bookImpl.create(newBook);
            System.out.println("Följande boktitel har lagts till: " + newBook.getTitle());

        } catch (SQLException e) {
           System.out.println("❌ Fel vid tillägg av ny bok!");
           System.out.println("Felmeddelande: " + e.getMessage());
           e.printStackTrace();
       }
    }

    //Sök bok efter titel
    public List<Book> findBookByTitle() {
        try {
            List <Book> books = bookImpl.findAll();
            String title = inputReader.readString("Ange bokens titel");

            for (Book book : books) {
                isStringMatch(book, title, books);
            }
            printBooks(books);
            return books;

        } catch (SQLException e) {
            System.out.println("❌ Fel vid sökning efter bok baserat på titel!");
            System.out.println("Felmeddelande: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    //Hjälpmetod för att kontrollera att bookTitel finns i systemet
    private static void isStringMatch(Book book, String title, List<Book> books) {
        if (book.getTitle().equalsIgnoreCase(title)) {
            books.add(book);
        }
    }

    //Hjälpmetod föratt kontrollera att författarId finns i systemet
    private static boolean isIntMatch(Author author, int authorId, boolean authorIdMatch) {
        if (authorId == author.getId())    {
            return true;
        }
        return false;
    }

    //Hjälpmetod för att printa en lista med böcker
    private void printBooks(List<Book> books) {
        System.out.printf("%-6s %-13s %-30s %-20s %10s%n", "ID", "FörfattarID", "Titel", "ISBN", "Publiceringsår");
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
    //Hjälpmetod för att printa en lista med böcker samt namn på dess författare
    private void printBooksWithAuthor(List<BookAuthor> books) {

        System.out.printf("%-30s %-30s %-20s %10s%n", "Titel", "Författare", "ISBN", "Publiceringsår");
        System.out.println("═".repeat(87));
        bookCount = 0 ;
        for (BookAuthor book : books) {

            System.out.printf("%-6s %-13s %-30s %-14s %10s%n",
                    book.getTitle(),
                    book.getName(),
                    book.getIsbn(),
                    book.getPublishedYear());
            bookCount++;
        }
        System.out.println("═".repeat(87));
        System.out.println("Antal böcker i systemet: " + bookCount + "\n");
    }
}

