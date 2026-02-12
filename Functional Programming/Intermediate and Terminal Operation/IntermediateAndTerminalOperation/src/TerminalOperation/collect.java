package TerminalOperation;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class collect {
    public static void main(String[] args) {
        List<Integer> numList = List.of(1, 3, 2, 2, 4, 5, 9, 8, 7, 6, 5, 4, 32);

        Set<Integer> newSet = numList.stream()
                .collect(Collectors.<Integer>toSet());

        System.out.println("normal way " + newSet);

        //making a list
        List<Integer> newList = numList.stream()
                .collect(Collectors.<Integer>toList());

        System.out.println("normal way " + newList);
    }
}
