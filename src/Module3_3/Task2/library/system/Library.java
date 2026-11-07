package Module3_3.Task2.library.system;

import Module3_3.Task2.library.model.Book;
import Module3_3.Task2.library.model.LibraryMember;

import java.util.ArrayList;
import java.util.List;

public class Library {
    // List<Book> books
    // List<LibraryMember> members

    private List<Book> books;
    private List<LibraryMember> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        // Add book to the library
        books.add(book);
         
    }

    public void addMember(LibraryMember member) {
        // Add member to the library
        members.add(member);
    }


    public void borrowBook(LibraryMember member, Book book) {
        // Borrow book from the library
        if (books.contains(book)) {
            books.remove(book);
            member.borrowBook(book);
        } else {
            System.out.println("nothing");
        }
    }

    public void returnBook(LibraryMember member, Book book) {
        // Return book to the library
        if (member.getBorrowedBooks().contains(book)) {
            member.returnBook(book);
            books.add(book);
        } else {
            System.out.println("Member doesn't have this book");
        }
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<LibraryMember> getMembers() {
        return members;
    }

}
