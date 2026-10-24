package Module1_2;
import java.util.Scanner;

public class Convert {
    public static void main(String[] args) {
        Scanner fahrenheit = new Scanner(System.in);

        System.out.print("Give me the temperature in Fahrenheit: ");
        double number = fahrenheit.nextDouble();

        double celsius = (number - 32) * 5/9;

        System.out.print("The degree in Celsius: " + celsius + "C");
    }
}
