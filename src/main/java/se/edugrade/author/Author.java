package se.edugrade.author;

import java.sql.Date;
import java.util.List;

public class Author {
    private int id;
    private String name;
    private Date birth_date;
    private String nationality;
    List<Author> authors;

    // constructor
    public Author(int id, String name, Date birth_date, String nationality) {
        this.id = id;
        this.name = name;
        this.birth_date = birth_date;
        this.nationality = nationality;
    }

    // getters
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public Date getBirth_date() {
        return birth_date;
    }
    public String getNationality() {
        return nationality;
    }

    // setters
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setBirth_date(Date birth_date) {
        this.birth_date = birth_date;
    }
    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    @Override
    public String toString() {
        return String.format("Author[id=%d, name='%s', birth_date=%s, nationality=%s",
                id, name, birth_date, nationality);
    }
}
