package IntermediateOperation;


import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Sort {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1, 3, 4, 5, 9, 8, 7, 6, 5, 4, 32);

        //sorting and printing
        numList.stream()
                .sorted()
                .forEach(System.out::print);

        //sorting and storing it in a list and then printing.
        List<Integer> newList = numList.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\nNew List "+ newList);

    }
}

