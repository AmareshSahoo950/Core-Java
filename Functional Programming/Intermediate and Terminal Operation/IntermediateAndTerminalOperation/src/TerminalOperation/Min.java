package TerminalOperation;

import java.util.List;
import java.util.Optional;

public class Min {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1,3,4,5,9,8,7,6,5,4,32);

        Optional<Integer> min = numList.stream()
                .min((a, b)-> a.compareTo(b));

        System.out.println("normal way "+min.get());

//way 2 using method reference
        Optional<Integer> min1 = numList.stream()
                .min(Integer::compareTo);

        System.out.println("Using method reference " +min1.get());
    }
}
