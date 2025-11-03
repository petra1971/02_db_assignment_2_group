package se.library.menu;

import java.util.Scanner;

public class InputReader {
    private Scanner scanner;

    // Konstruktor som skapar en scanner för att läsa in från tangentbordet
    public InputReader() {
        this.scanner = new Scanner(System.in);
    }

    // Metod för att läsa in heltal med felhantering
    public int readInt(String prompt) {
        System.out.print(prompt + ": ");

        // Loopar tills användaren skriver in ett giltigt heltal
        while (!scanner.hasNextInt()) {
            System.out.println("Felaktig inmatning! Ange ett heltal!");
            scanner.next();  // Rensa bort radbrytning som blir kvar i bufferten
            System.out.print(prompt + ": ");
        }

        int value = scanner.nextInt();
        scanner.nextLine();  // Rensa bort radbrytning som blir kvar i bufferten
        return value;
    }

    // Metod för att läsa in en hel rad (inklusive mellanslag)
    // Använder nextLine() som läser in fram till nästa radbryt (Enter)
    public String readString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine();
    }

    // Metod för att läsa in ett ord (exklusive mellanslag)
    // Använder next() som läser in fram till första whitespace-tecken
    public String readWord(String prompt) {
        System.out.print(prompt + ": ");
        String word = scanner.next();
        scanner.nextLine();  // Rensa bort radbrytning som blir kvar i bufferten
        return word;
    }

    // Stänga scanner klassen och frigöra resurser
    public void close() {
        scanner.close();
    }
}
