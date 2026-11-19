package Module5_2.Task1;

public class Customer extends Thread {
    private int id;
    private int tickets;
    private Theater theater;

    // constructor
    public Customer(int id, int tickets, Theater theater) {
        this.id = id;
        this.tickets = tickets;
        this.theater = theater;
    }

    @Override
    public void run() {
        // reserve tickets
        theater.reserve(id, tickets);
    }
}