package se.library.menu;

import se.library.dao.authorDAO;
import se.library.dao.BookDAO;
import se.library.impl.BookDAOImpl;
import se.library.impl.authorImpl;
import se.library.model.Author;
import se.library.model.Book;
import se.library.util.DbConnection;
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

        //Be användare om titel på boken att lägga till
        String title = inputReader.readString("Ange bokens titel");

        //Listar alla författare för att i nästa steg välja rätt ID för boken
        List<Author> authors = authorImpl.findAll();

        boolean authorIdMatch = false;
        int authorId = 0;

        while (!authorIdMatch) {
            authorId = inputReader.readInt("\nVälj ID för författaren från listan ovan");
            for (Author author : authors) {
                if (isAuthorIdMatch(author, authorId)) {
                    authorId = author.getId();
                    authorIdMatch = true;
                }
            }
            if (!authorIdMatch) {
                System.out.println("\nFelaktigt val. Ange Id från listan med författare ovan");
                authorIdMatch = false;
            }
        }
        String isbn = inputReader.readString("Ange bokens ISBN");

        //LÄs in årtal och kontrollera att ett någorlunda relevant årtal matats in (mellan 1000-2999)
        boolean publishYearMatch = false;
        String publishYear = "";

        while (!publishYearMatch) {
            publishYear = inputReader.readString("Ange årtal då boken publicerades");
            if (isYearMatch(publishYear)) {
                publishYearMatch = true;
            } else {
                System.out.printf("❌ Felaktigt årtal. ");
            }
        }

        Book book = bookImpl.create(new Book(authorId, title, isbn, publishYear));
        if (book != null) {
            System.out.println("✅ Bok med titel: \"" + book.getTitle() + "\" har lagts till");
        } else
            System.out.println("❌ Boken kunde inte läggas till. Återgår till menyn");
        System.out.println();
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
       List<Book> books = bookImpl.findAll();

       if (books.isEmpty()) {
           System.out.println("❌ Det finns inga böcker att låna");
       } else {
           printBooks(books);
       }
   }

    //Visa alla böcker med författarnamn
    public void listBooksWithAuthor() {
        bookImpl.findAllWithAuthor();
    }

    //Sök bok efter titel
    public void findBookByTitle() {
        String title = inputReader.readString("Ange titel på boken du vill söka efter");
        System.out.println();
        bookImpl.findByTitle(title);
    }

    public void findBookById (int id)  {
        id = inputReader.readInt("Ange id på boken du vill söka efter:");
        Book book = bookImpl.findById(id);
        if (book != null) {
            System.out.println("✅ Hittade bok med ID: " + book.getId() + " och title: " + book.getTitle());
        } else
            System.out.println("❌ Bok med ID " + book.getId() + " hittades inte");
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
        System.out.println("✅ Antal böcker i systemet: " + bookCount + "\n");
    }
}

