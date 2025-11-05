package se.library;

import se.library.menu.AuthorMenuChoices;
import se.library.menu.BookMenuChoices;
import se.library.menu.InputReader;
import se.library.menu.LoanMenuChoices;
import se.library.menu.MemberMenuChoices;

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
        System.out.println("\n=== Bibliotekssystem ===");
        System.out.println("1. Visa alla böcker");
        System.out.println("2. Lägg till ny bok");
        System.out.println("3. Sök bok efter titel");
        System.out.println("4. Låna ut bok");
        System.out.println("5. Återlämna bok");
        System.out.println("6. Visa aktiva lån");
        System.out.println("7. Lägg till författare");
        System.out.println("8. Kundhantering");
        System.out.println("9. Ta bort en författare");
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
                LoanMenuChoices loanMenuChoices = new LoanMenuChoices();
                loanMenuChoices.LoanBook();
                break;
            case 5:
                LoanMenuChoices loanMenuChoices2 = new LoanMenuChoices();
                loanMenuChoices2.ReturnBook();
                break;
            case 6:
                LoanMenuChoices loanMenuChoices3 = new LoanMenuChoices();
                loanMenuChoices3.ShowCurrentLoans();
                break;
            case 7:   // lägger till en författare
                AuthorMenuChoices authorChoice = new AuthorMenuChoices();
                authorChoice.createAuthor();
                break;
            case 8:
                MemberMenuChoices memberMenu = new MemberMenuChoices();
                memberMenu.runMemberMenu();
                break;
            case 9:   // tar bort en författare
                AuthorMenuChoices authorMenuChoices = new AuthorMenuChoices();
                authorMenuChoices.deleteAuthor();
                break;
            case 0:  // avslutar programmet
                appIsRunning = false;
                break;
            default:
                System.out.println("Ogiltigt val! Försök igen.");
        }
    }
}
