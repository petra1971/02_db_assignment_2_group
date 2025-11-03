package se.library.menu;

import se.library.impl.LoanImpl;
import se.library.model.AvaliableBooks;
import se.library.model.AvaliableMembers;
import se.library.model.Loan;

import java.util.List;
import java.util.Scanner;

public class LoanMenuChoices {
    Scanner scanner = new Scanner(System.in);
    LoanImpl adminLoan = new LoanImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");

    public void LoanBook() {
        // Nu ska vi ta emot ett giltigt bok-id
        List<AvaliableBooks> avaliableBooks = adminLoan.showAvaliableBooks();

        // Om det inte finns några böcker att låna ut
        if (avaliableBooks.isEmpty()) {
            System.out.println("För närvarande finns det inga böcker att låna på biblioteket!\n\n");
            return;
        }

        System.out.println("\nVälj önskat bok-ID: ");
        int book_id = Integer.parseInt(scanner.nextLine());

        while (!bookExists(avaliableBooks, book_id)) {
            System.out.println("Ogiltigt val, ange ett id som finns i listan: ");
            book_id = Integer.parseInt(scanner.nextLine());
        }

        // Vi ska ta emot ett giltigt kund-id
        List<AvaliableMembers> avaliableMembers = adminLoan.showAvaliableMembers();
        System.out.println("\nVälj önskat kund-ID: ");
        int member_id = Integer.parseInt(scanner.nextLine());

        while (!memberExists(avaliableMembers, member_id)) {
            System.out.println("Ogiltigt val, ange ett id som finns i listan: ");
            member_id = Integer.parseInt(scanner.nextLine());
        }

        // här registreras lånet
        Loan thisLoan = adminLoan.create(new Loan(member_id, book_id));
    }

    // hjälpmetod som stämmer av ifall inmatat id är giltigt, Book
    private boolean bookExists(List<AvaliableBooks> books, int i) {
        for (AvaliableBooks book : books) {
            if (book.getBook_id() == i) {
                return true;
            }
        }
        return false;
    }

    // hjälpmetod som stämmer av ifall inmatat id är giltigt, Member
    private boolean memberExists(List<AvaliableMembers> members, int i) {
        for (AvaliableMembers member : members) {
            if (member.getMember_id() == i) {
                return true;
            }
        }
        return false;
    }

    // hjälpmetod som stämmer av ifall inmatat id är giltigt, utlånade böcker
    private boolean loanExists(List<Loan> loans, int i) {
        for (Loan loan : loans) {
            if (loan.getId() == i) {
                return true;
            }
        }
        return false;
    }

    public List<Loan> ShowCurrentLoans() {
        List<Loan> currentLoan = adminLoan.showCurrentLoans();

        return currentLoan;
    }

    public void ReturnBook() {
        List<Loan> currentLoan = adminLoan.showCurrentLoans();

        // Om det inte finns några utlånade böcker
        if (currentLoan.isEmpty()) {
            System.out.println("Det finns inga utlånade böcker\n\n");
            return;
        }

        System.out.println("\nVälj ID: ");
        int loan_id = Integer.parseInt(scanner.nextLine());

        // Man får ange ett giltigt ID i listan
        while (!loanExists(currentLoan, loan_id)) {
            System.out.println("Ogiltigt val, ange ett id som finns i listan: ");
            loan_id = Integer.parseInt(scanner.nextLine());
        }

        // Boken återlämnas
        adminLoan.returnBook(loan_id);
    }
}
