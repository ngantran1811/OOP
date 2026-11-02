import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();


    // Add methods
    public void addBook(Book book) {
        books.add(book);
    }
    public void displayBooks() {
        System.out.println("\n List of books in the library--------");
        for (Book book: books) {
            System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Publication Year: " + book.getPublicationYear());
        }
    }
    public void findBookByAuthor(String author) {
        for (Book book: books) {
            if (book.getAuthor().equals(author)) {
                System.out.println("Book found: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Publication Year: " + book.getPublicationYear());
                return;
            }
        }
        System.out.println("Book not found: " + author);
    }

    //(task2) borrow book method
    public void borrowBook(String title) {
        for (Book book: books) {
            if (book.getTitle().equals(title)) {
                System.out.println("You borrowed: " + book.getTitle());
                books.remove(book);
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    //(task2) return the book
    public void returnBook(Book book) {
        this.books.add(book);
        System.out.println("You returned: " + book.getTitle());
    }

    //(task3) available book method
    public void availableBook(String title) {
        for (Book book: books) {
            if (book.getTitle().equals(title)) {
                System.out.println("The book " + title + " is available");
                return;
            }
        }
        System.out.println("The book " + title + " is unavailable");
    }

    // (task5) calculate rating average   
    public double getAverageBookRating() {
        if (books.isEmpty()) {
            return 0.0;
        }
        double totalRating = 0;
        int bookCount = 0;

        for (Book book: books) {
            totalRating += book.getRating();
            bookCount++;
        }
        return totalRating / bookCount;
    }

    // (task5) calculate the most reviewed book
    public Book getMostReviewedBook() {
        int highestView = 0;
        Book mostReviewBook = books.get(0);
        for (Book book: books) {
            if (book.getReviewCount() > highestView) {
                highestView = book.getReviewCount();
                mostReviewBook = book;
            }
        }
        return mostReviewBook;
    }

    // (task6) add, remove, find, list users
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public void removeUser(User user) {
        users.remove(user);
        System.out.println("User removed: " + user.getName());
    }

    public User findUser(String name) {
        for (User user: users) {
            if (user.getName().equals(name)) {
                return user;
            }
        }
        System.out.println("User not found: " + name);
        return null;
    }

    public void listUsers() {
        System.out.println("\n List of users in the library--------");
        for (User user: users) {
            System.out.println("Name: " + user.getName() + ", Age: " + user.getAge());
        }
    }

    //(task6) display users
    public void displayUsers() {
        System.out.println("\n List of users in the library--------");
        for (User user: users) {
            System.out.println("Name: " + user.getName() + ", Age: " + user.getAge());
            System.out.println("Borrowed Books: ");
            for (Book book: user.getBorrowedBooks()) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Publication Year: " + book.getPublicationYear());
            }
        }
    }
    
    // (task6) borrow book for users
    public void borrowBook(User user, String title) {
        for (Book book: books) {
            if (book.getTitle().equals(title)) {
                user.addBorrowedBook(book);
                books.remove(book);
                System.out.println("User borrowed: " + book.getTitle());
                return;
            }
        }
        System.out.println("Book not found: " + title);
    }

    //(task6) Return book for users
    public void returnBook(User user, Book book) {
        user.removeBorrowedBook(book);
        this.books.add(book);
        user.getBorrowedBooks().remove(book);
        System.out.println(user.getName() + " successfully returned: " + book.getTitle());
    }
}
