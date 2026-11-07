package Module3_3.Task3.library;

import Module3_3.Task3.library.model.LibraryMember;
import Module3_3.Task3.library.model.Book;
import Module3_3.Task3.library.system.Library;

public class Main {
    public static void main(String[] args) {
        // Create instances of Library, Book, LibraryMember
        Library library = new Library();
        Book book1 = new Book("Title1", "author1", "3947594258798");
        Book book2 = new Book("Title2", "author2", "2039742389579");
        LibraryMember member1 = new LibraryMember("Alice", 10);
        LibraryMember member2 = new LibraryMember("Violet", 20);

        // Add books and members to the library
        library.addBook(book1);
        library.addBook(book2);
        library.addMember(member1);
        library.addMember(member2);

        System.out.println("Member: " + member1.getName() + "(ID: " + member1.getMemberId() + ")");
        System.out.println("Book: " + book1.getTitle()+ " by " + book1.getAuthor());

        // display borrowing and returning operations
        library.borrowBook(member1, book1);
        library.returnBook(member2, book2);

        System.out.println("Member: " + member2.getName() + "(ID: " + member2.getMemberId() + ")");
        System.out.println("Returned book: " + book2.getTitle());

        // reserve books
        System.out.println("----Reserve book---");
        library.reserveBook(member1, book1);
        library.reserveBook(member1, book2);

        //display
        library.displayReservedBooks(member2);
        library.displayReservedBooks(member1);

        //cancel book
        System.out.println("----Cancel book---");
        library.cancelReservation(member1, book1);
        
    }
}