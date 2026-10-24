package Module1_2;

import java.util.Scanner;

public class Triangles {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first length of the leg of a right triangle: ");
        double firstlength = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter the second length of the leg of a right triangle: ");
        double secondlength = Double.parseDouble(scanner.nextLine());

        double twolength = Math.pow(firstlength,2) + Math.pow(secondlength,2);
        double hypotenuseOfTriangle = Math.sqrt(twolength);

        System.out.printf("The hypotenuse of the triangle: " + hypotenuseOfTriangle);

        scanner.close();

    }
}
