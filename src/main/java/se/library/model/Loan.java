package se.library.model;

import java.util.Date;

public class Loan {
    private int id;
    private int member_id;
    private String name;
    private int book_id;
    private String title;
    private Date loan_date;
    private Date return_date;



    //Constructor
    public Loan(int id, int member_id, int book_id, Date loan_date, Date return_date, String name, String title) {
        this.id = id;
        this.member_id = member_id;
        this.book_id = book_id;
        this.loan_date = loan_date;
        this.return_date = return_date;
        this.name = name;
        this.title = title;
    }

    public Loan(int member_id, int book_id) {
        this.member_id = member_id;
        this.book_id = book_id;
    }

    public Loan(int id, int member_id, int book_id, Date loan_date, Date return_date) {
        this.id = id;
        this.member_id = member_id;
        this.book_id = book_id;
        this.loan_date = loan_date;
        this.return_date =  return_date;
    }

    public Loan(int id, int member_id, int book_id, Date loan_date, String name, String title) {
        this.id = id;
        this.member_id = member_id;
        this.book_id = book_id;
        this.loan_date = loan_date;
        this.return_date = null;
        this.name = name;
        this.title = title;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getMember_id() {
        return member_id;
    }

    public int getBook_id() { return book_id;
    }

    public Date getLoan_date() {
        return loan_date;
    }

    public Date getReturn_date() {
        return return_date;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setMember_id(int member_id) {
        this.member_id = member_id;
    }

    public void setBook_id(int book_id) {this.book_id = book_id;}

    public void setLoan_date(Date loan_date) {
        this.loan_date = loan_date;
    }

    public void setReturn_date(Date return_date) {
        this.return_date = return_date;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
