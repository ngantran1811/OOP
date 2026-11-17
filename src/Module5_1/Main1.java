package Module5_1;
import java.util.Scanner;

class Number implements Runnable {
    private String oddThread;
    private String evenThread;
    private int start;
    private int end;
    private boolean isEven;

    public Number(String oddThread, String evenThread, int start, int end, boolean isEven) {
        this.oddThread = oddThread;
        this.evenThread = evenThread;
        this.start = start;
        this.end = end;
        this.isEven = isEven;
    }

    public void run() {
        try {
            for (int i = start; i <= end; i ++) {
                if (isEven && i % 2 == 0) { // if divided by 2, it is even number
                    System.out.println(evenThread + " : " + i);
                } else if (!isEven && i % 2 != 0) {  // if not divided by 2, it is odd number
                    System.out.println(oddThread + " : " + i);
                }
            }
         } catch (Exception e) {
            System.out.println("Thread interrupted");
            return;
        }
    }
}

public class Main1 {
    public static void main(String[] args) {
        // define start end number
        int start = 1;
        int end = 20;

        Runnable oddTask = new Number("Odd Thread", "Even Thread", start, end, false);
        Runnable evenTask = new Number("Odd Thread", "Even Thread", start, end, true);

        Thread t1 = new Thread(oddTask);
        Thread t2 = new Thread(evenTask);

        t1.start();
        t2.start();
        System.out.println("Printing complete.");
    }
}
