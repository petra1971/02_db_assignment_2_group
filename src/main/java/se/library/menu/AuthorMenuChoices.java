package se.library.menu;

import se.library.impl.authorImpl;
import se.library.model.Author;
import se.library.model.AvaliableBooks;

import java.util.List;
import java.util.Scanner;

public class AuthorMenuChoices {
    Scanner scanner = new Scanner(System.in);
    authorImpl implementation = new authorImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");

    public void createAuthor() {
        System.out.print("Skriv in namn på en författare: ");
        String name = scanner.nextLine();
        System.out.print("Skriv in författarens födelseår: ");
        String birth_date = scanner.nextLine();
        System.out.print("Skriv in författarens nationalitet: ");
        String nationality = scanner.nextLine();

        Author newAuthor = new Author(0, name, birth_date, nationality);

        implementation.create(newAuthor);
    }

    // hjälpmetod som stämmer av ifall inmatat id är giltigt, Book
    private boolean authorExists(List<Author> author, int i) {
        for (Author anAuthor : author) {
            if (anAuthor.getId() == i) {
                return true;
            }
        }
        return false;
    }

    public void deleteAuthor() {
        InputReader inputReader = new InputReader();
        List<Author> authors = implementation.findAll();

        // Om det inte finns några författare
        if (authors.isEmpty()) {
            System.out.println("För närvarande finns det inga författare!\n\n");
            return;
        }

        int id = inputReader.readInt("\nSkriv in ID på en författare (eller 0 för att återgå till huvudmeny)");

        if (id == 0) {
            return;
        }

        while (!authorExists(authors, id)) {
            System.out.println("Författare saknas!");
            id = inputReader.readInt("\nSkriv in ID på en författare (eller 0 för att återgå till huvudmenyn)");

            if (id == 0) {
                return;
            }
        }

        boolean success =implementation.delete(id);
        if (!success) {
            deleteAuthor();   // Upprepar, dvs kör om metoden från början om borttag misslyckades
        }

        //if (!implementation.delete(id)) {
        //    deleteAuthor();
        //}
    }
}
