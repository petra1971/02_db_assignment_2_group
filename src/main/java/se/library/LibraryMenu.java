package se.library;

import se.library.menu.AuthorMenuChoices;
import se.library.menu.BookMenuChoices;
import se.library.menu.InputReader;

import java.util.Random;

public class LibraryMenu {

    private InputReader reader;
    private boolean appIsRunning;

    public LibraryMenu() {
        reader = new InputReader();
        appIsRunning = true;   // sätts den här till false så avslutas programmet
    }

    // Huvudmetod som startar meny-system
    public void start() {

        while (appIsRunning) {
            displayMainMenu();
            int choice = reader.readInt("Välj alternativ");
            handleChoice(choice);
        }

        reader.close();
        System.out.println("Programmet avslutas");
    }

    // Visa huvudmenyn
    private void displayMainMenu() {
        System.out.println("=== Bibliotekssystem ===");
        System.out.println("1. Visa alla böcker");
        System.out.println("2. Lägg till ny bok");
        System.out.println("3. Sök bok efter titel");
        System.out.println("4. Låna ut bok");
        System.out.println("5. Återlämna bok");
        System.out.println("6. Visa aktiva lån");
        System.out.println("7. Lägg till författare");
        System.out.println("8. Ny kund");
        System.out.println("0. Avsluta\n");
    }

    // Hanterar användarens val (switch)
    private void handleChoice(int choice) {
        System.out.println();  // Tom rad för bättre läsbarhet

        //Instansiera här för att använda flera gånger
        BookMenuChoices bookChoices = new BookMenuChoices();

        switch (choice) {
            case 1:
                // kod för att visa alla böcker
                bookChoices.listBooksWithAuthor();
                break;
            case 2:
                // kod för att lägga till ny bok
                bookChoices.addBook();
                break;
            case 3:
                // kod för att söka efter bok eller titel
                bookChoices.findBookByTitle();
                break;
            case 4:
                // kod för att låna ut bok
                break;
            case 5:
                // kod för att återlämna bok
                break;
            case 6:
                // kod för att visa aktiva lån
                break;
            case 7:   // lägger till en författare
                AuthorMenuChoices authorChoice = new AuthorMenuChoices();
                authorChoice.createAuthor();
                break;
            case 8:
                // kod för att lägga upp en ny kund
                break;
            case 0:  // avslutar programmet
                appIsRunning = false;
                break;
            default:
                System.out.println("Ogiltigt val! Försök igen.");
        }
    }
}
