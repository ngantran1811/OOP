package Task2;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;

public class Transform {
    public static void main (String[] args) {
        // create the list of number
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4 ,5, 6, 7, 8, 9,10 , 11, 12);

        // keep only odd number by using predicate
        Predicate<Integer> isOdd = n -> n % 2 != 0;

        // double the number by using function
        Function<Integer, Integer> doubleNumber = n -> n * 2;

        // accumulate the sum by using operator
        BinaryOperator<Integer> add = (sum, n) -> sum + n;

        // convert into the stream
        int result = numbers.stream().filter(isOdd).map(doubleNumber).reduce(0,add);

        //print
        System.out.println("List: " + numbers);
        System.out.println("Sum of the doubled odd numbers: " + result);
    }
}
