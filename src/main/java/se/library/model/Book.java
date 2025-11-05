package se.library.model;

public class Book {
    private int id;
    private int authorId;
    private String title;
    private String isbn;
    private String publishedYear;

    //Constructor for new book
    public Book(int id, int authorId, String title, String isbn, String publishedYear) {
        this.id = id;
        this.authorId = authorId;
        this.title = title;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }
    //Constructor for existing book (id exist)
    public Book(int authorId, String title, String isbn, String publishedYear) {
        this.authorId = authorId;
        this.title = title;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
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

    public String getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(String publishedYear) {
        this.publishedYear = publishedYear;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", author_id=" + authorId +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", pub_year='" + publishedYear + '\'' +
                '}';
    }
}

