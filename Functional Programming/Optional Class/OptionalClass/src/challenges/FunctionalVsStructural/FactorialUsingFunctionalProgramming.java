package challenges.FunctionalVsStructural;

import java.util.List;
import java.util.stream.IntStream;

public class FactorialUsingFunctionalProgramming {
    public static void main(String[] args) {

        List<Integer> num = List.of(2, 4, 6, 7, 9, 5, 8, 10);
        for (Integer i : num) {
            IntStream.rangeClosed(2, i)
                    .reduce((a, b) -> a * b)
                    .ifPresent(System.out::println);
        }

    }
}

