package Module1_3;
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the start number in integer: ");
        int start = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter the end number in integer: ");
        int end = Integer.parseInt(scanner.nextLine());

        if (start >= end) {
            System.out.println("Please let start smaller than end");
        }
        else {
            System.out.println("Prime numbers between " + start + " and " + end + " is: ");

            for (int num = start; num <= end; num++) {
                if (num <=1) {
                    System.out.println("not prime");
                    continue;  // skip number 1
                }

                int primeNum = 1; // number 1 is a prime, 0 is not a prime

                for (int i=2; i< num; i++) {
                    if (num % i ==0 ) {
                        primeNum = 0;  // found a divisor, not a prime number
                        break;
                    }
                }

                if (primeNum == 1) {
                    System.out.println(num + " is prime");
                } else {
                    System.out.println(num + " is not prime");
                }
            }
        }
        scanner.close();

    }
}
