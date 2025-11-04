package se.library;

import se.library.impl.LoanImpl;
import se.library.menu.AuthorMenuChoices;
import se.library.menu.LoanMenuChoices;
import se.library.model.AvaliableBooks;
import se.library.model.AvaliableMembers;


import java.text.ParseException;
import java.util.List;

public class Test {
    public static void main(String[] args) {
       // LoanMenuChoices menu = new LoanMenuChoices();
        //menu.ShowCurrentLoans();
        // menu.ReturnBook();

      //  menu.LoanBook();
        AuthorMenuChoices authorMenuChoices = new AuthorMenuChoices();

        authorMenuChoices.deleteAuthor();
    }
}
