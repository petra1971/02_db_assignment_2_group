package se.library.menu;

import se.library.impl.authorImpl;
import se.library.model.Author;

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
}
