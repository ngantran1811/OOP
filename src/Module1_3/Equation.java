package Module1_3;
import java.util.Scanner;

public class Equation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a: ");
        double a = scanner.nextDouble();

        System.out.println("Enter b: ");
        double b = scanner.nextDouble();

        System.out.println("Enter c: ");
        double c = scanner.nextDouble();

        double delta = Math.pow(b,2) - (4 * a * c);

        if (delta > 0) {
            double root1 = ((-b) + (Math.sqrt(delta))) / (2 * a);
            double root2 = ((-b) - (Math.sqrt(delta))) / (2 * a);
            System.out.println("The equation has roots: " + root1 + " and " + root2 );
        }
        else if (delta == 0) {
            double root12 = (-b) / (2*a);
            System.out.println("The equation has the same roots: " + root12 );
        }
        else {
            System.out.println("No real roots");
        }
    }
}
