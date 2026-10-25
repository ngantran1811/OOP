package Module1_3;
import java.util.Scanner;
public class Binary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter binary number: ");
        String binaryNum = scanner.nextLine();

        int decimalNum = 0; // variable for result calculation
        int length = binaryNum.length(); // check the length

        for (int i=0; i < length; i++) {
            char a = binaryNum.charAt(i);  // retrieve character at index i (0 or 1)
            int bit = a - '0'; // convert into integer
            int exponent = length - 1 -  i; // calculate the exponent of 2

            decimalNum = decimalNum + (int) (bit * Math.pow(2,exponent));
        }
        System.out.println("The decimal number is: " + decimalNum);
        scanner.close();
    }
}
