package se.library.dao;

import se.library.model.AvaliableBooks;
import se.library.model.AvaliableMembers;
import se.library.model.Loan;

import java.util.List;

public interface LoanDAO {
    Loan create(Loan loan);
    Loan findById(int id);
    boolean update(Loan loan);
    boolean delete(int id);
    List<Loan> findAll();

    List<AvaliableBooks> showAvaliableBooks();
    boolean returnBook(int book_id);
    List<Loan> showCurrentLoans();

    List<AvaliableMembers> showAvaliableMembers();
}
