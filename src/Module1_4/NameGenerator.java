package Module1_4;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class NameGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] firstNames = {"John", "Alex", "Lisa", "Jack", "Anna"};
        String[] lastNames = {"Katy", "Bot", "Rosie", "Max", "Ruby"};

        System.out.print("How many names to generate? ");
        int count = scanner.nextInt();

        Random random = new Random();
        for (int i=0; i < count; i++ ) {
            int indexFirst = random.nextInt(firstNames.length);
            int indexLast = random.nextInt(lastNames.length);

            String firstName = firstNames[indexFirst];
            String lastName = lastNames[indexLast];

            String fullName = firstName + " " + lastName;
            System.out.println("The full name is " + fullName);
        }
        scanner.close();
    }
}
