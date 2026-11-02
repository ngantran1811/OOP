public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();

        // create books object
        Book book1 = new Book("To kill a Mockingbird", "Harper Lee", 1960);
        Book book2 = new Book("1984", "George Orwell", 1949);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 1925);

        // add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // display all books
        library.displayBooks();

        // find books by author
        library.findBookByAuthor("Harper Lee");
        library.findBookByAuthor("George Orwell");

        // borrow book (task2)
        library.borrowBook("1984");

        //return book (task2)
        library.returnBook(book2);

        // check if the book available or not
        library.availableBook("1984");
        library.availableBook("To kill a Mockingbird");
        library.availableBook("The Great Gatsby");

        //set the rating for the book (task4)
        book1.setRating(4.5);
        book2.setRating(3.5);
        book3.setRating(5);
    
        //add the review (task4)
        book1.addReview("It worths to read this book");
        book1.addReview("great lesson");
        book1.addReview("not bad");

        book2.addReview("A classic dystopian novel.");
        book2.addReview("Well-written and thought-provoking.");
        book3.addReview("great");

        //display the book info
        System.out.println("\n Book with rating and review-------");
        book1.displayBookInfo();
        book2.displayBookInfo();
        book3.displayBookInfo();

        // (task5) calculate rating average
        System.out.println(String.format("\n Average rating of all books in the library: %.2f/5", library.getAverageBookRating()));

        // (task5) calculate the most reviewed book
        Book mostReviewedBook = library.getMostReviewedBook();
        System.out.println("Most reviewed book: " + mostReviewedBook.getTitle() + " with " + mostReviewedBook.getReviewCount() + " reviews.");


        // (task6) create users and add them to the library
        User user1 = new User("Alice", 18);
        User user2 = new User("Bob", 81);

        System.out.println("\n Add users-------");
        library.addUser(user1);
        library.addUser(user2);

        System.out.println("\n Borrow books-------");
        library.borrowBook(user1, "1984");
        library.borrowBook(user2, "To kill a Mockingbird");

        // display the users
        library.displayUsers();

        // return the books
        System.out.println("\n Return books-------");
        library.returnBook(user1, book2);

        library.displayUsers();
        
        System.out.println("\n Display books after return-------");
        library.displayBooks();
    }

}
