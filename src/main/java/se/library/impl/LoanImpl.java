package se.library.impl;

import se.library.dao.LoanDAO;
import se.library.model.AvailableBooks;
import se.library.model.Loan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanImpl implements LoanDAO {
    private final String url;
    private final String user;
    private final String password;

    public LoanImpl(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public Loan create(Loan loan) {
        String sql = "INSERT INTO Loan (book_id, Member_Id, LoanDate) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, loan.getMemberId());
            pstmt.setInt(2, loan.getBookId());
            pstmt.setDate(3, (Date) loan.getLoanDate());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = pstmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        int generatedId = rs.getInt(1);
                        loan.setId(generatedId);
                        return loan;
                    }
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid create: " + e.getMessage());
        }

        return null;
    }

    @Override
    public Loan findById(int id) {
        String sql = "SELECT Loan.id, Loan.member_id, Loan.book_id, Loan.loan_date, Loan.return_date, Book.name book_name, Member.name member_name FROM Loan " +
                "INNER JOIN Book ON Book.id = Loan.book_id" +
                "INNER JOIN Member ON Member.id = Loan.member_id WHERE ID = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Bok: " + rs.getString("book_id"));
                    System.out.println("Loan Date: " + rs.getDate("loan_date"));
                    System.out.println("Return Date: " + rs.getDate("return_date"));


                    return new Loan(
                            rs.getInt("id"),
                            rs.getInt("member_id"),
                            rs.getInt("book_id"),
                            rs.getDate("loan_date"),
                            rs.getDate("return_date"),
                            rs.getString("book_name"),   // bok
                            rs.getString("member_name")    // låntagare
                    );
                } else {
                    System.out.println("⚠️ Det finns inget lån med ID: " + id);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findById: " + e.getMessage());
        }

        return null;
    }


    @Override
    public boolean update(Loan loan, int id) {
        String sql = "UPDATE Id SET MemberId = ?, BookId = ?, LoanDate = ?, ReturnDate = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, loan.getId());
            pstmt.setInt(2, loan.getMemberId());
            pstmt.setInt(3, loan.getBookId());
            pstmt.setDate(4, (Date) loan.getLoanDate());
            pstmt.setDate(5, (Date) loan.getReturnDate());

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM Loan WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid delete: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT Loan.id, Loan.member_id, Loan.book_id, Loan.loan_date, Loan.return_date, Book.name book_name, Member.name member_name FROM Loan " +
                "INNER JOIN Book ON Book.id = Loan.book_id" +
                "INNER JOIN Member ON Member.id = Loan.member_id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-25s %-15s%n", "ID", "Låntagare", "Bok", "Utlånad", "Återlämnad");
            System.out.println("──────────────────────────────────────────────────────");

            while (rs.next()) {
                Loan loan = new Loan(
                        rs.getInt("id"),
                        rs.getInt("member_id"),
                        rs.getInt("book_id"),
                        rs.getDate("loan_date"),
                        rs.getDate("return_date"),
                        rs.getString("book_name"),    // boktitel
                        rs.getString("member_name")     // låntagare
                );
                loans.add(loan);

                System.out.printf("%-5d %-20s %-25s %-25s %-15s%n",
                        loan.getId(),
                        loan.getMemberName(),
                        loan.getBookName(),
                        loan.getLoanDate(),
                        loan.getReturnDate()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Antal lån: %d%n", loans.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }

        return loans;
    }

    @Override
    public List<AvailableBooks> showLoanable() {
        List<AvailableBooks> loanable = new ArrayList<>();
        String sql = "SELECT Book.id, Book.title, Author.name FROM Book\n" +
                "INNER JOIN Author ON Author.id = Book.Author_id\n" +
                "WHERE Book.id NOT IN (SELECT book_id FROM Loan WHERE Book_id = Book.id AND return_date IS NULL)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s", "Nr", "Titel", "Författare");
            System.out.println("\n──────────────────────────────────────────────────────");

            while (rs.next()) {
                AvailableBooks book = new AvailableBooks(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("name")
                );
                loanable.add(book);

                System.out.printf("%-5s %-20s %-25s\n",
                        book.getBook_id(),
                        book.getTitle(),
                        book.getAuthor()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Tillgängliga böcker: %d%n", loanable.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid showLoanable: " + e.getMessage());
        }

        return loanable;
    }

    @Override
    public void returnBook(int book_id) {
        // TODO: återlämna en bok
    }

    @Override
    public List<Loan> showCurrentLoans() {
        return null;
        // TODO: visa aktuella lån
    }
}

/*    @Override
    public Loan findById(int id) {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT id, member_id, book_id, loan_date, return_date FROM Loan WHERE id LIKE ? ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Loan loan = new Loan(
                            rs.getInt("id"),
                            rs.getInt("MemberId"),
                            rs.getInt("BookId"),
                            rs.getDate("LoadDate"),
                            rs.getDate("ReturnDate")
                    );
                    loans.add(loan);
                }
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-25s %-15s%n", "ID", "Namn", "Adress", "E-post", "Mobil");
            System.out.println("──────────────────────────────────────────────────────");

            for (Loan loan : loans) {
                System.out.printf("%-5d %-20s %-25s %-25s %-15s%n",
                        loan.getId(),
                        loan.getMemberId(),
                        loan.getBookId(),
                        loan.getLoanDate(),
                        loan.getReturnDate()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Antal lån som matchar '%s': %d%n", name, loans.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findByName: " + e.getMessage());
        }

        return loans; */
