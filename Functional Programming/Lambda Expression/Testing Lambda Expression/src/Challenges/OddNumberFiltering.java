package Challenges;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;

public class OddNumberFiltering {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(2, 3, 12, 4, 5, 6, 7, 8, 9, 27, 39);

        System.out.println("The Odd numbers in the list are : ");

        numbers.stream()
                .filter(number -> ((number & 1) == 1))
                .forEach(number -> System.out.println(number));
        
    }
}
