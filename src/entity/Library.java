package entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Library {
    private List<Book>      books       =   new ArrayList<Book>();
    private List<Author>    authors     =   new ArrayList<Author>();
    private List<Loan>      loans       =   new ArrayList<Loan>();

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public void addAuthor(Author author) {
        this.authors.add(author);
    }

    public void addBook(Book book) {
        this.books.add(book);
    }

    public String getBooksAvailable() {
        StringBuilder sb = new StringBuilder();

        for( Book book : this.books ) {
            if ( book.isAvailable() ) {
                sb.append( !sb.isEmpty()  ? "\n" : "");
                sb.append( "Código: " + book.getId());
                sb.append( "|Título: " + book.getTitle());
                sb.append( "|Autor: " + book.getAuthor().getNome());

            }
        }
        return sb.toString();
    }

    public Book findBook(int idBook) {
        for( Book book : this.books ) {
            if ( book.getId().equals(idBook) ) {
                return book;
            }
        }
        return  null;
    }

    public void loan(Book book, String namClient) {
        Loan loan = new Loan(new Random().nextInt(),book, namClient);
        book.setAvailable(false);

        loans.add(loan);
    }
}
