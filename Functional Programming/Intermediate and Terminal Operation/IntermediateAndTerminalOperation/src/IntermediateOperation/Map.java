package IntermediateOperation;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Map {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1, 3, 2, 4, 5, 4, 5, 9, 8, 7, 6, 5, 4, 32);
        List<String> strList = Arrays.asList("Tiger", "lion", "Tiger", "Lion", "zebra", "Elephant", "Gorilla", "Fox", "Fox");

        //sorting and printing
        numList.stream()
                .map(num -> num * 2)
                .forEach(num -> System.out.print(num + " "));

        //sorting and storing it in a list and then printing.
        Set<String> newSet = strList.stream()
                .map(str -> str.toUpperCase())
                .collect(Collectors.toSet());

        System.out.println("\nNew List " + newSet);

    }
}
