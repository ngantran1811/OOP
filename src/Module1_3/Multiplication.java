package Module1_3;
import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int score = 0;
        System.out.println("Let's start 10 questions");

        for (int a = 1; a < 11; a++) {
            int num1 = (int) (Math.random() * 10) + 1;
            int num2 = (int) (Math.random() * 10) + 1;

            int correctAnswer = num1 * num2;
            System.out.println("Question " + a + ": What is " + num1 + " * " + num2 + " ? ");
            int answer = Integer.parseInt(scanner.nextLine());

            if (answer == correctAnswer ) {
                System.out.println("CORRECT :D ");
                score++;
            } else {
                System.out.println("Nah, wrong :( ");
            }
        }

        System.out.println("Your total score is " + score + "/10" );
        if (score == 10) {
            System.out.println("Congrats!");
        } else {
            System.out.println("Let's try again");
        }
        scanner.close();
    }
}
