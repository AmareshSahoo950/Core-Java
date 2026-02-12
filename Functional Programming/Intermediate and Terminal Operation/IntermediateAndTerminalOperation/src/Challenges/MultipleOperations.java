package Challenges;

import java.util.List;
import java.util.Optional;

public class MultipleOperations {
    public static void main(String[] args) {
        List<String> strList = List.of("1", "2", "4", "6", "7", "9", "3");

        //normal way
        System.out.println("Using Normal way");
        Optional<Integer> total = strList.stream()
                .map(str -> Integer.parseInt(str))
                .map(num -> num * num)
                .reduce((a, b) -> a + b);

        System.out.println("The sum is " + total.get());


//using method reference
        System.out.println("\nUsing Method reference");
        Optional<Double> sum = strList.stream()
                .map(Integer::parseInt)
                .map(num -> Math.pow(num, 2))
                .reduce(Double::sum);
        //Math.pow(num, 2) is returning double value
        //so we made the optional generic as <Double>
        System.out.println("The sum is "+ sum.get());


//        Printing the value directly without storing in optional.
        System.out.println("\nUsing Method reference and printing directly");
         strList.stream()
                .map(Integer::parseInt)
                .map(num -> Math.pow(num, 2))
                .reduce(Double::sum)
                 .ifPresent(System.out::println);

    }
}
