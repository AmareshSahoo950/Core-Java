package TerminalOperation;

import java.util.List;
import java.util.Optional;

public class Max {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1,3,4,5,9,8,7,6,5,4,32);

       Optional<Integer> max = numList.stream()
                .max((a, b)-> a.compareTo(b));

        System.out.println("normal way "+max.get());

//way 2 using method reference
        Optional<Integer> max1 = numList.stream()
                .max(Integer::compareTo);

        System.out.println("Using method reference " +max1.get());
    }
}
