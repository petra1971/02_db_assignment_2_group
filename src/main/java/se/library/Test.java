package se.library;

import se.library.impl.LoanImpl;
import se.library.model.AvaliableBooks;
import se.library.model.AvaliableMembers;


import java.text.ParseException;
import java.util.List;

public class Test {
    public static void main(String[] args) throws ParseException {
        LoanImpl loan = new LoanImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");

        loan.showAvaliableBooks();
        loan.showAvaliableMembers();

        List<AvaliableMembers> members = loan.showAvaliableMembers();

        if (memberExists(members, 6))
            System.out.println("There is already an avaliable member.");
        else
            System.out.println("There is no avaliable member.");


        List<AvaliableBooks> books = loan.showAvaliableBooks();

        if (bookExists(books, 2))
            System.out.println("There is already an avaliable book.");
        else
            System.out.println("There is no avaliable book.");

        loan.showCurrentLoans();
    }

    static boolean memberExists(List<AvaliableMembers> members, int i) {
        for (AvaliableMembers member : members) {
            if (member.getMember_id() == i) {
                return true;
            }
        }
        return false;
    }

    static boolean bookExists(List<AvaliableBooks> books, int i) {
        for (AvaliableBooks book : books) {
            if (book.getBook_id() == i) {
                return true;
            }
        }
        return false;
    }


}
