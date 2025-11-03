package se.library.impl;

import se.library.dao.LoanDAO;
import se.library.model.AvaliableBooks;
import se.library.model.AvaliableMembers;
import se.library.model.Loan;

import java.sql.*;
import java.text.SimpleDateFormat;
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
        String sql = "INSERT INTO Loan (member_id, book_id, Loan_Date) VALUES (?, ?, NOW())";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, loan.getMember_id());
            pstmt.setInt(2, loan.getBook_id());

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
        String sql = "SELECT Loan.id, Loan.member_id, Loan.book_id, Loan.loan_date, Loan.return_date, Book.title, Member.name member_name FROM Loan " +
                "INNER JOIN Book ON Book.id = Loan.book_id " +
                "INNER JOIN Member ON Member.id = Loan.member_id WHERE Loan.id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Bok: " + rs.getString("title"));
                    System.out.println("Loan Date: " + rs.getDate("loan_date"));
                    System.out.println("Return Date: " + rs.getDate("return_date"));


                    return new Loan(
                            rs.getInt("id"),
                            rs.getInt("member_id"),
                            rs.getInt("book_id"),
                            rs.getDate("loan_date"),
                            rs.getDate("return_date"),
                            rs.getString("title"),   // bok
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
    public boolean update(Loan loan) {
        String sql = "UPDATE Loan SET Member_Id = ?, Book_Id = ?, Loan_Date = ?, Return_Date = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {


            pstmt.setInt(1, loan.getMember_id());
            pstmt.setInt(2, loan.getBook_id());
            pstmt.setDate(3,  new java.sql.Date(loan.getLoan_date().getTime()));
            pstmt.setDate(4,  new java.sql.Date(loan.getReturn_date().getTime()));
            pstmt.setInt(5, loan.getId());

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
        String sql = "SELECT Loan.id, Loan.member_id, Loan.book_id, Loan.loan_date, Loan.return_date, Book.title, Member.name member_name FROM Loan " +
                "INNER JOIN Book ON Book.id = Loan.book_id " +
                "INNER JOIN Member ON Member.id = Loan.member_id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("══════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-25s %-25s %-25s%n", "ID", "Låntagare", "Bok", "Utlånad", "Återlämnad");
            System.out.println("──────────────────────────────────────────────────────────────────────────────────────────────────");

            while (rs.next()) {
                Loan loan = new Loan(
                        rs.getInt("id"),
                        rs.getInt("member_id"),
                        rs.getInt("book_id"),
                        rs.getDate("loan_date"),
                        rs.getDate("return_date"),
                        rs.getString("title"),    // boktitel
                        rs.getString("member_name")     // låntagare
                );
                loans.add(loan);

                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

                String loanDate = formatter.format(loan.getLoan_date());
                String returnDate = loan.getReturn_date() != null ? formatter.format(loan.getReturn_date()) : "ej återlämnad";

                System.out.printf("%-5d %-20s %-25s %-25s %-15s%n",
                        loan.getId(),
                        loan.getName(),
                        loan.getTitle(),
                        loanDate,
                        returnDate
                );
            }

            System.out.println("══════════════════════════════════════════════════════════════════════════════════════════════════");
            System.out.printf("Antal lån: %d%n", loans.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }

        return loans;
    }

    @Override
    public List<AvaliableBooks> showAvaliableBooks() {
        List<AvaliableBooks> loanable = new ArrayList<>();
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
                AvaliableBooks book = new AvaliableBooks(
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
    public boolean returnBook(int book_id) {
        String sql = "UPDATE Loan SET Return_Date = NOW() WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {


            pstmt.setInt(1, book_id);

            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("❌ Fel vid update: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Loan> showCurrentLoans() {
        List<Loan> currentLoans = new ArrayList<>();
        String sql = "SELECT Loan.id, Loan.member_id, Loan.book_id, Loan.loan_date, Member.name, Book.Title FROM Loan\n" +
                "INNER JOIN Book ON Book.id = Loan.book_id\n" +
                "INNER JOIN Member ON Member.id = Loan.Member_id\n" +
                "WHERE Loan.return_date IS NULL";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("═══════════════════════════════════════════════════════════");
            System.out.printf("%-5s %-20s %-20s %-20s%n", "ID",  "Boktitel", "Kund", "Utlånad den");
            System.out.println("───────────────────────────────────────────────────────────");

            while (rs.next()) {
                Loan loan = new Loan(
                        rs.getInt("id"),
                        rs.getInt("member_id"),
                        rs.getInt("book_id"),
                        rs.getDate("loan_date"),
                        rs.getString("name"),
                        rs.getString("title")
                );
                currentLoans.add(loan);

                System.out.printf("%-5s %-20s %-20s %-20s%n",
                        loan.getId(),
                        loan.getTitle(),
                        loan.getName(),
                        loan.getLoan_date()
                );
            }

            System.out.println("═══════════════════════════════════════════════════════════");
            System.out.printf("Antal utlånade böcker: %d%n", currentLoans.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid showCurrentLoans: " + e.getMessage());
        }

        return currentLoans;
    }

    @Override
    public List<AvaliableMembers> showAvaliableMembers() {
        List<AvaliableMembers> members = new ArrayList<>();
        String sql = "SELECT id, name, email FROM Member ORDER BY id";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("%-5s %-25s %-25s%n", "ID", "Namn", "E-post");
            System.out.println("──────────────────────────────────────────────────────");

            while (rs.next()) {
                AvaliableMembers member = new AvaliableMembers(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
                members.add(member);

                System.out.printf("%-5s %-25s %-25s%n",
                        member.getMember_id(),
                        member.getMember_name(),
                        member.getMember_email()
                );
            }

            System.out.println("══════════════════════════════════════════════════════");
            System.out.printf("Antal medlemmar: %d%n", members.size());

        } catch (SQLException e) {
            System.err.println("❌ Fel vid findAll: " + e.getMessage());
        }

        return members;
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
