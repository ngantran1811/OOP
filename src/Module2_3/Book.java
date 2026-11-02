import java.util.ArrayList;

public class Book {
    // declare variables
    private String title;
    private String author;
    private int publicationYear;

    // task 4 for rating and review
    // save the rating
    private double rating;
    // save all review with array
    private ArrayList<String> reviews = new ArrayList<>();


    // implement constructor
    public Book(String title, String author, int publicationYear) {
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.rating = 0;

    }

    // getter methods
    public String getTitle() {
        return this.title;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getPublicationYear() {
        return this.publicationYear;
    }

    //(task4) set rating method
    public void setRating(double rating) {
        this.rating = Math.max(0, Math.min(5, rating)); // set 5 is max rating
    }

    //(task4) get ratting method
    public double getRating() {
        return this.rating;
    }

    // get review(task4)
    public ArrayList<String> getReviews() {
        return this.reviews;

    }
    //(task4) add review method
    public void addReview(String review) {
        this.reviews.add(review);
    }
    
     //(task4) display book after set rating and add review
    public void displayBookInfo() {
        System.out.println("Title: " + this.title + ", Author: " + this.author + ", Publication Year: " + this.publicationYear);
        System.out.println("Rating: " + this.rating + "/5");
        System.out.println("Review: " + this.reviews);
    }

    // (task5) get the review count 
    public int getReviewCount() {
        return this.reviews.size();
    }
}
