package se.library.dao;

import se.library.model.Loan;

import java.util.List;

public interface LoanDAO {
    Loan create(Loan loan);
    Loan findById(int id);
    boolean update(Loan loan, int id);
    boolean delete(int id);
    List<Loan> findAll();

    List<Loan> showLoanable();
    void returnBook(int book_id);
    List<Loan> showCurrentLoans();
}
