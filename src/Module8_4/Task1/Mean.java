package Task1;

import java.util.Arrays;

public class Mean {
    public static void main(String[] args) {
        // create a list numbers
        int[] numbers = {78, 34, 98, 20, 11};

        // convert the list into a functional stream
        int sum = Arrays.stream(numbers)
                .reduce(0, Integer::sum);

        // divide the sum by the array length to get the value
        double mean = numbers.length == 0 ? 0.0 : (double) sum / numbers.length;

        // print
        System.out.println("Mean: " + mean);
    }
}
