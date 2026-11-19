package Module5_2.Task1;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Theater theater = new Theater(10); // 10 seats available
        Random rand = new Random();

        //  start 15 customer threads
        for (int i = 1; i <= 15; i++) {
            int tickets = rand.nextInt(5) + 1; // Random 1 to 5 tickets
            new Customer(i, tickets, theater).start();
        }
    }
}
