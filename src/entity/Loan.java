package entity;

public class Loan {
    private Integer idtLoan;
    private Book book;
    private String client;

    public Loan(Integer idtLoan, Book book, String client) {
        this.idtLoan = idtLoan;
        this.book = book;
        this.client = client;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Integer getIdtLoan() {
        return idtLoan;
    }

    public void setIdtLoan(Integer idtLoan) {
        this.idtLoan = idtLoan;
    }

    public String getClient() {
        return client;
    }

    public void setClient(String client) {
        this.client = client;
    }
}
