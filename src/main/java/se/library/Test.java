package se.library;

import se.library.impl.LoanImpl;
import se.library.model.AvailableBooks;
import se.library.model.Loan;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Test {
    public static void main(String[] args) throws ParseException {
        LoanImpl loan = new LoanImpl("jdbc:mysql://localhost:3306/library", "dbuser", "password");
        loan.showLoanable();

      //  loan.create(new Loan(1, 3));

        loan.returnBook(6);
    }
}
