package se.library.model;

import java.util.Date;

public class Loan {
    private int id;
    private int MemberId;
    private String MemberName;
    private int BookId;
    private String BookName;
    private Date LoanDate;
    private Date ReturnDate;



    //Constructor
    public Loan(int id, int MemberId, int BookId, Date LoanDate, Date ReturnDate, String MemberName, String BookName) {
        this.id = id;
        this.MemberId = MemberId;
        this.BookId = BookId;
        this.LoanDate = LoanDate;
        this.ReturnDate = ReturnDate;
        this.MemberName = MemberName;
        this.BookName = BookName;
    }

    public Loan(int MemberId, int BookId) {
        this.MemberId = MemberId;
        this.BookId = BookId;
    }

    public Loan(int id, int MemberId, int BookId, Date LoanDate, Date ReturnDate) {
        this.id = id;
        this.MemberId = MemberId;
        this.BookId = BookId;
        this.LoanDate = LoanDate;
        this.ReturnDate =  ReturnDate;
    }

    public Loan(int id, int MemberId, int BookId, Date LoanDate, String MemberName, String BookName) {
        this.id = id;
        this.MemberId = MemberId;
        this.BookId = BookId;
        this.LoanDate = LoanDate;
        this.ReturnDate = null;
        this.MemberName = MemberName;
        this.BookName = BookName;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getMemberId() {
        return MemberId;
    }

    public int getBookId() { return BookId;
    }

    public Date getLoanDate() {
        return LoanDate;
    }

    public Date getReturnDate() {
        return ReturnDate;
    }

    public String getMemberName() {
        return MemberName;
    }

    public String getBookName() {
        return BookName;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setMemberId(int MemberId) {
        this.MemberId = MemberId;
    }

    public void setBookId(int BookId) {this.BookId = BookId;}

    public void setLoanDate(Date LoanDate) {
        this.LoanDate = LoanDate;
    }

    public void setReturnDate(Date ReturnDate) {
        this.ReturnDate = ReturnDate;
    }

    public void setMemberName(String MemberName) {
        this.MemberName = MemberName;
    }

    public void setBookName(String BookName) {
        this.BookName = BookName;
    }
}
