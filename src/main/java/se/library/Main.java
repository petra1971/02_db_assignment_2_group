package se.library;

import se.library.impl.authorImpl;
import se.library.model.Author;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        authorImpl implementation = new authorImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");

        System.out.print("Skriv in namn på en författare: ");
        String name = scanner.nextLine();
        System.out.print("Skriv in författarens födelseår: ");
        String birth_date = scanner.nextLine();
        System.out.print("Skriv in författarens nationalitet: ");
        String nationality = scanner.nextLine();

        Author newAuthor = new Author(0, name, birth_date, nationality);
        implementation.create(newAuthor);

        /*

        List<Author> authorList = implementation.findByName("Astrid Lindgren");

        implementation.findAll();


        Author author = implementation.findById(19);
        author.setNationality("svensk");

        implementation.update(author, 19);



        implementation.delete(19);


       List<Author> find = implementation.findByName("JK Rowling");
*/
    }
}