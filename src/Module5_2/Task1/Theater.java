package Module5_2.Task1;
import java.math.BigInteger;

public class Theater {
    private int seats; // for seat

    // constructor
    public Theater(int seats) {  
        this.seats = seats;
    }
    
    public synchronized void reserve(int customerId, int amount) {
        if (amount <= seats) {
            seats -= amount;
            System.out.println("Customer " + customerId + " reserved " + amount + " tickets.");
        } else {
            System.out.println("Customer " + customerId + " couldn't reserve " + amount + " tickets.");
        }
    }
}