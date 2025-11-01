package se.library;

import java.util.Date;

public class Book {
    private int id;
    private int author_id;
    private String title;
    private String isbn;
    private String pub_year;

    //Constructor for new book
    public Book(int id, int author_id, String title, String isbn, String pub_year) {
        this.id = id;
        this.author_id = author_id;
        this.title = title;
        this.isbn = isbn;
        this.pub_year = pub_year;
    }
    //Constructor for existing book (id exist)
    public Book(int author_id, String title, String isbn, String pub_year) {
        this.author_id = author_id;
        this.title = title;
        this.isbn = isbn;
        this.pub_year = pub_year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(int author_id) {
        this.author_id = author_id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPub_year() {
        return pub_year;
    }

    public void setPub_year(String pub_year) {
        this.pub_year = pub_year;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", author_id=" + author_id +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", pub_year='" + pub_year + '\'' +
                '}';
    }
//    public String toString() {
//        return String.format("Product[id=%d, name='%s', price=%.2f, stock=%d]",
//                id, name, price, stock);
//
//
}

