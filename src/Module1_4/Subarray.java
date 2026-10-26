package Module1_4;

import java.util.Scanner;

public class Subarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the size of the array: "); // ask for size of the array
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        System.out.println("Enter the integers into the array: "); // ask for input integers
        for ( int i=0; i < size; i++ ) {
            System.out.println("Enter integer "+ (i+1) + ": " );
            int integers = scanner.nextInt();
            numbers[i] = integers;
        }

        int maxSum = Integer.MIN_VALUE; // initialize with the smallest number
        int start = 0;
        int end = 0;

        for (int a=0; a<size ; a++) { // variable a is the start to end
            int currentSum = 0;

            for (int j=a; j<size; j++) { // start calculate from a(previous end)
                currentSum = currentSum + numbers[j];

                if (currentSum > maxSum) {
                    maxSum = currentSum;  // update max sum
                    start = a + 1;            // save the start index
                    end = j + 1;              // save the end index
                }
            }
        }
        System.out.println("Maximum sum " + maxSum);
        System.out.println("Integers: " + start + "-" + end);
    }
}
