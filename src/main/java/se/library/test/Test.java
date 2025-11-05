package se.library.test;

import se.library.menu.AuthorMenuChoices;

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
