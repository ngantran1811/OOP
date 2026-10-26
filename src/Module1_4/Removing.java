package Module1_4;

import java.util.Scanner;

public class Removing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the size of the array: "); // ask for size of the array
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        System.out.println("Enter the integers into the array: "); // ask for input integers
        for (int i = 0; i < size; i++) {
            System.out.println("Enter integer " + (i + 1) + ": ");
            int integers = scanner.nextInt();
            numbers[i] = integers;
        }
         //create new array stores only one occurrence of number
        int[] officalNumbers = new int[size];
        int officalCount = 0; // to count how many numbers has been saved

        for (int i = 0; i< size; i++) {
            boolean duplicate = false; // use boolean to check if duplicate or not

            for (int b = 0; b <officalCount; b++) {
                if (numbers[i] == officalNumbers[b]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {  // add number if not duplicate
                officalNumbers[officalCount] = numbers[i];
                officalCount++;
            }
        }
        System.out.println("\nThe array without duplicates:");
        for (int i = 0; i < officalCount; i++) {
            System.out.print(officalNumbers[i] + " ");
        }
        scanner.close();
    }
}
