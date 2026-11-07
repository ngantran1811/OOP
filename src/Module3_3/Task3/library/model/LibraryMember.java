package Module3_3.Task3.library.model;

import java.util.ArrayList;
import java.util.List;


public class LibraryMember {
    private String name;
    private int memberId;
    // List<Book> borrowedBooks
    private List<Book> borrowedBooks;

    // List<Book> reservedBooks
    private List<Book> reservedBooks = new ArrayList<>();

    // Constructor, getters, setters
    public LibraryMember(String name, int memberId) {
        this.name = name;
        this.memberId = memberId;
        this.borrowedBooks = new ArrayList<>();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
    
    // add reserved book
    public void addReservedBook(Book book) {
        reservedBooks.add(book);
    }

    //remove reserved books
    public void removeReservedBook(Book book) {
        reservedBooks.remove(book);
    }

    // check if reserved or not
    public boolean hasReservedBook(Book book) {
        return reservedBooks.contains(book);
    }

    // get reserved book
    public List<Book> getReservedBooks() {
        return reservedBooks;
    }

}
