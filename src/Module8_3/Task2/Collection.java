package Task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Collection {
    public static void main(String[] args ) {
        // create the list of integer
        List<Integer> numbers = new ArrayList<>(Arrays.asList(10,5, 8, 20, 15, 3, 12));
        System.out.println("Here is the list: " + numbers );

        // filter even number
        numbers.removeIf( n -> n % 2 == 0);
        System.out.println("After filtering even numbers: " + numbers );

        // double odd number
        numbers.replaceAll( n -> n % 2 != 0 ? n * 2 : n);
        System.out.println("After doubling odd number: " + numbers );

        // sum of all numbers
        int[] sum = {0};
        numbers.forEach(n -> sum[0] += n);
        System.out.println("sum of all numbers: " + sum[0]);
    }

}
