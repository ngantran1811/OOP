package Module3_4.Task2;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Task2FibonacciCSV {
    public static void main(String[] args) {
        int count = 60;
        long[] fibonacci = new long[count]; // use long to store large number
        
        // follow the Fibonacci sequence, the first 2 numbers always 0 and 1
        fibonacci[0] = 0;
        fibonacci[1] = 1;

        // Calculate(start from the second number after 0, 1)
        for (int i = 2; i < count; i++) {
            fibonacci[i] = fibonacci[i - 1] + fibonacci[i - 2];
        }

        // write to the csv file
        String fileName = "fibonacci.csv";
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            // write the header
            writer.println("Fibonacci Number:");

            // rite each term to the file
            for (int i = 0; i < count; i++) {
                writer.println((i + 1) + ";" + fibonacci[i]);
            }

            System.out.println("completely write 60 Fibonacci numbers to " + fileName);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
