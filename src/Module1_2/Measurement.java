package Module1_2;

import java.util.Scanner;

public class Measurement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the weight in grams: ");
        double grams = scanner.nextDouble();

        double totalLuoti = grams/13.28;

        double leiviskä = Math.floor(totalLuoti / (20*32));
        double naula = Math.floor((totalLuoti % (20*32)) / 32);
        double luoti = totalLuoti % 32;

        System.out.printf("%.0f grams is %.0f leiviskä, %.0f naula, and %.2f luoti.%n",
                grams, leiviskä, naula, luoti);

        scanner.close();
    }
}
