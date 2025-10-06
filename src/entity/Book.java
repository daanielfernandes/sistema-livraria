package entity;

import java.util.Date;

public class Book {
    private Integer id;
    private String  title;
    private Author  author;
    private boolean available;
    private Date    dateRegister;
    private Date    dateUpdate;

    public Book(Integer id, String title, Author author, boolean available, Date dateRegister, Date dateUpdate) {
        this.id = id;
        this.title = title;
        this.author =   author;
        this.available  =   available;
        this.dateRegister = dateRegister;
        this.dateUpdate = dateUpdate;
    }
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Date getDateRegister() {
        return dateRegister;
    }

    public void setDateRegister(Date dateRegister) {
        this.dateRegister = dateRegister;
    }

    public Date getDateUpdate() {
        return dateUpdate;
    }

    public void setDateUpdate(Date dateUpdate) {
        this.dateUpdate = dateUpdate;
    }


}
